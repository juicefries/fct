package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.SizeEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class SizeAdapter extends CallbackAdapter implements SizeListener {

    public SizeAdapter() {

    }

    @Override
    public void size(SizeEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull SizeListener mount(SizeListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }

        return mount(SizeListener.class,listener);
    }

}
