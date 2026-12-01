package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.CloseEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public abstract class CloseAdapter extends CallbackAdapter implements CloseListener {

    public CloseAdapter() {

    }

    @Override
    public void close(CloseEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull CloseListener mount(CloseListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(CloseListener.class,listener);
    }

}
