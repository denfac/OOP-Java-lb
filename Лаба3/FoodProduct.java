package Лаба3;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FoodProduct extends Product {
    private LocalDate expirationDate;

    public FoodProduct(int id, String name, double price, int quantity, LocalDate expirationDate) {
        super(id, name, price, quantity);
        this.expirationDate = expirationDate;
    }

    public LocalDate getExpirationDate() { return expirationDate; }
    public void setExpirationDate(LocalDate expirationDate) { this.expirationDate = expirationDate; }

    @Override
    public double calculateDiscount() {
        long daysLeft = ChronoUnit.DAYS.between(LocalDate.now(), expirationDate);
        if (daysLeft < 0) {
            return getPrice();          // просрочен — 100%
        } else if (daysLeft <= 3) {
            return getPrice() * 0.50;   // ≤3 дней — 50%
        } else if (daysLeft <= 7) {
            return getPrice() * 0.30;   // ≤7 дней — 30%
        } else if (daysLeft <= 14) {
            return getPrice() * 0.15;   // ≤14 дней — 15%
        }
        return 0;                       // свежий — без скидки
    }

    @Override
    public void printInfo() {
        super.printInfo();
        long daysLeft = ChronoUnit.DAYS.between(LocalDate.now(), expirationDate);
        System.out.println("Годен до: " + expirationDate + " (осталось дней: " + daysLeft + ")"
                + ", Скидка: " + calculateDiscount()
                + ", Цена со скидкой: " + (getPrice() - calculateDiscount()));
    }
}