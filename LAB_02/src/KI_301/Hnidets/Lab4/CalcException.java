package KI_301.Hnidets.Lab4;

/**
 * Клас власного виключення {@code CalcException} для арифметичних помилок,
 * що виникають при обчисленні математичних виразів.
 */
public class CalcException extends ArithmeticException {
    /**
     * Конструктор за замовчуванням.
     */
    public CalcException() {
        super();
    }

    /**
     * Конструктор, що приймає повідомлення про причину виключення.
     * @param cause Повідомлення про помилку.
     */
    public CalcException(String cause) {
        super(cause);
    }
}