package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.FrameBufferSizeEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class FrameBufferSizeAdapter extends CallbackAdapter implements FrameBufferSizeListener {

    public FrameBufferSizeAdapter() {

    }

    @Override
    public void size(FrameBufferSizeEvent e) {

    }

    @Contract("null -> fail; !null -> param1")
    public static @NotNull FrameBufferSizeListener mount(FrameBufferSizeListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(FrameBufferSizeListener.class,listener);
    }

}
