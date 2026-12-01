package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.FocusEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class FocusAdapter extends CallbackAdapter implements FocusListener {

    public FocusAdapter() {

    }

    @Override
    public void focused(FocusEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull FocusListener mount(FocusListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(FocusListener.class,listener);
    }

}
