package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.CharEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class CharAdapter extends CallbackAdapter implements CharListener {

    public CharAdapter() {

    }

    @Override
    public void input(CharEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull CharListener mount(CharListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(CharListener.class,listener);
    }

}
