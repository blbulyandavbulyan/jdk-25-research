package challanges.patternmatching.forswitch.entity;

/**
 * The Turtle class, unlike other entites it doesn't support equipming armor.
 */
public class Turtle extends Entity {
    @Override
    public EntityType getType() {
        return EntityType.TURTLE;
    }
}
