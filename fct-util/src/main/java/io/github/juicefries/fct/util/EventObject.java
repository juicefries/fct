//
// Created by juicefries
// The project name is fct
// Data 2026/11/11 02:36
//

package io.github.juicefries.fct.util;

import io.github.juicefries.fct.sign.ApiSign;
import io.github.juicefries.fct.sign.CopyFailedException;
import io.github.juicefries.fct.sign.Copyable;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * <h2>EventObject</h2>
 *
 * <p>
 *     The basic event object of {@link io.github.juicefries.fct FCT} is basically just a marker,
 *     <br>
 *     used to pass all types of events to {@link ActionListener}.
 *     <br>
 *     The default event constants provided by {@link io.github.juicefries.fct FCT} are generally registered here first before being assigned values.
 *     <br>
 *     This class and its subclasses are not recommended to provide any setter methods,
 *     <br>
 *     and are only recommended to be used as read-only event data.
 * </p>
 *
 * @since 1.0.7.2
 * @version 1.1
 * @author juicefries
 * @see Copyable
 */
@ApiSign.ReadOnly
public abstract class EventObject implements Copyable {

    /**
     * Lock of the event type registry.
     * @since 1.0.7.2
     * @see #types
     * @see #registerEventType
     * @see #getEventTypes()
     */
    private final static Lock EVENT_OBJECT_TYPE_LOCK = Lock.build("EventObjectTypeLock");

    /**
     * Event type registry.
     * @since 1.0.7.2
     * @see #registerEventType
     * @see #getEventTypes()
     * @see #EVENT_OBJECT_TYPE_LOCK
     */
    private final static Set<String> types = ConcurrentHashMap.newKeySet();

    /**
     * Invalid event
     * @since 1.0.8
     * @see #registerEventType
     * @see #getEventTypes
     * @see #type
     * @see #type()
     */
    public final static String INVALID_EVENT = registerEventType(EventObject.class,"Invalid");

    /**
     * The source object of the event object.
     *
     * <p>
     *     Marked {@code transient} so that a subclass which chooses to implement
     *     {@link java.io.Serializable} will not try to serialize the source reference.
     *     This class itself is not serializable.
     * </p>
     *
     * @since 1.0.8
     * @see #getSource
     * @see EventObject
     */
    protected transient Object source;

    /**
     * event of type
     * @since 1.0.8
     * @see #type()
     */
    protected String type = INVALID_EVENT;

    /**
     * Copy the current event object
     *
     * <p>
     *     Event objects are normally used as read-only data, so a single instance
     *     is usually enough and copying is rarely needed.
     *     <br>
     *     Copying is still allowed for safety: a listener that needs to keep the
     *     event past the current dispatch can take a copy instead of relying on
     *     the original instance staying unchanged.
     * </p>
     *
     * @return A copy of the current event object.
     * @since 1.0.7.2
     * @see EventObject
     */
    @Override
    public abstract EventObject copy();

    /**
     * Get current event of type
     *
     * <p>
     *     Returns the event type name of the current event object.
     *     <br>
     *     An instance of the event class is usually enough to identify the type;
     *     this string form is mainly a fallback for code that only has primitive
     *     fields. Class comparison is preferred when possible.
     * </p>
     *
     * @return the event type name
     * @since 1.0.7.2
     * @see EventObject
     */
    @ApiSign.NotRecommended
    public String type() {
        return type;
    }

    /**
     * Get the source object of the event.
     *
     * <p>
     *     Used to obtain the source object of the event,
     *     <br>
     *     but usually not useful; it can be used for debugging.
     * </p>
     *
     * @return The source object of the event.
     * @since 1.0.8
     */
    public Object getSource() {
        return source;
    }

    /**
     * To string
     *
     * <p>
     *     The event object of simple name + type.
     * </p>
     *
     * @return EventObject string
     * @since 1.0.8
     * @see #type
     */
    @Override
    public String toString() {
        return "%s-%s".formatted(getClass().getSimpleName(), type());
    }

    /**
     * Register event type
     *
     * <p>
     *     Used to register event constants.
     *     <br>
     *     For debugging.
     * </p>
     *
     * @param type the event type name to register, not {@code null} or blank
     * @return the registered type name, prefixed with {@code Event-}
     * @since 1.0.8
     * @throws NullPointerException     The event type name cannot be null.
     * @throws IllegalArgumentException The event type name cannot be an empty string.
     * @throws IllegalArgumentException The event type name cannot be one that already exists.
     * @deprecated The reason this method is deprecated is that it's more likely to cause name conflicts.
     */
    @Contract("null -> fail")
    @Deprecated(since = "1.0.8",forRemoval = true)
    protected static @NotNull String registerEventType(String type) {
        if (type == null) {
            throw new NullPointerException("type is null!");
        }
        if (type.isBlank()) {
            throw new IllegalArgumentException("The event type cannot be empty or a blank character!");
        }
        synchronized (EVENT_OBJECT_TYPE_LOCK) {
            var val = "Event-%s".formatted(type);
            if (types.contains(val)) {
                throw new IllegalArgumentException("This event type already exists! type:%s.".formatted(val));
            }
            types.add(val);
            return val;
        }
    }


    /**
     * Register event type for a specific event class
     *
     * <p>
     *     Like {@link #registerEventType(String)}, but the registered name is
     *     prefixed with the simple name of {@code type} instead of {@code Event-},
     *     so event names from different event classes cannot collide.
     *     <br>
     *     For example, {@code registerEventType(KeyEvent.class, "Press")}
     *     registers {@code KeyEvent-Press}.
     * </p>
     *
     * @param type the event class the type belongs to, not {@code null}
     * @param name the event type name to register, not {@code null} or blank
     * @return the registered type name, formatted as {@code <SimpleClassName>-<name>}
     * @since 1.0.8
     * @see #registerEventType(String)
     * @see #getEventTypes()
     * @throws NullPointerException     The event class or the event name is null.
     * @throws IllegalArgumentException The event name is blank.
     * @throws IllegalArgumentException The event type name already exists.
     */
    @Contract("null, _ -> fail; !null, null -> fail")
    protected static @NotNull String registerEventType(Class<? extends EventObject> type, String name) {
        if (type == null) {
            throw new NullPointerException("type is null!");
        }
        if (name == null) {
            throw new NullPointerException("name is null!");
        }
        if (name.isBlank()) {
            throw new IllegalArgumentException("The event name cannot be empty or a blank character!");
        }
        synchronized (EVENT_OBJECT_TYPE_LOCK) {
            var val = "%s-%s".formatted(type.getSimpleName(), name);
            if (types.contains(val)) {
                throw new IllegalArgumentException("This event type already exists! type:%s.".formatted(val));
            }
            types.add(val);
            return val;
        }
    }

    /**
     * Get all event types
     *
     * <p>
     *     Get all registered event types.
     * </p>
     *
     * @return all registered event types, in no particular order
     * @since 1.0.8
     */
    public static String[] getEventTypes() {
        synchronized (EVENT_OBJECT_TYPE_LOCK) {
            return types.toArray(String[]::new);
        }
    }

}
