package io.github.juicefries.fct.event;

import io.github.juicefries.fct.util.EventObject;
import org.jetbrains.annotations.NotNull;

public final class FrameBuffersSizeEvent extends EventObject {

    public final static String FRAME_BUFFER_SIZE_EVENT = registerEventType(FrameBuffersSizeEvent.class,"Size");

    int width = 0;
    int height = 0;

    private FrameBuffersSizeEvent() {

    }

    public static @NotNull FrameBuffersSizeEvent event(Object source, int width, int height) {
        FrameBuffersSizeEvent e = new FrameBuffersSizeEvent();
        e.type = FRAME_BUFFER_SIZE_EVENT;
        e.source = source;
        e.width = width;
        e.height = height;
        return e;
    }

    public static @NotNull FrameBuffersSizeEvent event(int width, int height) {
        return event(null,width,height);
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    @Override
    public @NotNull FrameBuffersSizeEvent copy() {
        return event(source,width,height);
    }
}
