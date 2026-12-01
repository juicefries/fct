package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.ContentScaleEvent;

@FunctionalInterface
public interface ContentScaleListener extends CallbackListener {

    void scale(ContentScaleEvent e);

    default Class<? extends CallbackListener> getMountType() {
        return ContentScaleListener.class;
    }

}
