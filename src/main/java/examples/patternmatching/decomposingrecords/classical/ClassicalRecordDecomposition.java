package examples.patternmatching.decomposingrecords.classical;

@SuppressWarnings("java:S106")
public class ClassicalRecordDecomposition {
    static void main() {
        Point p = new Point(1, 3);
        if (p instanceof Point(var x, var y)) {
            System.out.printf("This is a point, here are the coordinates: [%d, %d]%n", x, y);
        }

    }

    record Point(int x, int y) {
    }
}
