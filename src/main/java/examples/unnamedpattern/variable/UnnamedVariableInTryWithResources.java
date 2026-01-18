package examples.unnamedpattern.variable;

@SuppressWarnings({"java:S106", "java:S1118"})
public class UnnamedVariableInTryWithResources {
    static void main() {
        try (var _ = new SomethingClosable()) {
            System.out.println("The value will be autoclosed");
        }
    }

    record SomethingClosable() implements AutoCloseable {
        @Override
        public void close() {
            System.out.println("I was closed !!!");
        }
    }
}
