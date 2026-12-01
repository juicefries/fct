package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.ScrollEvent;

@FunctionalInterface
public interface ScrollListener extends CallbackListener {

    void scroll(ScrollEvent e);

    default Class<? extends CallbackListener> getMountType() {
        return ScrollListener.class;
    }

}
