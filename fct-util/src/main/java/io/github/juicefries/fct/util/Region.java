package io.github.juicefries.fct.util;

import io.github.juicefries.fct.sign.Copyable;

import java.util.Collection;

/**
 * <h2>Region</h2>
 *
 * <p>
 *     A fixed 16 * 16 * 16 area, stored in palette form.
 *     <br>
 *     Every cell holds an index into the region palette, so the memory cost is 8 KB of short
 *     indices no matter how many types the region contains.
 *     <br>
 *     The whole area is filled with one default type (like air) until something else is put in.
 * </p>
 *
 * @param <T> type of the content
 * @author juicefries
 * @author DeepSeekHarness-DeepSeek(AI)
 * @version 1.0
 * @since 1.0.7
 */
public interface Region<T> extends Copyable {

    /** Side length of the region. */
    int SIZE = 16;

    /** Total number of cells in the region. */
    int VOLUME = SIZE * SIZE * SIZE;

    /**
     * Clear the region.
     *
     * <p>
     *     Every cell is reset to the default type and the palette is rebuilt to hold only it.<br>
     *     This only clears the content, it does not destroy the instance: the region stays
     *     fully usable afterwards.
     * </p>
     *
     * @since 1.0.7
     */
    void clear();

    /**
     * Put a type into one cell.
     *
     * <p>
     *     The coordinate is local to the region and must be inside 0..15 on every axis.<br>
     *     The default type is never ignored: putting it back only replaces the previous index.
     * </p>
     *
     * @param t type to put
     * @param x x coordinate, 0..15
     * @param y y coordinate, 0..15
     * @param z z coordinate, 0..15
     * @return the type that occupied the cell before
     * @throws IndexOutOfBoundsException any coordinate outside 0..15
     * @since 1.0.7
     */
    T put(T t, int x, int y, int z);

    /**
     * Read one cell.
     *
     * <p>
     *     Cells never written return the default type.<br>
     *     The coordinate is local to the region and must be inside 0..15 on every axis.
     * </p>
     *
     * @param x x coordinate, 0..15
     * @param y y coordinate, 0..15
     * @param z z coordinate, 0..15
     * @return the type currently in the cell
     * @throws IndexOutOfBoundsException any coordinate outside 0..15
     * @since 1.0.7
     */
    T get(int x, int y, int z);

    /**
     * All types that currently appear in the region.
     *
     * <p>
     *     The default type is included, because every untouched cell is filled with it.<br>
     *     The returned collection is a snapshot and cannot be used to modify the region.
     * </p>
     *
     * @return snapshot of the types in use
     * @since 1.0.7
     */
    Collection<T> values();

    /**
     * Determine whether the current area contains only one type.
     *
     * <p>
     *     Used to determine that the current area has one and only one type;<br>
     *     it also returns {@code true} when the region holds no allocated type at all.
     * </p>
     *
     * @return whether the region has a single type
     * @since 1.0.7
     */
    boolean isSolidColor();

    /**
     * Determine whether the given type exists in the region.
     *
     * <p>
     *     The check is done on the palette, so it does not scan all cells.<br>
     *     An empty region returns {@code false} and never throws a null pointer exception.
     * </p>
     *
     * @param t type to look for, may be {@code null}
     * @return whether the type appears in the region
     * @since 1.0.7
     */
    boolean contains(T t);

    /**
     * Create a new region and copy every field of this one into it.
     *
     * <p>
     *     This is a value copy, not a deep clone: the cell types themselves are shared.
     * </p>
     *
     * @return a new region with the same content
     * @see Copyable#copy()
     * @since 1.0.7
     */
    @Override
    Region<T> copy();

    /**
     * Copy every field of this region into the given one.
     *
     * <p>
     *     The target is overwritten, not merged.<br>
     *     A faster path is used when the target is an {@link ArrayRegion}, otherwise the
     *     content is copied cell by cell through {@link #put(Object, int, int, int)}.
     * </p>
     *
     * @param region target region to overwrite
     * @throws NullPointerException target is {@code null}
     * @since 1.0.7
     */
    void copying(Region<T> region);

}
