package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.CursorEnterEvent;


public interface CursorEnterListener extends CallbackListener {

    void enter(CursorEnterEvent e);

    void leave(CursorEnterEvent e);

    default Class<? extends CallbackListener> getMountType() {
        return CursorEnterListener.class;
    }

}
