package KI_301.Hnidets.Lab5;

import java.io.*;
import java.util.Scanner;

/**
 * Програма-драйвер {@code Lab5App} для тестування класу {@link CalcWFio},
 * який працює з результатами обчислення.
 * Модифіковано для інтерактивного введення користувачем.
 */
public class Lab5App {
    public static void main(String[] args) {
        
        final String TXT_FILE = "result.txt";
        final String BIN_FILE = "result.bin";

        Equations eq = new Equations();
        CalcWFio fio = new CalcWFio();
        
        double x_input = 0;

        // Сценарій 1: Інтерактивне введення та успішне обчислення
        try (Scanner consoleIn = new Scanner(System.in)) {
            
            System.out.print("Введіть кут x (у градусах) для тестування: ");
            if (consoleIn.hasNextDouble()) {
                x_input = consoleIn.nextDouble();
            } else {
                System.err.println("Помилка: Введено недійсний формат числа. Використовуємо x = 45.0.");
                x_input = 45.0;
            }

            try {
                double result = eq.calculate(x_input);
                System.out.println("Обчислення (x=" + x_input + "°): y = " + result);

                // Запис та читання тексту
                fio.writeResTxt(TXT_FILE, result);
                double readTxt = fio.readResTxt(TXT_FILE);
                System.out.println("ЧИТАННЯ TXT: " + readTxt);

                // Запис та читання двійкового формату
                fio.writeResBin(BIN_FILE, result);
                double readBin = fio.readResBin(BIN_FILE);
                System.out.println("ЧИТАННЯ BIN: " + readBin);

                if (Math.abs(result - readTxt) < 1e-9 && Math.abs(result - readBin) < 1e-9) {
                    System.out.println("ТЕСТ 1 УСПІШНИЙ: Значення у файлах збігаються.");
                }
                
            } catch (CalcException e) {
                System.err.println("Помилка обчислення: " + e.getMessage());
            } catch (IOException e) {
                System.err.println("Помилка файлового вводу/виводу: " + e.getMessage());
            }

        } catch (Exception e) {
            System.err.println("Помилка при читанні з консолі: " + e.getMessage());
        }
        
        
        System.out.println("\n-------------------------------------------");

        // Сценарій 2: Автоматична перевірка обробки помилок (x = 180°)
        double x2 = 180.0;
        System.out.println("Автоматичний тест 2: Перевірка ділення на нуль.");

        try {
            eq.calculate(x2); 
        } catch (CalcException e) {
            String errorMessage = e.getMessage();
            System.out.println("Обчислення (x=" + x2 + "°): " + errorMessage);

            // Запис помилки у текстовий файл
            try {
                fio.writeErrorTxt(TXT_FILE, errorMessage);
                System.out.println("Повідомлення про помилку записано в " + TXT_FILE);
            } catch (IOException ioException) {
                System.err.println("Помилка запису помилки: " + ioException.getMessage());
            }

            // Спроба читання з TXT-файлу (повинна викликати IOException)
            try {
                double result = fio.readResTxt(TXT_FILE);
                System.out.println("Прочитано: " + result);
            } catch (IOException ioException) {
                System.err.println("ОБРОБКА ПОМИЛКИ ЧИТАННЯ: " + ioException.getMessage());
            }
        }
    }
}