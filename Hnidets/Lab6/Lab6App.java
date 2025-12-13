package KI_301.Hnidets.Lab6;

import java.util.NoSuchElementException;

/**
 * Програма-драйвер {@code Lab6App} для тестування узагальненого класу {@link DoublyLinkedList}.
 * Тестує роботу зі своїми та сторонніми об'єктами.
 */
public class Lab6App {

    public static void main(String[] args) {
        
        System.out.println("--- 1. Тестування зі сторонніми об'єктами (IntegerWrapper) ---");
        testIntegers();
        
        System.out.println("\n--- 2. Тестування з власними об'єктами (Product) ---");
        testProducts();
    }
    
    /**
     * Тестує список із класом {@link IntegerWrapper}.
     */
    private static void testIntegers() {
        // Параметризуємо список IntegerWrapper
        DoublyLinkedList<IntegerWrapper> intList = new DoublyLinkedList<>();
        
        intList.addFirst(new IntegerWrapper(10));
        intList.addLast(new IntegerWrapper(50));
        intList.addFirst(new IntegerWrapper(5));
        intList.addLast(new IntegerWrapper(25));
        
        intList.display(); // Очікуваний порядок: [I(5), I(10), I(50), I(25)]

        try {
            // Тестування пошуку максимального елементу
            IntegerWrapper maxInt = intList.findMax();
            System.out.println("-> Максимальний елемент: " + maxInt); // Очікується I(50)
            
            // Тестування виймання елементів
            intList.removeFirst(); // Вийняти 5
            intList.removeLast();  // Вийняти 25
            
            intList.display(); // Очікуваний порядок: [I(10), I(50)]
            
        } catch (NoSuchElementException e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Тестує список із класом {@link Product}.
     */
    private static void testProducts() {
        // Параметризуємо список Product
        DoublyLinkedList<Product> productList = new DoublyLinkedList<>();
        
        productList.addLast(new Product("Монітор", 250.0));
        productList.addLast(new Product("Клавіатура", 50.0));
        productList.addFirst(new Product("Відеокарта", 700.0));
        productList.addFirst(new Product("Мишка", 30.0));
        
        productList.display(); // Очікується: [Мишка ($30.0), Відеокарта ($700.0), Монітор ($250.0), Клавіатура ($50.0)]

        try {
            // Тестування пошуку максимального елементу (за ціною)
            Product maxProduct = productList.findMax();
            System.out.println("-> Найдорожчий товар: " + maxProduct); // Очікується Відеокарта ($700.0)
            
            // Тестування виймання
            productList.removeFirst();
            
            productList.display();
            
        } catch (NoSuchElementException e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}