package Лаба3;

import java.time.LocalDate;

public abstract class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Геттеры и сеттеры (инкапсуляция)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    // Абстрактный метод — каждый наследник считает скидку по-своему
    public abstract double calculateDiscount();

    public void printInfo() {
        System.out.println("ID: " + id + ", Название: " + name
                + ", Цена: " + price + ", Количество: " + quantity);
    }
}