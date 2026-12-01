package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.IMEStatusEvent;

@FunctionalInterface
public interface IMEStatusListener extends CallbackListener {

    void event(IMEStatusEvent e);

    default Class<? extends CallbackListener> getMountType() {
        return IMEStatusListener.class;
    }

}
