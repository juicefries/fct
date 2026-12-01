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
// Data 2026/08/23 22:09
//

package io.github.juicefries.fct.lwjgl.callback;

import io.github.juicefries.fct.lwjgl.callback.handler.ButtonHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.CharHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.CloseHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.ContentScaleHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.CursorEnterHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.CursorPosHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.DropHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.FocusHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.FramebufferSizeHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.Handler;
import io.github.juicefries.fct.lwjgl.callback.handler.IMEStatusHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.KeyHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.MaximizeHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.MinimizedHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.PosHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.PreeditCandidateHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.PreeditHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.RefreshHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.ScrollHandler;
import io.github.juicefries.fct.lwjgl.callback.handler.SizeHandler;
import io.github.juicefries.fct.sign.Copyable;
import io.github.juicefries.fct.util.Lock;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFWCharCallback;
import org.lwjgl.glfw.GLFWCursorEnterCallback;
import org.lwjgl.glfw.GLFWCursorPosCallback;
import org.lwjgl.glfw.GLFWDropCallback;
import org.lwjgl.glfw.GLFWFramebufferSizeCallback;
import org.lwjgl.glfw.GLFWIMEStatusCallback;
import org.lwjgl.glfw.GLFWKeyCallback;
import org.lwjgl.glfw.GLFWMouseButtonCallback;
import org.lwjgl.glfw.GLFWPreeditCallback;
import org.lwjgl.glfw.GLFWPreeditCandidateCallback;
import org.lwjgl.glfw.GLFWScrollCallback;
import org.lwjgl.glfw.GLFWWindowCloseCallback;
import org.lwjgl.glfw.GLFWWindowContentScaleCallback;
import org.lwjgl.glfw.GLFWWindowFocusCallback;
import org.lwjgl.glfw.GLFWWindowIconifyCallback;
import org.lwjgl.glfw.GLFWWindowMaximizeCallback;
import org.lwjgl.glfw.GLFWWindowPosCallback;
import org.lwjgl.glfw.GLFWWindowRefreshCallback;
import org.lwjgl.glfw.GLFWWindowSizeCallback;
import org.lwjgl.system.Callback;

import java.lang.reflect.Modifier;

/**
 * 「回调名 → 默认 Handler 类」的注册表。
 *
 * <p>默认那一套（{@code Close → DefaultCloseHandler} 之类）在静态块里灌好，
 * 构造函数传 {@code false} 就能拿到一张空表，自己往里放。
 *
 * <p>{@code CallbackManager} 会用它反射造实例。
 *
 * @author DeepSeek (AI)
 * @since 0.0.3
 */
public final class Handlers extends HandlerClassMap implements Copyable {

    private final static Lock CHL = Lock.build("CallbackHandlerLock");
    private final static Handlers defaults = new Handlers(false);

    static {
        // 窗口
        defaults.put(GLFWWindowCloseCallback.class, CloseHandler.class);
        defaults.put(GLFWWindowFocusCallback.class, FocusHandler.class);
        defaults.put(GLFWWindowSizeCallback.class, SizeHandler.class);
        defaults.put(GLFWFramebufferSizeCallback.class, FramebufferSizeHandler.class);
        defaults.put(GLFWWindowPosCallback.class, PosHandler.class);
        defaults.put(GLFWWindowRefreshCallback.class, RefreshHandler.class);
        defaults.put(GLFWWindowContentScaleCallback.class, ContentScaleHandler.class);
        defaults.put(GLFWWindowMaximizeCallback.class, MaximizeHandler.class);
        defaults.put(GLFWWindowIconifyCallback.class, MinimizedHandler.class);

        // 键盘
        defaults.put(GLFWKeyCallback.class, KeyHandler.class);
        defaults.put(GLFWCharCallback.class, CharHandler.class);

        // 鼠标
        defaults.put(GLFWScrollCallback.class, ScrollHandler.class);
        defaults.put(GLFWCursorPosCallback.class, CursorPosHandler.class);
        defaults.put(GLFWDropCallback.class, DropHandler.class);
        defaults.put(GLFWCursorEnterCallback.class, CursorEnterHandler.class);
        defaults.put(GLFWMouseButtonCallback.class, ButtonHandler.class);

        // 输入法
        defaults.put(GLFWIMEStatusCallback.class, IMEStatusHandler.class);
        defaults.put(GLFWPreeditCallback.class, PreeditHandler.class);
        defaults.put(GLFWPreeditCandidateCallback.class, PreeditCandidateHandler.class);
    }

    private final static Handlers HANDLERS = new Handlers(defaults);

    public Handlers(boolean loadDefaults) {
        if (loadDefaults) {
            putAll(Handlers.defaults);
        }
    }

    public Handlers() {
        this(true);
    }

    Handlers(Handlers handlers) {
        putAll(handlers);
    }

    @Override
    @Contract(" -> new")
    public @NotNull Handlers copy() {
        return new Handlers(this);
    }


    @Contract(" -> new")
    public static @NotNull Handlers getHandlers() {
        return HANDLERS.copy();
    }

    @Contract(" -> new")
    public static @NotNull Handlers getDefaults() {
        return defaults.copy();
    }

    public static @NotNull Handlers getHandlersOrDefaults() {
        var handlers = getHandlers();
        if (handlers.isEmpty()) return getDefaults();
        return handlers;
    }

    @Contract("null -> fail")
    public static void setHandlers(Handlers handlers) {
        if (handlers == null) {
            throw new NullPointerException("handlers is null!");
        }
        if (handlers.isEmpty()) {
            throw new IllegalArgumentException("The passed-in handlers cannot be empty!");
        }
        synchronized (CHL) {
            HANDLERS.clear();
            HANDLERS.putAll(handlers);
        }
    }

    @Contract("null, _ -> fail; !null, null -> fail")
    public static void putHandler(Class<? extends Callback> callbackClass,
                                  Class<? extends Handler> handlerClass)
    {
        if (callbackClass == null) {
            throw new NullPointerException("callbackClass is null!");
        }
        if (handlerClass == null) {
            throw new NullPointerException("handlerClass is null!");
        }

        // 处理类必须是回调类的子类/实现
        if (!callbackClass.isAssignableFrom(handlerClass)) {
            throw new IllegalArgumentException(
                    "handlerClass " + handlerClass.getName() + " is not a subclass/implementation of callbackClass "
                            + callbackClass.getName());
        }

        // 回调类必须是抽象类（不能是接口，不能是具体类）
        if (callbackClass.isInterface() || !Modifier.isAbstract(callbackClass.getModifiers())) {
            throw new IllegalArgumentException(
                    "callbackClass must be an abstract class: " + callbackClass.getName());
        }

        // 处理类不能是接口/抽象类（必须可以 new）
        if (handlerClass.isInterface() || Modifier.isAbstract(handlerClass.getModifiers())) {
            throw new IllegalArgumentException(
                    "handlerClass must be a concrete class: " + handlerClass.getName());
        }

        synchronized (CHL) {
            HANDLERS.put(callbackClass, handlerClass);
        }
    }

}
