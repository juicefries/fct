//
// Created by juicefries
// The project name is fct
// Data 2026/11/13 01:00
//

package io.github.juicefries.fct.lwjgl.callback;

import io.github.juicefries.fct.lwjgl.callback.handler.Handler;
import io.github.juicefries.fct.sign.ApiSign;
import org.jetbrains.annotations.ApiStatus;
import org.lwjgl.system.Callback;

import java.util.concurrent.ConcurrentHashMap;

@ApiStatus.Internal
@ApiSign.InternalApi
@ApiSign.Dangerous(since = "1.0.6")
sealed abstract class HandlerClassMap
        extends ConcurrentHashMap<Class<? extends Callback>, Class<? extends Handler>> permits Handlers
{

    HandlerClassMap() {
        super();
    }

}
