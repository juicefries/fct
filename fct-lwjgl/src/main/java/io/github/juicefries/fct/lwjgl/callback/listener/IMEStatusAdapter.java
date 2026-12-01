package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.IMEStatusEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class IMEStatusAdapter extends CallbackAdapter implements IMEStatusListener {

    public IMEStatusAdapter() {

    }

    @Override
    public void event(IMEStatusEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull IMEStatusListener mount(IMEStatusListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(IMEStatusListener.class,listener);
    }

}
