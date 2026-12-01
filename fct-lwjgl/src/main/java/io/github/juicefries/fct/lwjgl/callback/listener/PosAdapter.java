package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.PosEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class PosAdapter extends CallbackAdapter implements PosListener {

    public PosAdapter() {

    }

    @Override
    public void pos(PosEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull PosListener mount(PosListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(PosListener.class,listener);
    }

}
