package questions;


@SuppressWarnings({"java:S1118", "java:S106"})
public class QuestionOne {
    static class Base {
        public Base() {someMethod();}
        public void someMethod() {System.out.println("I'm a based method");}
    }

    static class Child extends Base {
        private final String name;

        public Child(String name) {this.name = name;}

        @Override
        public void someMethod() {System.out.printf("I'm a child method, my name is: %s%n", name);}
    }

    public static void main() {
        new Child("John");
    }
}
