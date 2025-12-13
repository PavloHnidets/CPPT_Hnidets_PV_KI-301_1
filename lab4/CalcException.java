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

Код файлу Equations:
package KI_301.Hnidets.Lab4;

/**
 * Клас для обчислення виразу y = 2x / sin(x) (Варіант 5).
 */
public class Equations {

    /**
     * Обчислює вираз y = 2x / sin(x).
     * @param x Кут у градусах (double).
     * @return Результат обчислення (double).
     * @throws CalcException Якщо sin(x) дорівнює нулю (ділення на нуль) або 
     * якщо x є нескінченним або NaN (не підтримується).
     */
    public double calculate(double x) throws CalcException {
        // Переводимо градуси в радіани, бо Math.sin приймає радіани
        double rad = Math.toRadians(x);
        
        // Значення sin(x) для перевірки
        double sinX = Math.sin(rad);

        // Перевірка на ділення на нуль: sin(x) = 0 при x = 0°, 180°, 360°, ...
        // Використовуємо малу похибку (epsilon) для порівняння з нулем, 
        // або просту перевірку на кратність 180.
        // Оскільки вхідні дані є double, використовуємо похибку.
        if (Math.abs(sinX) < 1e-9) { 
            throw new CalcException("При x = " + x + " sin(x) дорівнює 0 (±" + sinX + "). Ділення на нуль неможливе!");
        }
        
        // Перевірка на неможливі значення x
        if (Double.isInfinite(x) || Double.isNaN(x)) {
            throw new CalcException("Введено недійсне значення x: " + x);
        }
        
        // Власне формула
        double y = (2 * x) / sinX;
        return y;
    }
}