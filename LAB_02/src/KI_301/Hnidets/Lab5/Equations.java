package KI_301.Hnidets.Lab5;

/**
 * Клас для обчислення виразу y = 2x / sin(x).
 * Перенесено до пакету Lab5.
 */
public class Equations {

    /**
     * Обчислює вираз y = 2x / sin(x).
     * @param x Кут у градусах (double).
     * @return Результат обчислення (double).
     * @throws CalcException Якщо sin(x) дорівнює нулю.
     */
    public double calculate(double x) throws CalcException {
        double rad = Math.toRadians(x);
        double sinX = Math.sin(rad);

        // Перевірка на ділення на нуль
        if (Math.abs(sinX) < 1e-9) { 
            throw new CalcException("При x = " + x + " sin(x) дорівнює 0. Ділення на нуль неможливе!");
        }
        
        if (Double.isInfinite(x) || Double.isNaN(x)) {
            throw new CalcException("Введено недійсне значення x: " + x);
        }
        
        double y = (2 * x) / sinX;
        return y;
    }
}