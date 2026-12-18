package лаба2;
public class Box {
    private double height;
    private double width;
    private double length;

    // Конструктор без параметров — используется в main
    public Box() {
        this.height = 0;
        this.width = 0;
        this.length = 0;
    }

    // Конструктор с параметрами — используется в main
    public Box(double height, double width, double length) {
        setHeight(height);
        setWidth(width);
        setLength(length);
    }

    public double getHeight() { return height; }
    public double getWidth()  { return width; }
    public double getLength() { return length; }

    public void setHeight(double height) {
        this.height = (height < 0) ? 0 : height;
    }

    public void setWidth(double width) {
        this.width = (width < 0) ? 0 : width;
    }

    public void setLength(double length) {
        this.length = (length < 0) ? 0 : length;
    }

    public void show() {
        System.out.printf("Box: height = %.2f, width = %.2f, length = %.2f%n",
                height, width, length);
    }

    public float Volume() {
        return (float) (height * width * length);
    }
}