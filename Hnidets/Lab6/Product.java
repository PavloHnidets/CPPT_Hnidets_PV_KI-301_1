package KI_301.Hnidets.Lab6;

/**
 * Клас {@code Product} представляє товар, порівнюється за ціною.
 */
public class Product implements Comparable<Product> {
    private final String name;
    private final double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public int compareTo(Product other) {
        // Порівнюємо за ціною (для пошуку максимального елементу)
        return Double.compare(this.price, other.price);
    }

    @Override
    public String toString() {
        return name + " ($" + price + ")";
    }
}