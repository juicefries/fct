//
// Created by juicefries
// The project name is fct-util
//

package io.github.juicefries.fct.util;

import io.github.juicefries.fct.sign.Copyable;

import java.lang.Math;
import java.util.*;
import java.util.List;

/**
 * <h2>ArrayRegion</h2>
 *
 * <p>
 *     Default {@link Region} implementation backed by a palette and a short index array.<br>
 *     Each of the {@link Region#VOLUME} cells stores a palette index, so a mostly uniform
 *     region costs only a tiny palette instead of 4096 object references; the index array
 *     starts empty and grows on demand up to 8 KB.
 * </p>
 *
 * <p>
 *     The palette starts with the default type at index 0; every cell that was never written
 *     points at it. Cell types are shared by reference, never copied.
 * </p>
 *
 * @param <T> type of the content
 * @author juicefries
 * @author DeepSeekHarness-DeepSeek(AI)
 * @version 1.0
 * @since 1.0.7
 * @see Region
 */
public class
ArrayRegion<T> implements Region<T> {

    /** Palette index limit: indices are stored in a short, so at most 65536 entries. */
    private static final int MAX_PALETTE = 1 << 16;

    /** Smallest storage allocated on the first write; doubles up to {@link #VOLUME}. */
    private static final int MIN_STORAGE = 16;

    /** Type that fills every cell which was never written, like air. */
    T defaultType;

    /** Types used by this region; index 0 is always {@link #defaultType}. */
    Object[] palette;

    /** Number of used entries in {@link #palette}. */
    int paletteSize;

    /**
     * Palette index of every cell; all zero points at the default type.
     *
     * <p>
     *     The storage starts empty and grows on demand, so a region holding a single cell does not
     *     pay for the full 4096 entries.<br>
     *     Entries past the array end are implicitly the default type; {@link #clear()} keeps the
     *     grown storage and only zeroes it.
     * </p>
     */
    short[] region = new short[0];

    /**
     * Create a region whose default type is {@code null}.
     *
     * @since 1.0.7
     */
    public ArrayRegion() {
        this(null);
    }

    /**
     * Create a region filled with the given default type.
     *
     * @param defaultType type that fills every untouched cell, may be {@code null}
     * @since 1.0.7
     */
    public ArrayRegion(T defaultType) {
        this.defaultType = defaultType;
        this.palette = new Object[]{defaultType};
        this.paletteSize = 1;
    }

    /**
     * Clear the region.
     *
     * <p>
     *     Every cell is reset to the default type and the palette is rebuilt to hold only it.<br>
     *     This only clears the content, the instance stays fully usable afterwards.<br>
     *     The grown storage is kept, so a cleared region never pays the allocation again.
     * </p>
     *
     * @since 1.0.7
     */
    @Override
    public void clear() {
        palette = new Object[]{defaultType};
        paletteSize = 1;
        Arrays.fill(region, (short) 0);
    }

    /**
     * Put a type into one cell.
     *
     * <p>
     *     The coordinate is local to the region and must be inside 0..15 on every axis.<br>
     *     The previous type of the cell is returned, which is the default type for a cell
     *     that was never written.
     * </p>
     *
     * @param t type to put
     * @param x x coordinate, 0..15
     * @param y y coordinate, 0..15
     * @param z z coordinate, 0..15
     * @return the type that occupied the cell before
     * @throws IndexOutOfBoundsException any coordinate outside 0..15
     * @throws IllegalStateException     the palette already holds 65536 types
     * @since 1.0.7
     */
    @Override
    public T put(T t, int x, int y, int z) {
        int index = index(x, y, z);
        if (index >= region.length) {
            grow(index + 1);
        }
        int previousIndex = Short.toUnsignedInt(region[index]);
        T previous = typeAt(previousIndex);
        region[index] = (short) paletteIndex(t);
        return previous;
    }

    /**
     * Read one cell.
     *
     * <p>
     *     The coordinate is local to the region and must be inside 0..15 on every axis.<br>
     *     Cells never written, or every cell after {@link #clear()}, return the default type.
     * </p>
     *
     * @param x x coordinate, 0..15
     * @param y y coordinate, 0..15
     * @param z z coordinate, 0..15
     * @return the type currently in the cell
     * @throws IndexOutOfBoundsException any coordinate outside 0..15
     * @since 1.0.7
     */
    @Override
    public T get(int x, int y, int z) {
        int index = index(x, y, z);
        if (index >= region.length) {
            return defaultType;
        }
        return typeAt(Short.toUnsignedInt(region[index]));
    }

    /**
     * All types that currently appear in the region.
     *
     * <p>
     *     The default type is included, because every untouched cell is filled with it.<br>
     *     The returned list is an unmodifiable snapshot; changing it does not affect the region.
     * </p>
     *
     * @return snapshot of the types in use
     * @since 1.0.7
     */
    @Override
    public Collection<T> values() {
        if (paletteSize == 0) {
            return List.of();
        }
        List<T> result = new ArrayList<>(paletteSize);
        for (int i = 0; i < paletteSize; i++) {
            result.add(typeAt(i));
        }
        return Collections.unmodifiableList(result);
    }

    /**
     * Determine whether the current area contains only one type.
     *
     * <p>
     *     A region that was just created, or one that was just cleared, holds a single type
     *     (the default one) and therefore returns {@code true}.
     * </p>
     *
     * @return whether the region has a single type
     * @since 1.0.7
     */
    @Override
    public boolean isSolidColor() {
        return paletteSize <= 1;
    }

    /**
     * Determine whether the given type exists in the region.
     *
     * <p>
     *     Only the palette is scanned, never the 4096 cells.<br>
     *     An empty region returns {@code false}; a {@code null} argument is compared by
     *     value and never throws.
     * </p>
     *
     * @param t type to look for, may be {@code null}
     * @return whether the type appears in the region
     * @since 1.0.7
     */
    @Override
    public boolean contains(T t) {
        if (paletteSize == 0) {
            return false;
        }
        for (int i = 0; i < paletteSize; i++) {
            if (Objects.equals(palette[i], t)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Create a new region and copy every field of this one into it.
     *
     * <p>
     *     The index array and the palette are cloned, so later writes to the copy never
     *     touch this region.<br>
     *     The cell types themselves are shared, this is not a deep clone.
     * </p>
     *
     * @return a new independent region with the same content
     * @see Copyable#copy()
     * @since 1.0.7
     */
    @Override
    public ArrayRegion<T> copy() {
        ArrayRegion<T> copy = new ArrayRegion<>(defaultType);
        copy.palette = Arrays.copyOf(palette, palette.length);
        copy.paletteSize = paletteSize;
        copy.region = region.clone();
        return copy;
    }

    /**
     * Copy every field of this region into the given one.
     *
     * <p>
     *     The target is overwritten, not merged.<br>
     *     When the target is another {@link ArrayRegion} the fields are copied directly;
     *     any other {@link Region} is filled cell by cell through
     *     {@link #put(Object, int, int, int)}.
     * </p>
     *
     * @param target target region to overwrite
     * @throws NullPointerException target is {@code null}
     * @since 1.0.7
     */
    @Override
    public void copying(Region<T> target) {
        if (target == null) {
            throw new NullPointerException("target is null!");
        }
        if (target instanceof ArrayRegion<?> arrayTarget) {
            @SuppressWarnings("unchecked")
            ArrayRegion<T> typed = (ArrayRegion<T>) arrayTarget;
            typed.defaultType = defaultType;
            typed.palette = Arrays.copyOf(palette, palette.length);
            typed.paletteSize = paletteSize;
            typed.region = region.clone();
            return;
        }
        for (int y = 0; y < SIZE; y++) {
            for (int z = 0; z < SIZE; z++) {
                for (int x = 0; x < SIZE; x++) {
                    target.put(get(x, y, z), x, y, z);
                }
            }
        }
    }

    /**
     * Number of allocated index slots.
     *
     * <p>
     *     Zero while every cell is still the default type; grows on demand up to
     *     {@link #VOLUME}. Useful for memory estimates and tests that assert a uniform
     *     region did not materialize.
     * </p>
     *
     * @return current length of the index array
     * @since 1.0.7
     */
    public int storageLength() {
        return region.length;
    }

    /**
     * Palette index of the given type, appending it when it is new.
     *
     * <p>
     *     Linear search on purpose: a region usually holds a handful of types and the most
     *     recently written one is found first in practice.
     * </p>
     *
     * @param t type to look up
     * @return palette index of the type
     * @throws IllegalStateException the palette already holds 65536 types
     */
    private int paletteIndex(T t) {
        for (int i = 0; i < paletteSize; i++) {
            if (Objects.equals(palette[i], t)) {
                return i;
            }
        }
        if (paletteSize == palette.length) {
            if (paletteSize >= MAX_PALETTE) {
                throw new IllegalStateException("region palette overflow: " + paletteSize);
            }
            palette = Arrays.copyOf(palette, java.lang.Math.min(paletteSize * 2, MAX_PALETTE));
        }
        palette[paletteSize] = t;
        return paletteSize++;
    }

    /**
     * Read a type from the palette.
     *
     * @param index palette index
     * @return the type stored at that index
     */
    @SuppressWarnings("unchecked")
    private T typeAt(int index) {
        return (T) palette[index];
    }

    /**
     * Grow the storage until it holds the given index.
     *
     * <p>
     *     The capacity starts at {@link #MIN_STORAGE} and doubles, never passing {@link #VOLUME}.
     * </p>
     *
     * @param needed smallest capacity that can hold the written index plus one
     */
    private void grow(int needed) {
        int capacity = java.lang.Math.max(MIN_STORAGE, region.length);
        while (capacity < needed) {
            capacity <<= 1;
        }
        capacity = Math.min(capacity, VOLUME);
        region = Arrays.copyOf(region, capacity);
    }

    /**
     * Linear index of a cell: {@code y << 8 | z << 4 | x}.
     *
     * <p>
     *     Coordinates are local to the region and must be inside 0..15 on every axis.
     * </p>
     *
     * @param x x coordinate
     * @param y y coordinate
     * @param z z coordinate
     * @return linear index in 0..4095
     * @throws IndexOutOfBoundsException any coordinate outside 0..15
     */
    private static int index(int x, int y, int z) {
        if (x < 0 || x >= SIZE || y < 0 || y >= SIZE || z < 0 || z >= SIZE) {
            throw new IndexOutOfBoundsException(
                    "region coordinate out of range: (" + x + ", " + y + ", " + z + ")");
        }
        return (y << 8) | (z << 4) | x;
    }

}
