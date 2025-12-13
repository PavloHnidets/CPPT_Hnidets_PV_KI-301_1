package KI_301.Hnidets.Lab6;

/**
 * Приватний внутрішній клас, що представляє вузол двозв'язного списку.
 * @param <T> Тип даних, що зберігаються у вузлі.
 */
class Node<T> {
    T data;
    Node<T> prev;
    Node<T> next;

    /**
     * Конструктор вузла.
     * @param data Дані для збереження.
     */
    public Node(T data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

Код файлу DoublyLinkedList.java:
package KI_301.Hnidets.Lab6;

import java.util.NoSuchElementException;

/**
 * Узагальнений клас {@code DoublyLinkedList} реалізує двозв'язний список.
 * Підтримує пошук максимального елемента.
 *
 * @param <T> Тип елементів у списку, який повинен бути порівнюваним (implements Comparable).
 */
public class DoublyLinkedList<T extends Comparable<T>> {

    private Node<T> head;
    private Node<T> tail;
    private int size;

    /**
     * Конструктор за замовчуванням.
     */
    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * 1. Метод опрацювання даних: Розміщення елемента на початку списку.
     * @param item Елемент для додавання.
     */
    public void addFirst(T item) {
        Node<T> newNode = new Node<>(item);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
        System.out.println("-> Додано на початок: " + item);
    }

    /**
     * 2. Метод опрацювання даних: Розміщення елемента в кінці списку.
     * @param item Елемент для додавання.
     */
    public void addLast(T item) {
        Node<T> newNode = new Node<>(item);
        if (tail == null) {
            head = tail = newNode;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
        size++;
        System.out.println("-> Додано в кінець: " + item);
    }

    /**
     * 3. Метод опрацювання даних: Виймання (видалення) елемента з початку списку.
     * @return Видалений елемент.
     * @throws NoSuchElementException Якщо список порожній.
     */
    public T removeFirst() throws NoSuchElementException {
        if (head == null) {
            throw new NoSuchElementException("Список порожній.");
        }
        T removedData = head.data;
        head = head.next;
        if (head != null) {
            head.prev = null;
        } else {
            tail = null; // Список став порожнім
        }
        size--;
        System.out.println("-> Вийнято з початку: " + removedData);
        return removedData;
    }

    /**
     * 4. Метод опрацювання даних: Виймання (видалення) елемента з кінця списку.
     * @return Видалений елемент.
     * @throws NoSuchElementException Якщо список порожній.
     */
    public T removeLast() throws NoSuchElementException {
        if (tail == null) {
            throw new NoSuchElementException("Список порожній.");
        }
        T removedData = tail.data;
        tail = tail.prev;
        if (tail != null) {
            tail.next = null;
        } else {
            head = null; // Список став порожнім
        }
        size--;
        System.out.println("-> Вийнято з кінця: " + removedData);
        return removedData;
    }
    
    /**
     * Метод пошуку: Знаходить максимальний елемент у списку (непарний варіант).
     * @return Максимальний елемент.
     * @throws NoSuchElementException Якщо список порожній.
     */
    public T findMax() throws NoSuchElementException {
        if (head == null) {
            throw new NoSuchElementException("Список порожній, неможливо знайти максимальний елемент.");
        }
        
        T max = head.data;
        Node<T> current = head.next;

        while (current != null) {
            // Використовуємо compareTo, оскільки T успадковує Comparable<T>
            if (current.data.compareTo(max) > 0) {
                max = current.data;
            }
            current = current.next;
        }
        return max;
    }

    /**
     * Повертає поточну кількість елементів у списку.
     * @return Розмір списку.
     */
    public int size() {
        return size;
    }
    
    /**
     * Відображає вміст списку.
     */
    public void display() {
        StringBuilder sb = new StringBuilder("Список [");
        Node<T> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("] (Розмір: ").append(size).append(")");
        System.out.println(sb.toString());
    }
}
Код файлу IntegerWrapper.java:
package KI_301.Hnidets.Lab6;

/**
 * Клас-обгортка для цілого числа, порівнюється за значенням.
 */
public class IntegerWrapper implements Comparable<IntegerWrapper> {
    private final int value;

    public IntegerWrapper(int value) {
        this.value = value;
    }

    @Override
    public int compareTo(IntegerWrapper other) {
        return Integer.compare(this.value, other.value);
    }

    @Override
    public String toString() {
        return "I(" + value + ")";
    }
}