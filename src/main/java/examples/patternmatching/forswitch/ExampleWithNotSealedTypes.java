package examples.patternmatching.forswitch;

import java.util.Random;

@SuppressWarnings({"java:S106", "java:S1118"})
public class ExampleWithNotSealedTypes {
    private static final Random RANDOM = new Random();

    static void main() {
        final Object a = getObject();
        switch (a) {
            case String s -> System.out.println("This is a string: " + s);
            case Integer i -> System.out.println("This is an integer: " + i);
            case Boolean b -> System.out.println("This is a boolean: " + b);
            case null -> System.out.println("Looks like a null");
            default -> System.out.println("We've got something else");
        }

        switch (a) {
            case String s -> System.out.println("A string: " + s);
            case null, default -> System.out.println("Null or something else");
        }

    }

    /**
     * Don't look at this method, it is just here to get the random object
     * @return random object of random type
     */
    private static Object getObject() {
        int randomInt = RANDOM.nextInt(10);
        return switch (randomInt) {
            case 0 -> 123;
            case 1 -> "some string";
            case 2 -> false;
            case 3 -> new Object();
            case 4 -> 2334L;
            case 5 -> '2';
            case 6 -> 2.5;
            case 7 -> 3.0f;
            case 8 -> (short) 2;
            case 9 -> null;
            default -> "default value";
        };
    }
}
