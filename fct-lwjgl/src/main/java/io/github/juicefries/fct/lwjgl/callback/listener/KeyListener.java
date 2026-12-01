package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.KeyEvent;

public interface KeyListener extends CallbackListener {

    /**
     * 按下
     * @param e KED
     * @since 1.0.7
     */
    void press(KeyEvent e);

    /**
     * 重复
     * @param e KED
     * @since 1.0.7
     */
    void repeat(KeyEvent e);

    /**
     * 释放
     * @param e KED
     * @since 1.0.7
     */
    void release(KeyEvent e);

    default Class<? extends CallbackListener> getMountType() {
        return KeyListener.class;
    }

}
