package challanges.patternmatching.forswitch;

import java.util.function.Consumer;

import challanges.patternmatching.forswitch.entity.Entity;
import challanges.patternmatching.forswitch.entity.Skeleton;
import challanges.patternmatching.forswitch.entity.Zombie;
import challanges.patternmatching.forswitch.event.EntitySpawnEvent;
import challanges.patternmatching.forswitch.event.Event;

public class EntitySpawnEventConsumer implements Consumer<Event> {
    @Override
    public void accept(Event event) {
        //You should implement this method using pattern matching for switch,
        // Zombies should have only Chestplate,
        // Skeletons should have only Boots and Helmet
        // keep in mind that some refactoring might be necessary, consider getting rid of EntityType enum
        // you may even make Entity class - sealed (but that is discussable if it is the right arhitecture decision, but anyway)

        if (event instanceof EntitySpawnEvent) {// can be enhanced even further by the way, you can look at IDEA suggestion
            EntitySpawnEvent entitySpawnEvent = (EntitySpawnEvent) event;

            Entity entity = entitySpawnEvent.entity();
            switch (entity.getType()) {
                case ZOMBIE -> {
                    Zombie zombie = (Zombie) entity;

                }
                case SKELETON -> {
                    Skeleton skeleton = (Skeleton) entity;

                }
            }
        }
    }
}
