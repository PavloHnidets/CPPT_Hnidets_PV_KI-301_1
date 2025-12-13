package KI_301.Hnidets.Lab5;

/**
 * Клас власного виключення {@code CalcException} для арифметичних помилок.
 * Перенесено до пакету Lab5.
 */
public class CalcException extends ArithmeticException {
    public CalcException() {
        super();
    }

    public CalcException(String cause) {
        super(cause);
    }
}