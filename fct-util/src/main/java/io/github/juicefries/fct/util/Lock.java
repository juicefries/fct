/*
 * The MIT License (MIT)
 *
 * Copyright (c) 2026 juicefries
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 *
 */

//
// Created by juicefries
// The project name is fct
// Data 2026/08/08 04:18
//

package io.github.juicefries.fct.util;

import io.github.juicefries.fct.sign.ApiSign;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

import io.github.juicefries.fct.sign.Uninitialized;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * <h2>Lock</h2>
 *
 * <p>
 *     A named, immutable token used as a {@code synchronized} monitor.
 *     <br>
 *     It is not a {@link java.util.concurrent.locks.Lock Lock} implementation;
 *     the JVM does the locking.
 *     <br>
 *     Keep it in a {@code static final} field and pass it to {@code synchronized}.
 *     <br>
 *     The name is for debugging only: thread dumps show the class and address, not the name.
 *     <br>
 *     Equality is identity based, so two locks with the same name still guard different state.
 *     <br>
 *     Acquisition is reentrant and has no timeout, interruption or fairness policy.
 * </p>
 *
 * @author juicefries
 * @since 1.0.7
 * @version 1.3
 */
@ApiSign.ReadOnly(since = "1.0.7")
public final class Lock implements Uninitialized {

    /**
     * Name used by factories without an explicit name.
     * @since 1.0.7
     */
    public static final String DEFAULT_NAME = "Unnamed Lock";

    /**
     * Debug name; never null or blank.
     * @since 1.0.4
     */
    private final String name;

    /**
     * nanoTime stamp; separates same-named locks.
     * @since 1.0.0
     */
    private final long nanoTime;

    /**
     * Owning class, or {@code NoSource} if none.
     * @since 1.0.7
     */
    private final Class<?> source;

    private Lock(Class<?> source, String name) {
        this.source = source;
        this.name = name;
        this.nanoTime = System.nanoTime();
    }

    /**
     * Return the debugging name.
     *
     * @return the name given to a factory, or {@link #DEFAULT_NAME}
     * @since 1.0.7
     */
    @Contract(pure = true)
    public String name() {
        return name;
    }

    /**
     * Return the class this lock was created for.
     *
     * <p>
     *     Used by logging filters and assertions; it does not affect equality.
     * </p>
     *
     * @return the source class, or {@code null} when the lock has none
     * @since 1.0.7
     */
    @Contract(pure = true)
    public @Nullable Class<?> source() {
        return source == NoSource.class ? null : source;
    }

    /**
     * Always throw: a clone would be a second monitor guarding the same state.
     *
     * @throws CloneNotSupportedException always
     * @since 0.0.2
     * @deprecated cloning is forbidden; the method exists only to fail
     */
    @Contract(" -> fail")
    @Override
    @Deprecated(since = "0.0.1", forRemoval = true)
    public Lock clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("This class is not allowed to be cloned!");
    }

    /**
     * Return a debug string for this lock.
     *
     * @return for example {@code Lock[source=a.B,name=c,id=1f2e]}
     * @since 1.0.7
     */
    @Override
    public String toString() {
        String id = Long.toHexString(nanoTime);
        if (source == NoSource.class) {
            return "Lock[name=" + name + ",id=" + id + "]";
        }
        return "Lock[source=" + sourceName() + ",name=" + name + ",id=" + id + "]";
    }

    /**
     * Create a named lock without a source class.
     *
     * @param name debug name, non-null and non-blank
     * @return a new lock
     * @throws NullPointerException     name is {@code null}
     * @throws IllegalArgumentException name is blank
     * @since 1.0.7
     */
    @Contract("_ -> new")
    public static @NotNull Lock build(String name) {
        return build(NoSource.class, requireName(name));
    }

    /**
     * Create a lock for the given class, named {@link #DEFAULT_NAME}.
     *
     * @param clazz class the lock belongs to, non-null
     * @return a new lock
     * @throws NullPointerException clazz is {@code null}
     * @since 1.0.7
     */
    @Contract("_ -> new")
    public static @NotNull Lock build(Class<?> clazz) {
        return build(clazz, DEFAULT_NAME);
    }

    /**
     * Create a lock with no source class and the default name.
     *
     * @return a new lock
     * @since 1.0.7
     */
    @Contract(" -> new")
    public static @NotNull Lock build() {
        return build(NoSource.class);
    }

    /**
     * Create a lock for the given class with the given name.
     *
     * @param clazz class the lock belongs to, non-null
     * @param name  debug name, non-blank
     * @return a new lock
     * @throws NullPointerException     either argument is {@code null}
     * @throws IllegalArgumentException name is blank
     * @since 1.0.7
     */
    @Contract("_, _ -> new")
    public static @NotNull Lock build(Class<?> clazz, String name) {
        Objects.requireNonNull(clazz, "clazz is null!");
        return new Lock(clazz, requireName(name));
    }

    /**
     * Validate the name invariant: non-null and non-blank.
     *
     * @param name name to check
     * @return the same name
     * @throws NullPointerException     name is {@code null}
     * @throws IllegalArgumentException name is blank
     * @since 1.0.7
     */
    @Contract("_ -> param1")
    private static @NotNull String requireName(String name) {
        Objects.requireNonNull(name, "name is null!");
        if (name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank!");
        }
        return name;
    }

    /**
     * Return the source class name, falling back to the binary name for anonymous classes.
     *
     * @return display name of the source class
     * @since 1.0.7
     */
    private @NotNull String sourceName() {
        String canonical = source.getCanonicalName();
        return canonical != null ? canonical : source.getTypeName();
    }

    /**
     * <h2>NoSource</h2>
     *
     * <p>
     *     Sentinel source for locks created without a class.<br>
     *     Never instantiated; only its class literal is used.
     * </p>
     * @since 1.0.7
     */
    public final static class NoSource implements Serializable {

        @Serial
        private final static long serialVersionUID = 0X1145141919810L;

        private NoSource() {

        }

    }

}
