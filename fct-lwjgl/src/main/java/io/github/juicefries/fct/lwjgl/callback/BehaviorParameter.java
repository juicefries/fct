//
// Created by juicefries
// The project name is fct
// Data 2026/11/13 01:21
//

package io.github.juicefries.fct.lwjgl.callback;

import io.github.juicefries.fct.sign.ApiSign;

@ApiSign.ReadOnly
public interface BehaviorParameter<V> {

    V get();

    V getActualValue();

    V set(V value);

    V defaultValue();

    V initialValue();

    void reset();

    void overwrite();

    ModifyTo<V> modifyTo();

    record ModifyTo<T>(T old, T news) {
    }
}
