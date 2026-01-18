package examples.unnamedpattern.variable;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings({"java:S106", "java:S1118"})
public class UnnamedVariableInCode {
    static void main() {
        //as usual variable in the code
        ArrayList<Object> objects = new ArrayList<>();
        objects.add(1);
        var _ = objects.removeFirst();
        System.out.println(objects);

        //as variable in the for loop
        var count = 0L;
        for (var _ : objects) {
            count++;
        }
        System.out.printf("Count of objects: %d%n", count);

        //as variable in the lambda
        List<String> names = List.of("John", "Bob", "Dave");
        List<String> obfuscatedNames = names.stream().map(_ -> "Obfuscated").toList();
        System.out.println(obfuscatedNames);
    }
}
