package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.RefreshEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class RefreshAdapter extends CallbackAdapter implements RefreshListener {

    public RefreshAdapter() {

    }

    @Override
    public void refresh(RefreshEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull RefreshListener mount(RefreshListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(RefreshListener.class,listener);
    }

}
