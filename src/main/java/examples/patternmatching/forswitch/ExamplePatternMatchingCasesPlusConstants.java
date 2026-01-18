package examples.patternmatching.forswitch;

import java.util.Random;

@SuppressWarnings({"java:S106", "java:S1118"})
public class ExamplePatternMatchingCasesPlusConstants {
    private static final Random RANDOM = new Random();

    static void main() {
        Object obj = getObject();

        switch (obj) {
            case Integer i when i == 123 -> System.out.println("Looks like 123");
            case String s when s.equals("lamp") -> System.out.println("That was lamp");
            case Integer i -> System.out.println("That was some other integer, " + i);
            case String s -> System.out.println("That was some other string: " + s);
            case Object o -> System.out.println("Some kind of other object: " + o);
        }
    }

    private static Object getObject() {
        int i = RANDOM.nextInt(4);
        return switch (i) {
            case 0 -> 123;
            case 1 -> 666;
            case 2 -> "lamp";
            case 3 -> "door";
            default -> "Not possible";
        };
    }
}
