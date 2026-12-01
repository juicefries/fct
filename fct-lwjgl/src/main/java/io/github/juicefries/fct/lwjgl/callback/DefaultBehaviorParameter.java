//
// Created by juicefries
// The project name is fct
// Data 2026/11/13 01:22
//

package io.github.juicefries.fct.lwjgl.callback;

import io.github.juicefries.fct.util.Ret;
import org.jetbrains.annotations.Contract;

import java.util.function.Function;

final class DefaultBehaviorParameter<T> implements BehaviorParameter<T> {

    T initialValue;

    T defaultValue;

    T value;

    Ret<T> inquiry;

    Function<BehaviorParameter<T>, ModifyTo<T>> apply;

    ModifyTo<T> modifyTo;

    @Contract(pure = true)
    @Override
    public T get() {
        return value;
    }

    @Override
    public T getActualValue() {
        try {
            return inquiry.ret();
        } catch (Exception e) {
            throw new IllegalStateException("An error occurred during the query!", e);
        }
    }

    @Contract(mutates = "this")
    @Override
    public T set(T value) {
        T old = this.value;
        this.value = value;
        return old;
    }

    @Contract(pure = true)
    @Override
    public T defaultValue() {
        return defaultValue;
    }

    @Contract(pure = true)
    @Override
    public T initialValue() {
        return initialValue;
    }

    @Contract(mutates = "this")
    @Override
    public void reset() {
        value = defaultValue;
    }

    @Override
    public void overwrite() {
        try {
            modifyTo = apply.apply(this);
        } catch (Exception e) {
            throw new IllegalStateException("An error occurred during overwrite!", e);
        }
    }

    @Override
    @Contract(mutates = "this")
    public ModifyTo<T> modifyTo() {
        var val = modifyTo;
        modifyTo = null;
        return val;
    }

}
