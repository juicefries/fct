package io.github.juicefries.fct.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A {@link Sheet} implementation backed by {@link ConcurrentHashMap}.
 *
 * <p>Individual operations are thread-safe; compound operations such as
 * {@link #putAll(Sheet)}, {@link #copy()} and iteration while modifying are only
 * weakly consistent, so callers need external locking for atomic multi-step work.
 * Null groups, keys and values are rejected with {@link NullPointerException}
 * ({@link ConcurrentHashMap} limitation). {@link #size()} and
 * {@link #groupCount()} are weakly consistent snapshots.</p>
 *
 * @param <G> group type
 * @param <K> key type
 * @param <V> value type
 * @since 1.0.7
 */
public class ConcurrentHashSheet<G, K, V> implements Sheet<G, K, V> {

    private final ConcurrentHashMap<G, ConcurrentHashMap<K, V>> groups = new ConcurrentHashMap<>();

    // ========================= core =========================

    @Override
    public void put(G group, K key, V value) {
        Objects.requireNonNull(group, "group");
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(value, "value");
        groups.computeIfAbsent(group, g -> new ConcurrentHashMap<>()).put(key, value);
    }

    @Override
    public V get(G group, K key) {
        ConcurrentHashMap<K, V> groupMap = groups.get(group);
        return groupMap == null ? null : groupMap.get(key);
    }

    @Override
    public V getOrDefault(G group, K key, V defaultValue) {
        ConcurrentHashMap<K, V> groupMap = groups.get(group);
        if (groupMap == null || !groupMap.containsKey(key)) {
            return defaultValue;
        }
        return groupMap.get(key);
    }

    @Override
    public boolean contains(G group, K key) {
        ConcurrentHashMap<K, V> groupMap = groups.get(group);
        return groupMap != null && groupMap.containsKey(key);
    }

    @Override
    public boolean containsGroup(G group) {
        return groups.containsKey(group);
    }

    /**
     * Removes one key; when the last key of a group is removed, the whole group
     * is dropped as well. Uses a two-argument remove so a concurrently re-created
     * group is never deleted by mistake.
     */
    @Override
    public V remove(G group, K key) {
        ConcurrentHashMap<K, V> groupMap = groups.get(group);
        if (groupMap == null || !groupMap.containsKey(key)) {
            return null;
        }
        V oldValue = groupMap.remove(key);
        if (groupMap.isEmpty()) {
            groups.remove(group, groupMap);
        }
        return oldValue;
    }

    // ========================= group =========================

    @Override
    public Collection<K> getKeys(G group) {
        ConcurrentHashMap<K, V> groupMap = groups.get(group);
        if (groupMap == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList<>(groupMap.keySet()));
    }

    @Override
    public Collection<V> getValues(G group) {
        ConcurrentHashMap<K, V> groupMap = groups.get(group);
        if (groupMap == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList<>(groupMap.values()));
    }

    @Override
    public Collection<V> removeGroup(G group) {
        ConcurrentHashMap<K, V> groupMap = groups.remove(group);
        if (groupMap == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList<>(groupMap.values()));
    }

    // ========================= views =========================

    @Override
    public Collection<G> groups() {
        return Collections.unmodifiableList(new ArrayList<>(groups.keySet()));
    }

    @Override
    public Collection<K> keys() {
        List<K> keys = new ArrayList<>();
        for (ConcurrentHashMap<K, V> groupMap : groups.values()) {
            keys.addAll(groupMap.keySet());
        }
        return Collections.unmodifiableList(keys);
    }

    @Override
    public Collection<V> values() {
        List<V> values = new ArrayList<>();
        for (ConcurrentHashMap<K, V> groupMap : groups.values()) {
            values.addAll(groupMap.values());
        }
        return Collections.unmodifiableList(values);
    }

    @Override
    public Collection<Entry<G, K, V>> entries() {
        List<Entry<G, K, V>> entries = new ArrayList<>();
        for (Map.Entry<G, ConcurrentHashMap<K, V>> groupEntry : groups.entrySet()) {
            G group = groupEntry.getKey();
            for (Map.Entry<K, V> entry : groupEntry.getValue().entrySet()) {
                entries.add(new Entry<>(group, entry.getKey(), entry.getValue()));
            }
        }
        return Collections.unmodifiableList(entries);
    }

    // ========================= capacity (weakly consistent) =========================

    @Override
    public int size() {
        int total = 0;
        for (ConcurrentHashMap<K, V> groupMap : groups.values()) {
            total += groupMap.size();
        }
        return total;
    }

    @Override
    public int groupCount() {
        return groups.size();
    }

    @Override
    public int groupSize(G group) {
        ConcurrentHashMap<K, V> groupMap = groups.get(group);
        return groupMap == null ? 0 : groupMap.size();
    }

    @Override
    public boolean isEmpty() {
        return groups.isEmpty();
    }

    @Override
    public boolean isGroupEmpty(G group) {
        return groupSize(group) == 0;
    }

    // ========================= bulk =========================

    @Override
    public void putAll(Sheet<G, K, V> other) {
        Objects.requireNonNull(other, "other");
        other.forEach(this::put);
    }

    @Override
    public void putAll(G group, Iterable<Pair<K, V>> entries) {
        Objects.requireNonNull(entries, "entries");
        for (Pair<K, V> pair : entries) {
            put(group, pair.first(), pair.second());
        }
    }

    // ========================= traversal =========================

    @Override
    public void forEach(SheetConsumer<G, K, V> action) {
        Objects.requireNonNull(action, "action");
        for (Map.Entry<G, ConcurrentHashMap<K, V>> groupEntry : groups.entrySet()) {
            G group = groupEntry.getKey();
            for (Map.Entry<K, V> entry : groupEntry.getValue().entrySet()) {
                action.accept(group, entry.getKey(), entry.getValue());
            }
        }
    }

    @Override
    public Iterator<Entry<G, K, V>> iterator() {
        return entries().iterator();
    }

    // ========================= utility =========================

    @Override
    public ConcurrentHashSheet<G, K, V> copy() {
        ConcurrentHashSheet<G, K, V> copy = new ConcurrentHashSheet<>();
        forEach(copy::put);
        return copy;
    }

    @Override
    public void clear() {
        groups.clear();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Sheet<?, ?, ?> other)) return false;
        return this.entries().equals(other.entries());
    }

    @Override
    public int hashCode() {
        return entries().hashCode();
    }

    @Override
    public String toString() {
        return "%s{groups=%d, totalSize~%d}".formatted(getClass().getSimpleName(), groupCount(), size());
    }
}
