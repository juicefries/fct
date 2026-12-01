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
// Data 2026/10/02 23:40
//

package io.github.juicefries.fct.lwjgl;

import io.github.juicefries.fct.sign.Copyable;
import io.github.juicefries.fct.util.Lock;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;

public final class WindowHint implements Copyable {


    private final static Map<String, Integer> mapping = new ConcurrentHashMap<>();
    private final static Map<Integer, String> nameMapping = new ConcurrentHashMap<>();
    private final static Lock lock = Lock.build("WindowHint");

    static {
        initMapping();
    }

    // ========================= 窗口 =========================

    public final static WindowHint RESIZABLE = create("resizable", true);
    public final static WindowHint VISIBLE = create("visible", false);
    public final static WindowHint DECORATED = create("decorated", true);
    public final static WindowHint FOCUSED = create("focused", true);
    public final static WindowHint AUTO_ICONIFY = create("autoIconify", true);
    public final static WindowHint FLOATING = create("floating", false);
    public final static WindowHint MAXIMIZED = create("maximized", false);
    public final static WindowHint CENTER_CURSOR = create("centerCursor", true);
    public final static WindowHint TRANSPARENT_FRAMEBUFFER = create("transparentFramebuffer", false);
    public final static WindowHint FOCUS_ON_SHOW = create("focusOnShow", true);
    public final static WindowHint SCALE_TO_MONITOR = create("scaleToMonitor", false);
    public final static WindowHint SCALE_FRAMEBUFFER = create("scaleFramebuffer", true);
    public final static WindowHint MOUSE_PASSTHROUGH = create("mousePassthrough", false);
    public final static WindowHint POSITION_X = create("positionX", GLFW.GLFW_ANY_POSITION);
    public final static WindowHint POSITION_Y = create("positionY", GLFW.GLFW_ANY_POSITION);

    // ========================= 帧缓冲 =========================

    public final static WindowHint RED_BITS = create("redBits", 8);
    public final static WindowHint GREEN_BITS = create("greenBits", 8);
    public final static WindowHint BLUE_BITS = create("blueBits", 8);
    public final static WindowHint ALPHA_BITS = create("alphaBits", 8);
    public final static WindowHint DEPTH_BITS = create("depthBits", 24);
    public final static WindowHint STENCIL_BITS = create("stencilBits", 8);
    public final static WindowHint ACCUM_RED_BITS = create("accumRedBits", 0);
    public final static WindowHint ACCUM_GREEN_BITS = create("accumGreenBits", 0);
    public final static WindowHint ACCUM_BLUE_BITS = create("accumBlueBits", 0);
    public final static WindowHint ACCUM_ALPHA_BITS = create("accumAlphaBits", 0);
    public final static WindowHint AUX_BUFFERS = create("auxBuffers", 0);
    public final static WindowHint STEREO = create("stereo", false);
    public final static WindowHint SAMPLES = create("samples", 0);
    public final static WindowHint SRGB_CAPABLE = create("srgbCapable", false);
    public final static WindowHint DOUBLE_BUFFER = create("doubleBuffer", true);
    public final static WindowHint REFRESH_RATE = create("refreshRate", GLFW.GLFW_DONT_CARE);

    // ========================= 上下文 =========================

    public final static WindowHint CLIENT_API = create("clientApi", GLFW.GLFW_OPENGL_API);
    public final static WindowHint CONTEXT_CREATION_API = create("contextCreationApi", GLFW.GLFW_NATIVE_CONTEXT_API);
    public final static WindowHint CONTEXT_VERSION_MAJOR = create("contextVersionMajor", 1);
    public final static WindowHint CONTEXT_VERSION_MINOR = create("contextVersionMinor", 0);
    public final static WindowHint CONTEXT_ROBUSTNESS = create("contextRobustness", GLFW.GLFW_NO_ROBUSTNESS);
    public final static WindowHint CONTEXT_RELEASE_BEHAVIOR = create("contextReleaseBehavior", GLFW.GLFW_ANY_RELEASE_BEHAVIOR);
    public final static WindowHint OPENGL_FORWARD_COMPAT = create("openglForwardCompat", false);
    public final static WindowHint OPENGL_DEBUG_CONTEXT = create("openglDebugContext", false);
    public final static WindowHint OPENGL_PROFILE = create("openglProfile", GLFW.GLFW_OPENGL_ANY_PROFILE);
    public final static WindowHint CONTEXT_NO_ERROR = create("contextNoError", false);

    // ========================= 平台专属 =========================

    public final static WindowHint WIN32_KEYBOARD_MENU = create("win32KeyboardMenu", false);
    public final static WindowHint WIN32_SHOW_DEFAULT = create("win32ShowDefault", false);
    public final static WindowHint COCOA_GRAPHICS_SWITCHING = create("cocoaGraphicsSwitching", false);

    int hint;
    int value;

    @Contract(pure = true)
    public WindowHint(int hint, int value) {
        this.hint = hint;
        this.value = value;
    }

    public WindowHint(int hint,boolean value) {
        this(hint,convert(value));
    }

    @Contract("null, _ -> fail")
    public WindowHint(String hint, int value) {
        if (hint == null) {
            throw new NullPointerException("hint is null!");
        }
        if (hint.isEmpty()) {
            throw new IllegalArgumentException("Cannot be an empty string!");
        }
        this(toHint(hint),value);
    }

    @Contract("null, _ -> fail")
    public WindowHint(String hint, boolean value) {
        if (hint == null) {
            throw new NullPointerException("hint is null!");
        }
        if (hint.isEmpty()) {
            throw new IllegalArgumentException("Cannot be an empty string!");
        }
        this(hint,convert(value));
    }

    @Contract(pure = true)
    public int hint() {
        return hint;
    }
    
    @Contract(pure = true)
    public int value() {
        return value;
    }
    
    @Contract(pure = true)
    public @NotNull String toName() {
        return toHintName(hint);
    }
    
    @Contract(" -> new")
    public @NotNull WindowHint copy() {
        return new WindowHint(hint(),value());
    }
    
    @Override
    public @NotNull String toString() {
        return "WindowHint-%s[value=%d]".formatted(toHintName(hint), value);
    }
    @Override
    public boolean equals(Object o) {
        if (o == null) return false; 
        if (!(o instanceof WindowHint that)) return false;
        return hint == that.hint && value == that.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hint, value);
    }
    
    public void apply() {
        GLFW.glfwWindowHint(hint(),value());
    }
    
    @Contract("_ -> new")
    public @NotNull WindowHint set(int value) {
        return new WindowHint(this.hint(),value);
    }
    
    @Contract("_ -> new")
    public @NotNull WindowHint set(boolean value) {
        return set(convert(value));
    }

    // ========================= UTIL =========================

    public static void reset() {
        GLFW.glfwDefaultWindowHints();
    }

    @Contract("null, _ -> fail")
    public static @NotNull WindowHint create(String hint, int value) {
        if (hint == null) {
            throw new NullPointerException("hint is null!");
        }
        if (hint.isEmpty()) {
            throw new IllegalArgumentException("Cannot be an empty string!");
        }
        var val = toHint(hint);
        return new WindowHint(val,value);
    }

    @Contract("null, _ -> fail")
    public static @NotNull WindowHint create(String hint, boolean value) {
        return create(hint,convert(value));
    }
    
    @Contract("null -> fail")
    public static @NotNull WindowHint create(String hint) {
        return create(hint,false);
    }

    @Contract("null -> fail")
    public static int toHint(String hint) {
        if (hint == null) {
            throw new NullPointerException("hint is null!");
        }
        if (hint.isEmpty()) {
            throw new IllegalArgumentException("Cannot be an empty string!");
        }
        if (!mapping.containsKey(hint)) {
            throw new IllegalArgumentException("Unsupported hint! hint: %s.".formatted(hint));
        }
        var _hint_value = mapping.get(hint);
        if (_hint_value == null) {
            throw new NullPointerException("The constant for the hint mapping is null!");
        }
        return _hint_value;
    }

    @Contract(pure = true)
    public static @NotNull String toHintName(int hint) {
        String name = nameMapping.get(hint);
        return name != null ? name : "0x%08X".formatted(hint);
    }


    @Contract(pure = true)
    public static int convert(boolean bool) {
        if (bool) return GLFW.GLFW_TRUE;
        return GLFW.GLFW_FALSE;
    }

    @Contract(pure = true)
    public static boolean convert(int integer) {
        return integer == GLFW.GLFW_TRUE;
    }

    public static void addMapping(String name, int hint) {
        synchronized (lock) {
            mapping.put(name, hint);
            nameMapping.putIfAbsent(hint, name);
        }
    }

    private static void clearMapping() {
        synchronized (lock) {
            mapping.clear();
            nameMapping.clear();
        }
    }

    // 用来触发类加载
    @Contract(pure = true)
    public static void initialize() {

    }

    private static void initMapping() {
        clearMapping();

        // 窗口
        addMapping("resizable", GLFW.GLFW_RESIZABLE);
        addMapping("visible", GLFW.GLFW_VISIBLE);
        addMapping("decorated", GLFW.GLFW_DECORATED);
        addMapping("focused", GLFW.GLFW_FOCUSED);
        addMapping("autoIconify", GLFW.GLFW_AUTO_ICONIFY);
        addMapping("floating", GLFW.GLFW_FLOATING);
        addMapping("maximized", GLFW.GLFW_MAXIMIZED);
        addMapping("centerCursor", GLFW.GLFW_CENTER_CURSOR);
        addMapping("transparentFramebuffer", GLFW.GLFW_TRANSPARENT_FRAMEBUFFER);
        addMapping("focusOnShow", GLFW.GLFW_FOCUS_ON_SHOW);
        addMapping("scaleToMonitor", GLFW.GLFW_SCALE_TO_MONITOR);
        addMapping("scaleFramebuffer", GLFW.GLFW_SCALE_FRAMEBUFFER);
        addMapping("mousePassthrough", GLFW.GLFW_MOUSE_PASSTHROUGH);
        addMapping("positionX", GLFW.GLFW_POSITION_X);
        addMapping("positionY", GLFW.GLFW_POSITION_Y);

        // 帧缓冲
        addMapping("redBits", GLFW.GLFW_RED_BITS);
        addMapping("greenBits", GLFW.GLFW_GREEN_BITS);
        addMapping("blueBits", GLFW.GLFW_BLUE_BITS);
        addMapping("alphaBits", GLFW.GLFW_ALPHA_BITS);
        addMapping("depthBits", GLFW.GLFW_DEPTH_BITS);
        addMapping("stencilBits", GLFW.GLFW_STENCIL_BITS);
        addMapping("accumRedBits", GLFW.GLFW_ACCUM_RED_BITS);
        addMapping("accumGreenBits", GLFW.GLFW_ACCUM_GREEN_BITS);
        addMapping("accumBlueBits", GLFW.GLFW_ACCUM_BLUE_BITS);
        addMapping("accumAlphaBits", GLFW.GLFW_ACCUM_ALPHA_BITS);
        addMapping("auxBuffers", GLFW.GLFW_AUX_BUFFERS);
        addMapping("stereo", GLFW.GLFW_STEREO);
        addMapping("samples", GLFW.GLFW_SAMPLES);
        addMapping("srgbCapable", GLFW.GLFW_SRGB_CAPABLE);
        addMapping("doubleBuffer", GLFW.GLFW_DOUBLEBUFFER);
        addMapping("refreshRate", GLFW.GLFW_REFRESH_RATE);

        // 上下文
        addMapping("clientApi", GLFW.GLFW_CLIENT_API);
        addMapping("contextCreationApi", GLFW.GLFW_CONTEXT_CREATION_API);
        addMapping("contextVersionMajor", GLFW.GLFW_CONTEXT_VERSION_MAJOR);
        addMapping("contextVersionMinor", GLFW.GLFW_CONTEXT_VERSION_MINOR);
        addMapping("contextRobustness", GLFW.GLFW_CONTEXT_ROBUSTNESS);
        addMapping("contextReleaseBehavior", GLFW.GLFW_CONTEXT_RELEASE_BEHAVIOR);
        addMapping("openglForwardCompat", GLFW.GLFW_OPENGL_FORWARD_COMPAT);
        addMapping("openglDebugContext", GLFW.GLFW_OPENGL_DEBUG_CONTEXT);
        addMapping("openglProfile", GLFW.GLFW_OPENGL_PROFILE);
        addMapping("contextNoError", GLFW.GLFW_CONTEXT_NO_ERROR);

        // 平台专属
        addMapping("win32KeyboardMenu", GLFW.GLFW_WIN32_KEYBOARD_MENU);
        addMapping("win32ShowDefault", GLFW.GLFW_WIN32_SHOWDEFAULT);
        addMapping("cocoaGraphicsSwitching", GLFW.GLFW_COCOA_GRAPHICS_SWITCHING);
    }

}
