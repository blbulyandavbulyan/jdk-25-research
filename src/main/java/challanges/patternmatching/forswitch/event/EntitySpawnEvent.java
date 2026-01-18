package challanges.patternmatching.forswitch.event;

import challanges.patternmatching.forswitch.entity.Entity;

public record EntitySpawnEvent(Entity entity) implements Event {
}
