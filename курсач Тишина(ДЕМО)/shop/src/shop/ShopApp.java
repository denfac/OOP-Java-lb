package shop;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ShopApp extends JFrame {

    private List<Product> products = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField searchField;
    private JTextArea reportArea;

    public ShopApp() {
        setTitle("Виртуальный магазин — Лаба 4");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        initProducts();

        String[] columns = {"ID", "Название", "Цена", "Кол-во", "Тип", "Инфо"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        fillTable(products);

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.add(new JLabel("Поиск по названию:"), BorderLayout.WEST);
        searchField = new JTextField();
        topPanel.add(searchField, BorderLayout.CENTER);
        JButton searchBtn = new JButton("Найти");
        searchBtn.addActionListener(e -> searchProducts());
        topPanel.add(searchBtn, BorderLayout.EAST);

        JScrollPane scrollPane = new JScrollPane(table);

        reportArea = new JTextArea(8, 30);
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane reportScroll = new JScrollPane(reportArea);

        JPanel bottomButtons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton reportBtn = new JButton("Сформировать отчёт");
        reportBtn.addActionListener(e -> generateAllReports());
        JButton totalBtn = new JButton("Общая сумма со скидками");
        totalBtn.addActionListener(e -> showTotalWithDiscount());
        JButton resetBtn = new JButton("Сбросить фильтр");
        resetBtn.addActionListener(e -> {
            searchField.setText("");
            fillTable(products);
        });
        bottomButtons.add(reportBtn);
        bottomButtons.add(totalBtn);
        bottomButtons.add(resetBtn);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(bottomButtons, BorderLayout.NORTH);
        bottomPanel.add(reportScroll, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void initProducts() {
        products.add(new Electronics(1, "Ноутбук", 80000, 5, "Lenovo"));
        products.add(new Clothing(2, "Куртка", 5000, 10, "L"));
        products.add(new FoodProduct(3, "Молоко", 120, 20, LocalDate.now().plusDays(2)));
        products.add(new FoodProduct(4, "Хлеб", 60, 30, LocalDate.now().plusDays(10)));
    }

    private void fillTable(List<Product> list) {
        tableModel.setRowCount(0);
        for (Product p : list) {
            String type = p.getClass().getSimpleName();
            tableModel.addRow(new Object[]{
                    p.getId(), p.getName(), p.getPrice(), p.getQuantity(), type, p.toString()
            });
        }
    }

    private void searchProducts() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            fillTable(products);
            return;
        }
        List<Product> filtered = new ArrayList<>();
        for (Product p : products) {
            if (p.matches(keyword)) {
                filtered.add(p);
            }
        }
        fillTable(filtered);
        reportArea.setText("Найдено товаров: " + filtered.size());
    }

    private void generateAllReports() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ОТЧЁТ ПО ТОВАРАМ ===\n\n");
        for (Product p : products) {
            sb.append(p.generateReport()).append("\n\n");
        }
        reportArea.setText(sb.toString());
    }

    private void showTotalWithDiscount() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice() - p.calculateDiscount();
        }
        reportArea.setText(String.format("Общая сумма со скидками: %.2f руб.\n", total));
        reportArea.append("Демонстрация полиморфизма: метод calculateDiscount() вызван\n");
        reportArea.append("для каждого объекта через ссылку базового типа Product.\n");
    }

    public static void main(String[] args) {
        try {
            System.out.println("=== Демонстрация методов Object ===");
            Product p1 = new Electronics(1, "Телевизор", 30000, 3, "Samsung");
            Product p2 = new Electronics(1, "Телевизор", 30000, 3, "Samsung");
            Product p3 = new Clothing(2, "Джинсы", 4000, 5, "M");

            System.out.println("toString(): " + p1);
            System.out.println("equals(): " + p1.equals(p2) + " (ожидается true)");
            System.out.println("equals(): " + p1.equals(p3) + " (ожидается false)");
            System.out.println("hashCode() p1: " + p1.hashCode());
            System.out.println("hashCode() p2: " + p2.hashCode());
            Product p1Clone = (Product) p1.clone();
            System.out.println("clone(): " + p1Clone);
            System.out.println("p1.equals(p1Clone): " + p1.equals(p1Clone));
        } catch (CloneNotSupportedException ex) {
            ex.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> new ShopApp().setVisible(true));
    }
}