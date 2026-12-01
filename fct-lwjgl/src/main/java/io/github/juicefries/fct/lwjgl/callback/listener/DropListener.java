package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.DropEvent;

@FunctionalInterface
public interface DropListener extends CallbackListener {

    void drop(DropEvent e);

    default Class<? extends CallbackListener> getMountType() {
        return DropListener.class;
    }

}
