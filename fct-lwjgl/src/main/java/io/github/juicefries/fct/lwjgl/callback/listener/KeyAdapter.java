//
// Created by juicefries
// The project name is fct
// Data 2026/11/13 02:05
//

package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.KeyEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class KeyAdapter extends CallbackAdapter implements KeyListener {

    public KeyAdapter() {

    }

    @Override
    public void press(KeyEvent e) {

    }

    @Override
    public void repeat(KeyEvent e) {

    }

    @Override
    public void release(KeyEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull KeyListener mount(KeyListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(KeyListener.class,listener);
    }

    @Contract("null -> fail")
    public static @NotNull KeyListener press(ActionCallback<KeyEvent> listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(new KeyAdapter() {
            @Override
            public void press(KeyEvent e) {
                listener.actionPerformed(e);
            }
        });
    }

    @Contract("null -> fail")
    public static @NotNull KeyListener repeat(ActionCallback<KeyEvent> listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(new KeyAdapter() {
            @Override
            public void repeat(KeyEvent e) {
                listener.actionPerformed(e);
            }
        });
    }

    @Contract("null -> fail")
    public static @NotNull KeyListener release(ActionCallback<KeyEvent> listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(new KeyAdapter() {
            @Override
            public void release(KeyEvent e) {
                listener.actionPerformed(e);
            }
        });
    }

}
