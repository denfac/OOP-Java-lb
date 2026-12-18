package Лаба3;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Product[] products = {
                new Electronics(1, "Ноутбук", 80000, 5, "Lenovo"),
                new Clothing(2, "Куртка", 5000, 10, "L"),
                new FoodProduct(3, "Молоко", 120, 20, LocalDate.now().plusDays(2)),
                new FoodProduct(4, "Хлеб", 60, 30, LocalDate.now().plusDays(10))
        };

        for (Product p : products) {
            p.printInfo();   // полиморфизм: вызывается переопределённый метод
            System.out.println();
        }
    }
}