package io.github.juicefries.fct.util;

import java.util.LinkedHashMap;

/**
 * A {@link Sheet} implementation backed by {@link LinkedHashMap}.
 *
 * <p>Same semantics as {@link HashSheet}, but keeps insertion order for both
 * groups and keys. Not thread-safe; null groups, keys and values are supported.</p>
 *
 * @param <G> group type
 * @param <K> key type
 * @param <V> value type
 * @since 1.0.7
 */
public class LinkedHashSheet<G, K, V> extends HashSheet<G, K, V> {

    public LinkedHashSheet() {
        super(LinkedHashMap::new, LinkedHashMap::new);
    }

    @Override
    public LinkedHashSheet<G, K, V> copy() {
        LinkedHashSheet<G, K, V> copy = new LinkedHashSheet<>();
        forEach(copy::put);
        return copy;
    }
}
