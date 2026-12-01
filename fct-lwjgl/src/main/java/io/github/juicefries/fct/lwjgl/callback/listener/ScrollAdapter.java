package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.ScrollEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class ScrollAdapter extends CallbackAdapter implements ScrollListener {

    private ScrollAdapter() {

    }

    @Override
    public void scroll(ScrollEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull ScrollListener mount(ScrollListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }

        return mount(ScrollListener.class,listener);
    }

}
