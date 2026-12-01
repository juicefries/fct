//
// Created by juicefries
// The project name is fct
// Data 2026/11/13 01:22
//

package io.github.juicefries.fct.lwjgl.callback;

import io.github.juicefries.fct.util.Ret;
import org.jetbrains.annotations.Contract;

import java.util.function.Function;

public final class BehaviorParameterBuilder<V> {

    DefaultBehaviorParameter<V> behaviorParameter;

    @Contract(pure = true)
    BehaviorParameterBuilder() {

    }

    @Contract("_ -> this")
    public BehaviorParameterBuilder<V> initialValue(V value) {
        behaviorParameter.initialValue = value;
        behaviorParameter.value = value;
        return this;
    }

    @Contract("_ -> this")
    public BehaviorParameterBuilder<V> defaultValue(V value) {
        behaviorParameter.defaultValue = value;
        return this;
    }

    @Contract("null -> fail")
    public BehaviorParameterBuilder<V> inquiry(Ret<V> inquiry) {
        if (inquiry == null) {
            throw new NullPointerException("inquiry is null!");
        }

        behaviorParameter.inquiry = inquiry;
        return this;
    }

    @Contract("null -> fail")
    public BehaviorParameterBuilder<V> overwrite(Function<BehaviorParameter<V>, BehaviorParameter.ModifyTo<V>> overwrite) {
        if (overwrite == null) {
            throw new NullPointerException("overwrite is null!");
        }
        behaviorParameter.apply = overwrite;
        return this;
    }

    @Contract(pure = true)
    public BehaviorParameter<V> result() {
        var value = behaviorParameter;
        behaviorParameter = null;
        return value;
    }

}
