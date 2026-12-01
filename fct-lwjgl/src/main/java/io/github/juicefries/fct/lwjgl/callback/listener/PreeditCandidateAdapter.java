package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.PreeditCandidateEvent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public abstract class PreeditCandidateAdapter extends CallbackAdapter
        implements PreeditCandidateListener
{

    public PreeditCandidateAdapter() {

    }

    @Override
    public void candidate(PreeditCandidateEvent e) {

    }

    @Contract("null -> fail")
    public static @NotNull PreeditCandidateListener mount(PreeditCandidateListener listener) {
        if (listener == null) {
            throw new NullPointerException("listener is null!");
        }
        return mount(PreeditCandidateListener.class,listener);
    }

}
