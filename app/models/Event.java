package src.app.models;

/**
 * Represents an event that holds data of a generic type.
 *
 * This class encapsulates an event and its associated data, allowing observers
 * to react to changes or updates. The data is of a generic type, allowing the
 * event to be flexible and handle any type of object, from simple values like
 * integers or strings to more complex objects.
 *
 * <p>Example usage:</p>
 * <pre>
 *     Event<String> stringEvent = new Event<>("Event data as a String");
 *     Event<Integer> intEvent = new Event<>(123);
 * </pre>
 *
 * @param <T> The type of the data associated with this event.
 *             This can be any class or primitive type, making the event
 *             class highly flexible and reusable.
 */
public class Event<T> {
    private T data;

    public Event(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
