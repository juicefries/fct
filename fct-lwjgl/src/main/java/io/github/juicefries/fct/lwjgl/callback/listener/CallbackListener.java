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

package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.GLFWUtil;
import io.github.juicefries.fct.lwjgl.callback.Event;
import io.github.juicefries.fct.sign.ApiSign;
import io.github.juicefries.fct.lwjgl.callback.CallbackContainer;
import io.github.juicefries.fct.util.Listener;
import org.lwjgl.system.MemoryUtil;

/**
 * 回调监听器
 *
 * <p>
 *     用于挂在到{@link CallbackContainer}上的监听器，用于回调容器的事件分发。
 * </p>
 *
 * @since 1.0.6
 * @author juicefries
 */
public interface CallbackListener extends Listener {

    /**
     * 获取回调监听器的名称
     *
     * <p>
     *     在没有重写时返回{@code Unnamed+ClassSimpleName+CallbackListener}。
     * </p>
     *
     * @return 名称
     * @since 1.0.6
     */
    @Override
    default String name() {
        return "Unnamed" + getClass().getSimpleName() + "CallbackListener";
    }

    /**
     * 获取监听器的挂载类型
     *
     * <p>
     *     基本没有，但如果要用{@link #mount}则需要重写此方法，
     *     <br>
     *     若new已有监听器则无需重写。
     * </p>
     *
     * @return 挂载类型
     * @since 1.0.6
     * @see #mount
     */
    @ApiSign.NotRecommended
    default Class<? extends CallbackListener> getMountType() {
        return getClass();
    }

    /**
     * 挂载
     *
     * <p>
     *     用于挂载到{@link CallbackContainer}，一般不建议用，
     *     <br>
     *     但也是个可以的选择。
     * </p>
     *
     * @param window 窗口
     * @param <T> 回调监听器类型
     * @since 1.0.6
     * @see Event#add
     * @throws IllegalArgumentException 窗口句柄为{@link MemoryUtil#NULL}时抛出。
     */
    default <T extends CallbackListener> void mount(long window) {
        if (window == MemoryUtil.NULL) {
            throw new IllegalArgumentException("Invalid window!");
        }
        //noinspection unchecked
        Event.add(window,(Class<T>) getMountType(),(T) this);
    }

    /**
     * 挂载
     * <p>
     *     从当前线程获取窗口上下文，
     *     <br>
     *     在上下文的值为{@link MemoryUtil#NULL} 时将抛出错误。
     * </p>
     * @since 1.0.6
     * @throws IllegalArgumentException 当前上下文为{@link MemoryUtil#NULL}时抛出。
     */
    default void mount() {
        long window = GLFWUtil.getCurrentContext();
        if (window == MemoryUtil.NULL) {
            throw new IllegalArgumentException("Invalid context!");
        }
        mount(window);
    }

    /**
     * 移除
     *
     * <p>
     *     移除监听器
     * </p>
     *
     * @param window 窗口
     * @param <T> 回调监听器类型
     * @since 1.0.6
     * @see Event#remove
     * @throws IllegalArgumentException 窗口句柄为{@link MemoryUtil#NULL}时抛出。
     */
    default <T extends CallbackListener> void remove(long window) {
        if (window == MemoryUtil.NULL) {
            throw new IllegalArgumentException("Invalid window!");
        }
        //noinspection unchecked
        Event.remove(window,(Class<T>) getMountType(),(T) this);
    }

    /**
     * 移除
     * <p>
     *     从当前线程获取窗口上下文，
     *     <br>
     *     在上下文的值为{@link MemoryUtil#NULL} 时将抛出错误。
     * </p>
     * @since 1.0.6
     * @throws IllegalArgumentException 当前上下文为{@link MemoryUtil#NULL}时抛出。
     */
    default void remove() {
        long window = GLFWUtil.getCurrentContext();
        if (window == MemoryUtil.NULL) {
            throw new IllegalArgumentException("Invalid context!");
        }
        remove(window);
    }

}
