/**
 * This is a game inspired task to demonstrate the power of pattern matching.
 * The idea is that {@link challanges.patternmatching.forswitch.entity.Entity} has {@link challanges.patternmatching.forswitch.entity.EntityType},
 * because there is some place in the code which loops through all entities and does something with them.
 * So the developers added an enum, since it is easier to track how many cases was covered in switch by enum
 * (imagine that this example was written prior java 21, before there were exhoustive checks on enums only)
 */
package challanges.patternmatching.forswitch;