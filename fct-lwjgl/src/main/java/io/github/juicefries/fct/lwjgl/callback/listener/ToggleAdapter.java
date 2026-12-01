//
// Created by juicefries
// The project name is fct
// Data 2026/11/13 02:04
//

package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.ToggleEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class ToggleAdapter extends CallbackAdapter implements ToggleListener {

    public ToggleAdapter() {

    }

    @Override
    public void maximized(ToggleEvent e) {

    }

    @Override
    public void minimized(ToggleEvent e) {

    }

    @Override
    public void restored(ToggleEvent e) {

    }

    @Contract("null -> fail; !null -> param1")
    public static @NotNull ToggleListener mount(ToggleListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return listener;
    }

    @Contract("null -> fail")
    public static @NotNull ToggleListener maximized(ActionCallback<ToggleEvent> listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(new ToggleAdapter() {
            @Override
            public void maximized(ToggleEvent e) {
                listener.actionPerformed(e);
            }
        });
    }

    @Contract("null -> fail")
    public static @NotNull ToggleListener minimized(ActionCallback<ToggleEvent> listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(new ToggleAdapter() {
            @Override
            public void minimized(ToggleEvent e) {
                listener.actionPerformed(e);
            }
        });
    }

    @Contract("null -> fail")
    public static @NotNull ToggleListener restored(ActionCallback<ToggleEvent> listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(new ToggleAdapter() {
            @Override
            public void restored(ToggleEvent e) {
                listener.actionPerformed(e);
            }
        });
    }

}
