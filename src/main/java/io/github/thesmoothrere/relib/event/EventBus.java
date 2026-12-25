package io.github.thesmoothrere.relib.event;

import io.github.thesmoothrere.relib.api.Event;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

/**
 * Central dispatcher for {@link io.github.thesmoothrere.relib.api.Event} instances.
 * <p>
 * Listeners subscribe to a specific event type and are notified synchronously
 * when that event is posted.
 * </p>
 */
public final class EventBus {
    private EventBus() {
        /* This utility class should not be instantiated */
    }

    private static final Map<Class<? extends Event>, List<Consumer<? extends Event>>> LISTENER_MAP = new ConcurrentHashMap<>();

    /**
     * Registers a listener for the given event type.
     *
     * @param <T> the event type
     * @param eventClass the event class to listen for
     * @param listener the consumer that will handle the event
     */
    public static <T extends Event> void subscribe(Class<T> eventClass, Consumer<T> listener) {
        LISTENER_MAP.computeIfAbsent(eventClass, k -> new ArrayList<>()).add(listener);
    }

    /**
     * Dispatches an event to all registered listeners for its type.
     *
     * @param event the event to post
     */
    @SuppressWarnings("unchecked")
    public static <T extends Event> void post(T event) {
        List<Consumer<? extends Event>> listeners = LISTENER_MAP.get(event.getClass());
        if (listeners != null) {
            listeners.forEach(listener ->
                    ((Consumer<T>) listener).accept(event)
            );
        }
    }
}
