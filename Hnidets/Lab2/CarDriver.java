package KI_301.Hnidets.Lab2;

import KI_301.Hnidets.Lab2.enums.DriveMode; 
import KI_301.Hnidets.Lab2.enums.Gear;

import java.io.IOException;

public class CarDriver {


    public static void main(String[] args) {
        System.out.println("Запуск демонстрації роботи автомобіля...");

        try (Car myCar = new Car("car_log.txt")) { 

            myCar.displayStatus();

            System.out.println("\n[ДІЯ] Запускаємо двигун і готуємося до поїздки...");
            myCar.startEngine();
            myCar.setClimateTemperature(22); // Комфортна температура
            myCar.setDriveMode(DriveMode.SPORT); // Режим 'Спорт'
            myCar.shiftGear(Gear.DRIVE); // Переключаємо на 'Драйв'

            System.out.println("\n[ДІЯ] Автомобіль готовий до руху в SPORT режимі.");
            myCar.displayStatus();

            System.out.println("\n[ДІЯ] Переключаємо на ECO режим для економії.");
            myCar.setDriveMode(DriveMode.ECO);
            myCar.setClimateTemperature(24);

            myCar.displayStatus();

            System.out.println("\n[ДІЯ] Перевіряємо рівень оливи: " + myCar.checkOilLevel());

            System.out.println("\n[ДІЯ] Зупиняємося і паркуємося.");
            myCar.shiftGear(Gear.REVERSE);
            myCar.activateParkingAssist();
            myCar.shiftGear(Gear.PARK);
            myCar.stopEngine();

            System.out.println("\n[ДІЯ] Автомобіль вимкнено.");
            myCar.displayStatus();

        } catch (IOException e) {
            System.err.println("Помилка роботи з файлом логів: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Виникла непередбачена помилка: " + e.getMessage());
        }

        System.out.println("\nДемонстрацію завершено. Перевірте файл 'car_log.txt'.");
    }
}