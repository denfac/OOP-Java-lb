package Лаба3;

public class Clothing extends Product {
    private String size;

    public Clothing(int id, String name, double price, int quantity, String size) {
        super(id, name, price, quantity);
        this.size = size;
    }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.15; // скидка 15%
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Размер: " + size
                + ", Скидка (15%): " + calculateDiscount()
                + ", Цена со скидкой: " + (getPrice() - calculateDiscount()));
    }
}