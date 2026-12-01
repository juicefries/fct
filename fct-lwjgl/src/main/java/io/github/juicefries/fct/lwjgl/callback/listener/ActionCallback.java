package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.CallbackEventData;

@FunctionalInterface
public interface ActionCallback<E extends CallbackEventData> {

    void actionPerformed(E e);

}
