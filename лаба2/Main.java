package лаба2;

public class Main {
    public static void main(String[] args) {
        Box[] boxes = new Box[3];

        // Используем конструктор с параметрами для 1-го и 2-го
        boxes[0] = new Box(2, 3, 5);
        boxes[1] = new Box(6, 7, 2);

        // Используем конструктор без параметров + сеттеры для 3-го
        boxes[2] = new Box();
        boxes[2].setHeight(3);
        boxes[2].setWidth(5);
        boxes[2].setLength(4);

        System.out.println("=== Boxes data ===");
        for (int i = 0; i < boxes.length; i++) {
            System.out.print("Box #" + (i + 1) + " -> ");
            boxes[i].show();
        }

        //  используем геттеры (чтобы не было "never used")
        System.out.println("\nUsing getters for box #1:");
        System.out.printf("h=%.2f, w=%.2f, l=%.2f%n",
                boxes[0].getHeight(), boxes[0].getWidth(), boxes[0].getLength());

        float totalVolume = 0;
        for (Box b : boxes) {
            totalVolume += b.Volume();
        }
        System.out.printf("%nTotal volume of all boxes: %.2f%n", totalVolume);
    }
}