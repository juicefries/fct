//
// Created by juicefries
// The project name is fct
// Data 2026/11/13 02:06
//

package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.CursorEnterEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class CursorEnterAdapter extends CallbackAdapter implements CursorEnterListener {

    public CursorEnterAdapter() {

    }

    @Override
    public void enter(CursorEnterEvent e) {

    }

    @Override
    public void leave(CursorEnterEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull CursorEnterListener mount(CursorEnterListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(CursorEnterListener.class,listener);
    }

    @Contract("null -> fail")
    public static @NotNull CursorEnterListener enter(ActionCallback<CursorEnterEvent> listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(new CursorEnterAdapter() {
            @Override
            public void enter(CursorEnterEvent e) {
                listener.actionPerformed(e);
            }
        });
    }

    @Contract("null -> fail")
    public static @NotNull CursorEnterListener leave(ActionCallback<CursorEnterEvent> listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(new CursorEnterAdapter() {
            @Override
            public void leave(CursorEnterEvent e) {
                listener.actionPerformed(e);
            }
        });
    }

}
