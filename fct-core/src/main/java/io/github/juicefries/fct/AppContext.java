/*
 * The MIT License (MIT)
 *
 * Copyright (c) 2026 juicefries
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 *
 */

//
// Created by juicefries
// The project name is fct
// Data 2026/10/07 17:21
//

package io.github.juicefries.fct;

import io.github.juicefries.fct.event.ActionEventComponent;
import io.github.juicefries.fct.event.ActionListener;
import io.github.juicefries.fct.event.EventListenerList;
import io.github.juicefries.fct.event.KeyboardFocusEvent;
import io.github.juicefries.fct.event.KeyboardFocusListener;
import io.github.juicefries.fct.event.StringEvent;
import io.github.juicefries.fct.sign.ApiSign;
import io.github.juicefries.fct.util.Array;
import io.github.juicefries.fct.util.Lock;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;

@ApiStatus.Experimental
public final class AppContext implements ActionEventComponent {

    private static final Logger log = LogManager.getLogger(AppContext.class);

    public final static String FOCUS_SWITCHING = "FocusSwitching";
    public final static String FOCUS_CLEAR = "FocusClear";
    public final static String STATUS_UPDATE = "StatusUpdate";

    final static ThreadLocal<AppContext> APP_CONTEXT_THREAD_LOCAL = new ThreadLocal<>();

    private final Lock updateDataLock = Lock.build("FCT.CC.UpdateDataLock");
    private final Lock focusComponentLock = Lock.build("FCT.CC.FocusComponentLock");

    volatile Component oldFocusComponent;
    volatile Component focusComponent;

    final EventListenerList listeners = new EventListenerList();
    RootContainer root;

    public AppContext() {

    }

    // ========================= OTM =========================

    public static void bind(AppContext context) {
        APP_CONTEXT_THREAD_LOCAL.set(context);
    }

    public static AppContext get() {
        return APP_CONTEXT_THREAD_LOCAL.get();
    }

    public static void remove() {
        APP_CONTEXT_THREAD_LOCAL.remove();
    }

    public void statusUpdate() {
        notice(STATUS_UPDATE);
    }

    @ApiSign.Dangerous(since = "1.0.3")
    @ApiSign.InternalApi(since = "1.0.3")
    public void cleanup() {
        synchronized (updateDataLock) {
            var context = root.appContext;
            if (context != null && context == this) {
                root.appContext = null;
            }
            root = null;
            var arr = getListeners();
            for (var l : arr) {
                if (l == null) continue;
                listeners.remove(ActionListener.class,l);
            }
        }
        synchronized (focusComponentLock) {
            oldFocusComponent = null;
            focusComponent = null;
        }
    }

    @Contract("null -> fail")
    public void loseFocus(Component comp) {
        if (comp == null) {
            throw new NullPointerException("comp is null!");
        }
        check();
        synchronized (focusComponentLock) {
            if (focusComponent == null || comp != focusComponent) return;
            oldFocusComponent = null;
            var old = focusComponent;
            focusComponent = null;
            notice(FOCUS_CLEAR);
            synchronized (updateDataLock) {
                var arr = old.getListeners(KeyboardFocusListener.class);
                for (var l : arr) {
                    if (l == null) continue;
                    l.lose(KeyboardFocusEvent.lose());
                }
            }
        }
    }

    @Contract("null -> fail")
    public void gainFocus(Component comp) {
        if (comp == null) {
            throw new NullPointerException("comp is null!");
        }
        if (!comp.isFocusable()) return;
        check();
        synchronized (focusComponentLock) {
            if (focusComponent != null && isFocused(comp)) return;
            oldFocusComponent = focusComponent;
            focusComponent = comp;

            notice(FOCUS_SWITCHING);

            synchronized (updateDataLock) {
                if (oldFocusComponent != null) {
                    var arr = oldFocusComponent.getListeners(KeyboardFocusListener.class);
                    for (var l : arr) {
                        if (l == null) continue;
                        l.lose(KeyboardFocusEvent.lose());
                    }
                }
                var arr = focusComponent.getListeners(KeyboardFocusListener.class);
                for (var l : arr) {
                    if (l == null) continue;
                    l.gain(KeyboardFocusEvent.gain());
                }
            }
        }
    }

    public void check() {
        synchronized (updateDataLock) {
            if (root == null) {
                throw new IllegalStateException("Invalid context, the current context has not yet been bound to any RootContainer!");
            }
        }
    }

    void notice(String s) {
        synchronized (updateDataLock) {
            Array.forArr(getListeners(), listener -> {
                if (listener == null) return;
                try {
                    listener.action(StringEvent.create(s));
                } catch (Exception e) {
                    log.error("An error occurred while performing the focus switch notification.", e);
                }
            });
        }
    }

    // ========================= BIND =========================

    @Contract("null -> fail")
    public void bind(RootContainer root) {
        if (root == null) {
            throw new NullPointerException("RootContainer is null!");
        }
        synchronized (updateDataLock) {
            if (this.root != null) {
                throw new IllegalArgumentException("The current context is already bound to a RootContainer!");
            }
            this.root = root;
            root.appContext = this;
        }
    }

    // ========================= ADD & REMOVE =========================

    @Override
    @Contract("null -> fail")
    public void addActionListener(ActionListener l) {
        if (l == null) {
            throw new NullPointerException("l is null!");
        }
        synchronized (updateDataLock) {
            listeners.add(ActionListener.class,l);
        }
    }

    @Override
    @Contract("null -> fail")
    public void removeActionListener(ActionListener l) {
        if (l == null) {
            throw new NullPointerException("l is null!");
        }
        synchronized (updateDataLock) {
            if (!Array.contains(l,getListeners())) {
                throw new IllegalArgumentException("The listener to be removed does not exist!");
            }
            listeners.remove(ActionListener.class,l);
        }
    }

    // ========================= SET =========================



    // ========================= GET =========================

    @Contract("null -> fail")
    public boolean isFocused(Component comp) {
        if (comp == null) {
            throw new NullPointerException("comp is null!");
        }
        synchronized (focusComponentLock) {
            check();
            boolean result = comp == focusComponent;
            if (result) {
                log.log(Level.ALL,"You are really idle, and so am I...");
            }

            return result;
        }
    }

    ActionListener[] getListeners() {
        synchronized (updateDataLock) {
            return listeners.getListeners(ActionListener.class);
        }
    }

    public Component getFocusComponent() {
        synchronized (focusComponentLock) {
            return focusComponent;
        }
    }

    @Override
    @Contract(pure = true)
    @Deprecated(since = "1.0.4",forRemoval = true)
    public EventListenerList getListenerList() {
        return listeners;
    }

    // ========================= EEE =========================

}
