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