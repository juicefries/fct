//
// Created by juicefries
// The project name is fct
// Data 2026/11/18 00:17
//

package io.github.juicefries.fct;

import io.github.juicefries.fct.event.CursorEnterListener;
import io.github.juicefries.fct.event.WindowContentScaleListener;
import io.github.juicefries.fct.event.WindowEventComponent;
import io.github.juicefries.fct.event.WindowFocusListener;
import io.github.juicefries.fct.event.WindowFrameBufferSizeListener;
import io.github.juicefries.fct.event.WindowLifeListener;
import io.github.juicefries.fct.event.WindowMaximizedListener;
import io.github.juicefries.fct.event.WindowMinimizedListener;
import io.github.juicefries.fct.event.WindowMoveListener;
import io.github.juicefries.fct.event.WindowRefreshListener;
import io.github.juicefries.fct.event.WindowRestoredListener;
import io.github.juicefries.fct.event.WindowSizeListener;

public class RootContainer extends Container implements WindowEventComponent {

    public RootContainer() {

    }

    @Override
    public void paintBackground(Graphics g) {

    }

    // ========================= ADD =========================

    @Override
    public void addWindowLifeListener(WindowLifeListener l) {
        listenerList.add(WindowLifeListener.class,l);
    }

    @Override
    public void addWindowRefreshListener(WindowRefreshListener l) {
        listenerList.add(WindowRefreshListener.class,l);
    }

    @Override
    public void addWindowFocusListener(WindowFocusListener l) {
        listenerList.add(WindowFocusListener.class,l);
    }

    @Override
    public void addWindowMoveListener(WindowMoveListener l) {
        listenerList.add(WindowMoveListener.class,l);
    }

    @Override
    public void addWindowMaximizedListener(WindowMaximizedListener l) {
        listenerList.add(WindowMaximizedListener.class,l);
    }

    @Override
    public void addWindowMinimizedListener(WindowMinimizedListener l) {
        listenerList.add(WindowMinimizedListener.class,l);
    }

    @Override
    public void addWindowRestoredListener(WindowRestoredListener l) {
        listenerList.add(WindowRestoredListener.class,l);
    }

    @Override
    public void addWindowSizeListener(WindowSizeListener l) {
        listenerList.add(WindowSizeListener.class,l);
    }

    @Override
    public void addWindowFrameBufferSizeListener(WindowFrameBufferSizeListener l) {
        listenerList.add(WindowFrameBufferSizeListener.class,l);
    }

    @Override
    public void addWindowFBSListener(WindowFrameBufferSizeListener l) {
        addWindowFrameBufferSizeListener(l);
    }

    @Override
    public void addWindowContentScaleListener(WindowContentScaleListener l) {
        listenerList.add(WindowContentScaleListener.class,l);
    }

    @Override
    public void addWindowCSListener(WindowContentScaleListener l) {
        addWindowContentScaleListener(l);
    }

    @Override
    public void addCursorEnterListener(CursorEnterListener l) {
        listenerList.add(CursorEnterListener.class,l);
    }

    // ========================= REMOVE =========================

    @Override
    public void removeWindowLifeListener(WindowLifeListener l) {
        listenerList.remove(WindowLifeListener.class,l);
    }

    @Override
    public void removeWindowRefreshListener(WindowRefreshListener l) {
        listenerList.remove(WindowRefreshListener.class,l);
    }

    @Override
    public void removeWindowFocusListener(WindowFocusListener l) {
        listenerList.remove(WindowFocusListener.class,l);
    }

    @Override
    public void removeWindowMoveListener(WindowMoveListener l) {
        listenerList.remove(WindowMoveListener.class,l);
    }

    @Override
    public void removeWindowRestoredListener(WindowRestoredListener l) {
        listenerList.remove(WindowRestoredListener.class,l);
    }

    @Override
    public void removeWindowMaximizedListener(WindowMaximizedListener l) {
        listenerList.remove(WindowMaximizedListener.class,l);
    }

    @Override
    public void removeWindowMinimizedListener(WindowMinimizedListener l) {
        listenerList.remove(WindowMinimizedListener.class,l);
    }

    @Override
    public void removeWindowSizeListener(WindowSizeListener l) {
        listenerList.remove(WindowSizeListener.class,l);
    }

    @Override
    public void removeWindowFrameBufferSizeListener(WindowFrameBufferSizeListener l) {
        listenerList.remove(WindowFrameBufferSizeListener.class,l);
    }

    @Override
    public void removeWindowContentScaleListener(WindowContentScaleListener l) {
        listenerList.remove(WindowContentScaleListener.class,l);
    }

    @Override
    public void removeCursorEnterListener(CursorEnterListener l) {
        listenerList.remove(CursorEnterListener.class,l);
    }

}
