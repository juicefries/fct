package io.github.juicefries.fct.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;

/**
 * A {@link Sheet} implementation backed by {@link HashMap}.
 *
 * <p>Not thread-safe; locking belongs to the caller. Groups and keys have no
 * iteration order. Null groups, keys and values are supported, matching
 * {@link HashMap} semantics. Use {@link LinkedHashSheet} when insertion order
 * matters.</p>
 *
 * @param <G> group type
 * @param <K> key type
 * @param <V> value type
 * @since 1.0.7
 */
@SuppressWarnings("Java9CollectionFactory")
public class HashSheet<G, K, V> implements Sheet<G, K, V> {

    private final Map<G, Map<K, V>> groups;
    private final Supplier<Map<K, V>> innerFactory;
    private int totalSize;

    public HashSheet() {
        this(HashMap::new, HashMap::new);
    }

    /**
     * Creates a sheet with custom backing map factories.
     *
     * @param outerFactory factory for the group map
     * @param innerFactory factory for each group's key map
     */
    protected HashSheet(Supplier<Map<G, Map<K, V>>> outerFactory,
                        Supplier<Map<K, V>> innerFactory) {
        this.groups = outerFactory.get();
        this.innerFactory = innerFactory;
    }

    // ========================= core =========================

    @Override
    public void put(G group, K key, V value) {
        Map<K, V> groupMap = groups.get(group);
        if (groupMap == null) {
            groupMap = innerFactory.get();
            groups.put(group, groupMap);
        }
        if (!groupMap.containsKey(key)) {
            totalSize++;
        }
        groupMap.put(key, value);
    }

    @Override
    public V get(G group, K key) {
        Map<K, V> groupMap = groups.get(group);
        return groupMap == null ? null : groupMap.get(key);
    }

    /**
     * Unlike {@code ArraySheet}, a present key with a null value returns null
     * instead of the default value; {@code defaultValue} is only used when the
     * key is absent.
     */
    @Override
    public V getOrDefault(G group, K key, V defaultValue) {
        Map<K, V> groupMap = groups.get(group);
        if (groupMap == null || !groupMap.containsKey(key)) {
            return defaultValue;
        }
        return groupMap.get(key);
    }

    @Override
    public boolean contains(G group, K key) {
        Map<K, V> groupMap = groups.get(group);
        return groupMap != null && groupMap.containsKey(key);
    }

    @Override
    public boolean containsGroup(G group) {
        return groups.containsKey(group);
    }

    /**
     * Removes one key; when the last key of a group is removed, the whole group
     * is dropped as well.
     */
    @Override
    public V remove(G group, K key) {
        Map<K, V> groupMap = groups.get(group);
        if (groupMap == null || !groupMap.containsKey(key)) {
            return null;
        }
        V oldValue = groupMap.remove(key);
        totalSize--;
        if (groupMap.isEmpty()) {
            groups.remove(group);
        }
        return oldValue;
    }

    // ========================= group =========================

    @Override
    public Collection<K> getKeys(G group) {
        Map<K, V> groupMap = groups.get(group);
        if (groupMap == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList<>(groupMap.keySet()));
    }

    @Override
    public Collection<V> getValues(G group) {
        Map<K, V> groupMap = groups.get(group);
        if (groupMap == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList<>(groupMap.values()));
    }

    @Override
    public Collection<V> removeGroup(G group) {
        Map<K, V> groupMap = groups.remove(group);
        if (groupMap == null) {
            return Collections.emptyList();
        }
        totalSize -= groupMap.size();
        return Collections.unmodifiableList(new ArrayList<>(groupMap.values()));
    }

    // ========================= views =========================

    @Override
    public Collection<G> groups() {
        return Collections.unmodifiableList(new ArrayList<>(groups.keySet()));
    }

    @Override
    public Collection<K> keys() {
        List<K> keys = new ArrayList<>(totalSize);
        for (Map<K, V> groupMap : groups.values()) {
            keys.addAll(groupMap.keySet());
        }
        return Collections.unmodifiableList(keys);
    }

    @Override
    public Collection<V> values() {
        List<V> values = new ArrayList<>(totalSize);
        for (Map<K, V> groupMap : groups.values()) {
            values.addAll(groupMap.values());
        }
        return Collections.unmodifiableList(values);
    }

    @Override
    public Collection<Entry<G, K, V>> entries() {
        List<Entry<G, K, V>> entries = new ArrayList<>(totalSize);
        for (Map.Entry<G, Map<K, V>> groupEntry : groups.entrySet()) {
            G group = groupEntry.getKey();
            for (Map.Entry<K, V> entry : groupEntry.getValue().entrySet()) {
                entries.add(new Entry<>(group, entry.getKey(), entry.getValue()));
            }
        }
        return Collections.unmodifiableList(entries);
    }

    // ========================= capacity =========================

    @Override
    public int size() {
        return totalSize;
    }

    @Override
    public int groupCount() {
        return groups.size();
    }

    @Override
    public int groupSize(G group) {
        Map<K, V> groupMap = groups.get(group);
        return groupMap == null ? 0 : groupMap.size();
    }

    @Override
    public boolean isEmpty() {
        return totalSize == 0;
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

    /**
     * Does not hold an internal lock; modifying this sheet during iteration
     * throws {@link java.util.ConcurrentModificationException}.
     */
    @Override
    public void forEach(SheetConsumer<G, K, V> action) {
        Objects.requireNonNull(action, "action");
        for (Map.Entry<G, Map<K, V>> groupEntry : groups.entrySet()) {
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
    public HashSheet<G, K, V> copy() {
        HashSheet<G, K, V> copy = new HashSheet<>();
        forEach(copy::put);
        return copy;
    }

    @Override
    public void clear() {
        groups.clear();
        totalSize = 0;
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
        return "%s{groups=%d, totalSize=%d}".formatted(getClass().getSimpleName(), groupCount(), size());
    }
}
