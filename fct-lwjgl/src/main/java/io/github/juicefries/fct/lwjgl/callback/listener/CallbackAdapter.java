//
// Created by juicefries
// The project name is fct
// Data 2026/11/13 01:55
//

package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.sign.ApiSign;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.system.MemoryUtil;

import java.util.function.Consumer;

public abstract class CallbackAdapter implements CallbackListener {

    @Contract(pure = true)
    protected CallbackAdapter() {

    }

    static void checkParameters(long window, Consumer<?> e) {
        if (window == MemoryUtil.NULL) {
            throw new IllegalArgumentException("Invalid window!");
        }
        if (e == null) {
            throw new NullPointerException("fuc is null!");
        }
    }

    @ApiSign.NotRecommended(since = "1.0.6")
    @Contract("null, _ -> fail; !null, null -> fail")
    public static <T extends CallbackListener> @NotNull T mount(Class<T> type, T listener) {
        if (type == null) {
            throw new NullPointerException("type is null!");
        }
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        if (!type.isInstance(listener)) {
            throw new IllegalArgumentException("listener " + listener + " is not of type " + type);
        }
        listener.mount();
        return listener;
    }

}
