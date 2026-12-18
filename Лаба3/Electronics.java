package Лаба3;

public class Electronics extends Product {
    private String brand;

    public Electronics(int id, String name, double price, int quantity, String brand) {
        super(id, name, price, quantity);
        this.brand = brand;
    }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.10; // скидка 10%
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Бренд: " + brand
                + ", Скидка (10%): " + calculateDiscount()
                + ", Цена со скидкой: " + (getPrice() - calculateDiscount()));
    }
}
