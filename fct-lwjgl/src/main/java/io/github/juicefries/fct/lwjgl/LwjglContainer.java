//
// Created by juicefries
// The project name is fct
// Data 2026/11/13 18:36
//

package io.github.juicefries.fct.lwjgl;

import io.github.juicefries.fct.lwjgl.callback.Event;
import io.github.juicefries.fct.util.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2i;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL;
import org.lwjgl.system.MemoryUtil;

import java.lang.Math;
import java.util.Objects;

public final class LwjglContainer implements Runnable {

    private final static Logger log = LogManager.getLogger(LwjglContainer.class);

    private final static Lock WCL = Lock.build("WindowCreateLock");
    private final static Lock WSL = Lock.build("WindowSheetLock");
    private final static Sheet<Long,String,Object> WINDOW = new HashSheet<>();
    public final static String EVENT = "Event";
    public final static String NULL = "Null";
    public final static String CONFIGURATION_AT_CREATION = "ConfigurationAtCreation";
    public final static String LWJGL_CONTAINER = "LwjglContainer";

    final long window;

    @Contract(pure = true)
    private LwjglContainer(long window) {
        this.window = window;
    }



    // ========================= OTM =========================

    public void show() {
        GLFW.glfwShowWindow(window);
    }

    public void hide() {
        GLFW.glfwHideWindow(window);
    }

    public void free() {
        LwjglContainer.free(window);
    }

    public void setIME(boolean imeOpen) {
        var container = Event.get(window);
        container.getIME().set(imeOpen);
    }

    public void swapBuffers(){
        GLFW.glfwSwapBuffers(window);
    }

    @Override
    public void run() {
        Event.run(window);
    }

    // ========================= SET =========================

    // ========================= GET =========================

    public long getWindow() {
        return window;
    }

    // ========================= SSS =========================

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        LwjglContainer that = (LwjglContainer) o;
        return window == that.window;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(window);
    }

    @Override
    public String toString() {
        return "%s[window=%d]".formatted(getClass().getSimpleName(), window);
    }


    // ========================= S-OTM =========================

    public static long create(LwjglConfig lwjglConfig) {
        //noinspection ReassignedVariable
        var config = lwjglConfig;
        if (config == null) {
            log.warn("LwjglConfig is null, has reverted to default settings.");
            config = new LwjglConfig(true);
        }

        var width =Math.max(config.getWidth(),0);
        var height = Math.max(config.getHeight(),0);
        var title = config.getTitle();
        var monitor = config.getMonitor();
        var share = config.getShare();
        var hints = config.toHints();
        var center = config.isCenter();
        //noinspection ReassignedVariable
        WindowHint[] window_point_hint = null;
        if (center) {
            var point = GLFWUtil.center(monitor,new Vector2i(width,height));
            window_point_hint = new WindowHint[2];
            window_point_hint[0] = WindowHint.POSITION_X.set(point.x);
            window_point_hint[1] = WindowHint.POSITION_Y.set(point.y);
        }

        long window;
        synchronized (WCL) {
            WindowHint.reset();
            Array.forArr(hints, WindowHint::apply);
            if (window_point_hint != null) {
                Array.forArr(window_point_hint, WindowHint::apply);
            }
            window = GLFW.glfwCreateWindow(width,height,title,monitor,share);
        }

        if (window == MemoryUtil.NULL) {
            throw new IllegalArgumentException("Invalid window!");
        }
        GLFW.glfwMakeContextCurrent(window);
        GL.createCapabilities();
        if (config.isAutomaticBindCallbackContainer()) {
            Event.bind(window);
            synchronized (WSL) {
                WINDOW.put(window,EVENT,Event.get(window));
            }
        }
        synchronized (WSL) {
            WINDOW.put(window,NULL,null);
            WINDOW.put(window,CONFIGURATION_AT_CREATION,config.copy());
            WINDOW.put(window,LWJGL_CONTAINER,new LwjglContainer(window));
        }
        return window;
    }

    public static LwjglContainer build(LwjglConfig lwjglConfig) {
        long window = create(lwjglConfig);
        Object val = get(window,LWJGL_CONTAINER);
        LwjglContainer lc = new LwjglContainer(window);
        if (val == null) {
            synchronized (WSL) {
                WINDOW.put(window,LWJGL_CONTAINER,lc);
                return lc;
            }
        }
        if (!(val instanceof LwjglContainer container)) {
            WINDOW.put(window,LWJGL_CONTAINER,lc);
            return lc;
        }
        return container;
    }

    public static void free(long window) {
        synchronized (WSL) {
            LwjglConfig cac = getConfigurationAtCreation(window);
            if (cac != null) {
                if (cac.isAutomaticBindCallbackContainer()) {
                    Event.free(window);
                }
            }

            GLFW.glfwDestroyWindow(window);
            synchronized (WCL) {
                WINDOW.removeGroup(window);
            }
        }
    }

    public static Object get(long window,String key) {
        synchronized (WSL) {
            return WINDOW.get(window,key);
        }
    }

    public static Object getNull(long window) {
        return WINDOW.get(window,NULL);
    }

    public static @Nullable LwjglConfig getConfigurationAtCreation(long window) {
        synchronized (WSL) {
            Object val = get(window, CONFIGURATION_AT_CREATION);
            if (val == null) {
                return null;
            }

            if (!(val instanceof LwjglConfig config)) {
                return null;
            }

            return config;
        }
    }

    // ========================= =========================
    // ========================= =========================

}
