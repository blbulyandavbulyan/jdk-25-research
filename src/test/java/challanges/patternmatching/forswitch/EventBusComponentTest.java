package challanges.patternmatching.forswitch;

import challanges.patternmatching.forswitch.entity.Skeleton;
import challanges.patternmatching.forswitch.entity.Zombie;
import challanges.patternmatching.forswitch.entity.equipment.equipment.Boots;
import challanges.patternmatching.forswitch.entity.equipment.equipment.Chestplate;
import challanges.patternmatching.forswitch.entity.equipment.equipment.Helmet;
import challanges.patternmatching.forswitch.event.DemensionChangedEvent;
import challanges.patternmatching.forswitch.event.EntitySpawnEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNoException;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class EventBusComponentTest {
    private EventBus eventBus;

    @BeforeEach
    void setUp() {
        eventBus = new EventBusImpl();
        eventBus.subscribe(new EntitySpawnEventConsumer());
    }

    @Test
    @Order(1)
    void zoombiesShouldHaveOnlyChestplate() {
        var zombie = new Zombie();
        eventBus.publish(new EntitySpawnEvent(zombie));
        assertThat(zombie.getArmorList())
                .isNotNull()
                .hasSize(1)
                .allMatch(Chestplate.class::isInstance);
    }

    @Test
    @Order(2)
    void skeletonsShouldHaveOnlyHelmetAndBoots() {
        var skeleton = new Skeleton();
        eventBus.publish(new EntitySpawnEvent(skeleton));
        assertThat(skeleton.getArmorList()).isNotNull()
                .hasSize(2)
                .anyMatch(Helmet.class::isInstance)
                .anyMatch(Boots.class::isInstance);
    }

    @Test
    @Order(3)
    void notEntitySpawnEventShouldNotBeProcessed() {
        assertThatNoException().isThrownBy(() -> eventBus.publish(new DemensionChangedEvent()));
    }
}
