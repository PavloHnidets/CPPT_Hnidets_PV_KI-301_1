package KI_301.Hnidets.Lab3;

// Імпорти з пакету Lab2
import KI_301.Hnidets.Lab2.enums.DriveMode;
import KI_301.Hnidets.Lab2.enums.Gear;

import java.io.IOException;

/**
 * Клас {@code TruckDriver} демонструє функціональність класу {@link Truck},
 * успадкованого від абстрактного {@link Car} та реалізує {@link CargoManagement}.
 */
public class TruckDriver {

    public static void main(String[] args) {
        System.out.println("--- Запуск демонстрації роботи Вантажної машини (Truck) ---");

        try (Truck myTruck = new Truck(20.0, "truck_log_lab3.txt")) { // Максимальна вага 20 тонн

            myTruck.displayStatus();
            
            System.out.println("\n[ДІЯ] 1. Запуск, підготовка до завантаження...");
            myTruck.startEngine();
            myTruck.setDriveMode(DriveMode.COMFORT);
            myTruck.setClimateTemperature(20);

            // 1. Тестування функціоналу інтерфейсу
            System.out.println("\n[ДІЯ] 2. Завантажуємо 15 тонн.");
            myTruck.loadCargo(15.0); 

            System.out.println("\n[ДІЯ] 3. Спроба перевантажити машину (додаємо 8 тонн).");
            myTruck.loadCargo(8.0); // Перевищення ліміту (15 + 8 > 20)

            System.out.println("\n[ДІЯ] 4. Початок руху в ECO режимі.");
            myTruck.setDriveMode(DriveMode.ECO);
            myTruck.shiftGear(Gear.DRIVE);
            myTruck.displayStatus();

            System.out.println("\n[ДІЯ] 5. Зупинка для розвантаження.");
            myTruck.shiftGear(Gear.PARK);
            myTruck.activateParkingAssist(); 

            System.out.println("\n[ДІЯ] 6. Розвантажуємо 10 тонн.");
            myTruck.unloadCargo(10.0);
            myTruck.displayStatus();

            System.out.println("\n[ДІЯ] 7. Вимикаємо двигун.");
            myTruck.stopEngine();

        } catch (IOException e) {
            System.err.println("Помилка роботи з файлом логів: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Виникла непередбачена помилка: " + e.getMessage());
        }

        System.out.println("\nДемонстрацію завершено. Перевірте файл 'truck_log_lab3.txt'.");
    }
}