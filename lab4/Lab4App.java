package KI_301.Hnidets.Lab4;

import java.io.*;
import java.util.Scanner;

/**
 * Програма-драйвер {@code Lab4App} для тестування класу Equations.
 * Обробляє винятки {@link CalcException} (арифметичні помилки) та
 * {@code InputMismatchException} (помилки введення).
 */
public class Lab4App {
    public static void main(String[] args) {
        
        // Використовуємо try-with-resources для автоматичного закриття потоків
        try (Scanner in = new Scanner(System.in);
             PrintWriter fout = new PrintWriter(new File("Lab4_Result_Hnidets.txt"))) {

            try {
                System.out.print("Введіть кут x (у градусах, можна з дробовою частиною): ");
                double x = in.nextDouble(); // Читаємо double

                // Створюємо об'єкт і рахуємо
                Equations eq = new Equations();
                double result = eq.calculate(x);

                // Вивід на екран
                System.out.println("Результат: y = (2 * " + x + ") / sin(" + x + ") = " + result);

                // Запис у файл
                fout.println("x = " + x);
                fout.println("y = " + result);
                System.out.println("Результат успішно записано у файл 'Lab4_Result_Hnidets.txt'");

            } catch (CalcException ex) {
                // Ловимо нашу математичну помилку (ділення на 0, тощо)
                System.err.println("Арифметична помилка: " + ex.getMessage());
                fout.println("Error: " + ex.getMessage());
                
            } catch (java.util.InputMismatchException ex) {
                // Ловимо, якщо ввели літери замість цифр
                System.err.println("Помилка: Введено недійсний формат числа.");
            }

        } catch (FileNotFoundException ex) {
            // Ловимо, якщо не вдалося створити файл
            System.err.println("Помилка роботи з файлом: " + ex.getMessage());
        }
    }
}