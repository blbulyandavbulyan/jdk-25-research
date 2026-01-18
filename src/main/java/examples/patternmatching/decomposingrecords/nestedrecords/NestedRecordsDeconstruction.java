package examples.patternmatching.decomposingrecords.nestedrecords;

@SuppressWarnings("java:S106")
public class NestedRecordsDeconstruction {
    static void main() {
        Object object = new Rectangle(new Point(0, 0), new Point(5, 5), 0xFFFFF);

        if (object instanceof Rectangle(Point(var x1, var y1), Point(var x2, var y2), var color)) {
            System.out.printf("The points: %d, %d, %d, %d%n", x1, x2, y1, y2);
            System.out.println("It's color is: " + color);
        }

    }

    record Point(int x, int y) {
    }

    record Rectangle(Point a, Point b, int color) {

    }
}
