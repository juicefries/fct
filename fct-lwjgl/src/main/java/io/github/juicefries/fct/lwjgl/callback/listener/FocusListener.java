package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.FocusEvent;

@FunctionalInterface
public interface FocusListener extends CallbackListener {

    void focused(FocusEvent e);

    default Class<? extends CallbackListener> getMountType() {
        return FocusListener.class;
    }

}
