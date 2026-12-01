package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.ContentScaleEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class ContentScaleAdapter extends CallbackAdapter implements ContentScaleListener {

    public ContentScaleAdapter() {

    }

    @Override
    public void scale(ContentScaleEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull ContentScaleListener mount(ContentScaleListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(ContentScaleListener.class,listener);
    }

}
