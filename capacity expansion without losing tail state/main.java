import java.util.Arrays;

class Event {
    String name;

    Event(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}

public class QueueExpansion {

    static Event[] growQueue(
        Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException(
                "New capacity is too small");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] queue = {
            new Event("Event1"),
            new Event("Event2"),
            new Event("Event3")
        };

        Event[] newQueue = growQueue(queue, 6);

        System.out.println(Arrays.toString(newQueue));
    }
}