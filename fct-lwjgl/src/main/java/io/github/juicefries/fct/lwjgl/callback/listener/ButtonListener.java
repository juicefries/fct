package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.ButtonEvent;

public interface ButtonListener extends CallbackListener {

    void press(ButtonEvent e);

    void release(ButtonEvent e);

    @Override
    default Class<? extends CallbackListener> getMountType() {
        return ButtonListener.class;
    }

}
