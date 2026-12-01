//
// Created by juicefries
// The project name is fct
// Data 2026/11/13 01:56
//

package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.ButtonEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class ButtonAdapter extends CallbackAdapter implements ButtonListener {

    public ButtonAdapter() {

    }

    @Override
    public void press(ButtonEvent e) {

    }

    @Override
    public void release(ButtonEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull ButtonListener mount(ButtonListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }

        return mount(ButtonListener.class,listener);
    }

    @Contract("null -> fail")
    public static @NotNull ButtonListener press(ActionCallback<ButtonEvent> listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(new ButtonAdapter() {
            @Override
            public void press(ButtonEvent e) {
                listener.actionPerformed(e);
            }
        });
    }

    @Contract("null -> fail")
    public static @NotNull ButtonListener release(ActionCallback<ButtonEvent> listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }

        return mount(new ButtonAdapter() {
            @Override
            public void release(ButtonEvent e) {
                listener.actionPerformed(e);
            }
        });
    }

}
