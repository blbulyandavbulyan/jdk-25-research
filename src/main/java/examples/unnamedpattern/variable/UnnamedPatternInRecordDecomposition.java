package examples.unnamedpattern.variable;

@SuppressWarnings({"java:S106", "java:S1118", "ConstantValue"})
public class UnnamedPatternInRecordDecomposition {
    static void main() {
        record Point(int x, int y) {
        }

        Point p = new Point(1, 2);

        if (p instanceof Point(_, var y)) {
            System.out.println("Here is the y: " + y);
        }

        //var before _ is optional in this case
        if (p instanceof Point(var x, var _)) {
            System.out.println("Here is the x: " + x);
        }
    }
}
