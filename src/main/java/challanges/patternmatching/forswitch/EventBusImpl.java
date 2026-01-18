package challanges.patternmatching.forswitch;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import challanges.patternmatching.forswitch.event.Event;

public class EventBusImpl implements EventBus {
    private final List<Consumer<Event>> consumersList = new ArrayList<>();

    @Override
    public void subscribe(Consumer<Event> event) {
        consumersList.add(event);
    }

    @Override
    public void publish(Event event) {
        consumersList.forEach(consumer -> consumer.accept(event));
    }
}
