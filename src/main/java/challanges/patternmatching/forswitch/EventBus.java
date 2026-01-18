package challanges.patternmatching.forswitch;

import java.util.function.Consumer;

import challanges.patternmatching.forswitch.event.Event;

public interface EventBus {
    void subscribe(Consumer<Event> event);

    void publish(Event event);
}
