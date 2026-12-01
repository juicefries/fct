package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.CursorPosEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class CursorPosAdapter extends CallbackAdapter implements CursorPosListener {

    public CursorPosAdapter() {

    }

    @Override
    public void pos(CursorPosEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull CursorPosListener mount(CursorPosListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }

        return mount(CursorPosListener.class,listener);
    }
}
