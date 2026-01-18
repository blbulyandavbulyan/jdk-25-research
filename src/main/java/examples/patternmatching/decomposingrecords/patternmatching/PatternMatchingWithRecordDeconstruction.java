package examples.patternmatching.decomposingrecords.patternmatching;

import java.util.List;

public class PatternMatchingWithRecordDeconstruction {
    record Tuple(Object o1, Object o2) {
    }

    static void main() {
        List<Tuple> tuples = List.of(new Tuple(1, "test"), new Tuple("string", 1), new Tuple("string", "string"), new Tuple(1, 122));

        for (int i = 0; i < tuples.size(); i++) {
            var tuple = tuples.get(i);
            System.out.println("Processing tuple under index " + i);
            switch (tuple) {
                case Tuple(String s1, String s2) ->
                        System.out.printf("This is a tuple of 2 strings%n s1: %s, s2: %s%n", s1, s2);
                case Tuple(Integer i1, Integer i2) ->
                        System.out.printf("This is a tuple of integers%n i1: %d, i2: %d%n", i1, i2);
                case Tuple(String s1, Integer i2) ->
                        System.out.printf("A tuple of string and integer%n s1: %s, i1: %d%n", s1, i2);
                case Tuple(Object o1, Object o2) ->
                        System.out.printf("I recieved tuple of some other objects: o1: %s, o2: %s%n", o1, o2);
            }
        }
    }
}
