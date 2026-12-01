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
// Data 2026/08/08 03:27
//
package io.github.juicefries.fct.sign;

/**
 * Copyable
 * <p>
 *     Copy a new instance using the {@link #copy()} method,
 *     <br>
 *     The method only copies the values of fields and does not perform a deep clone.
 *     <br>
 *     The method itself does not need to throw {@link CopyFailedException},
 *     <br>
 *     Because field assignment rarely goes wrong, except in special cases,
 *     <br>
 *     Simply put, it is equivalent to copying the old content onto new paper.
 * </p>
 * @since 0.0.1
 * @author juicefries
 * @see CopyFailedException
 */
public interface Copyable {

    /**
     * <p>
     *     Create a new object and assign its own properties, overriding the blank object.
     *     <br>
     *     The method only copies the values of fields and does not perform a deep clone.
     *     <br>
     *     The method itself does not need to throw {@link CopyFailedException},
     *     <br>
     *     Because field assignment rarely goes wrong, except in special cases,
     *     <br>
     *     Simply put, it is equivalent to copying the old content onto new paper.
     * </p>
     * @return Return a new instance that has already been copied.
     * @throws CopyFailedException An error was thrown during copying.
     * @since 1.0.0
     * @see CopyFailedException
     */
    Copyable copy() throws CopyFailedException;

}
