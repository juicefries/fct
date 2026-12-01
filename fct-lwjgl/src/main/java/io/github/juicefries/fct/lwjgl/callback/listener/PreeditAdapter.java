package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.PreeditEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class PreeditAdapter extends CallbackAdapter implements PreeditListener {

    public PreeditAdapter() {

    }

    @Override
    public void preedit(PreeditEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull PreeditListener mount(PreeditListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(PreeditListener.class,listener);
    }

}
