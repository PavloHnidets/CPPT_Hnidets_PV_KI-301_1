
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