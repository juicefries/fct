package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.DropEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class DropAdapter extends CallbackAdapter implements DropListener{

    public DropAdapter() {

    }

    @Override
    public void drop(DropEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull DropListener mount(DropListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(DropListener.class,listener);
    }

}
