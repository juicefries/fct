package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.CursorPosEvent;

@FunctionalInterface
public interface CursorPosListener extends CallbackListener {

    void pos(CursorPosEvent e);

    default Class<? extends CallbackListener> getMountType() {
        return CursorPosListener.class;
    }

}
