package io.github.juicefries.fct.event;

import io.github.juicefries.fct.util.EventObject;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * <h2>Window size event</h2>
 * <p>
 *     Used to describe window logical size events.
 *     <br>
 *     Used for {@link WindowSizeListener}.
 * </p>
 * @since 1.0.8
 * @author juicefries
 * @see WindowSizeListener
 * @version 1.0
 */
public final class WindowSizeEvent extends EventObject {

    /**
     * Type constants for window size events.
     * @since 1.0.8
     * @see WindowSizeEvent
     * @see #type()
     */
    public final static String WINDOW_SIZE_EVENT = registerEventType(WindowSizeEvent.class,"Size");

    /**
     * The logical width of the window.
     * @since 1.0.8
     * @see #width()
     */
    private int width = 0;

    /**
     * The logical height of the window.
     * @since 1.0.8
     * @see #height()
     */
    private int height = 0;

    /**
     * Constructor of the window logical size event object
     * @since 1.0.8
     * @see WindowSizeEvent
     */
    private WindowSizeEvent() {

    }

    /**
     * Construct window size event
     *
     * <p>
     *     Event object used to construct window logical size events.
     *     <br>
     *     Basically does not check values, not recommended to pass values arbitrarily.
     * </p>
     *
     * @param source The source of the current event.
     * @param width The logical width of the current event window.
     * @param height The logical height of the current event window.
     * @return Constructed window logical size event object.
     * @since 1.0.8
     * @see WindowSizeEvent
     * @see #width()
     * @see #height()
     * @see #type()
     * @see #getSource()
     */
    public static @NotNull WindowSizeEvent event(Object source, int width, int height) {
        WindowSizeEvent e = new WindowSizeEvent();
        e.type = WINDOW_SIZE_EVENT;
        e.source = source;
        e.width = width;
        e.height = height;
        return e;
    }

    /**
     * Construct window size event
     *
     * <p>
     *     Event object used to construct window logical size events.
     *     <br>
     *     Basically does not check values, not recommended to pass values arbitrarily.
     * </p>
     *
     * @param width The logical width of the current event window.
     * @param height The logical height of the current event window.
     * @return Constructed window logical size event object.
     * @since 1.0.8
     * @see WindowSizeEvent
     * @see #width()
     * @see #height()
     * @see #type()
     * @see #event(Object, int, int)
     */
    public static @NotNull WindowSizeEvent event(int width, int height) {
        return event(null,width,height);
    }

    /**
     * The width of the window.
     * <p>
     *     The logical width of the window.
     * </p>
     * @return Returns the logical width of the window.
     * @since 1.0.8
     * @see #width
     */
    public int width() {
        return width;
    }

    /**
     * The height of the window.
     * <p>
     *     The logical height of the window.
     * </p>
     * @return Returns the logical height of the window.
     * @since 1.0.8
     * @see #height
     */
    public int height() {
        return height;
    }

    /**
     * Copy the current event object
     * <p>
     *     Copy the event object of the current window's logical size.
     *     <br>
     *     Use this method with {@link #event(Object, int, int)}
     *     directly to construct a new object for copying.
     * </p>
     * @return Return the currently copied object.
     * @since 1.0.8
     * @see #event(Object, int, int)
     */
    @Override
    public @NotNull WindowSizeEvent copy() {
        return event(source,width,height);
    }

    @Override
    public String toString() {
        return "%s[width=%d,height=%d]".formatted(getClass().getSimpleName(), width, height);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        WindowSizeEvent that = (WindowSizeEvent) o;
        return Objects.equals(type, that.type) &&
                source == that.source &&
                width == that.width &&
                height == that.height;
    }

    @Override
    public int hashCode() {
        return Objects.hash(type,source,width, height);
    }

}
