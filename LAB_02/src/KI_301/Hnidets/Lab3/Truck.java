package KI_301.Hnidets.Lab3;

import java.io.IOException;

/**
 * Клас {@code Truck} представляє вантажну машину.
 * Успадковує функціональність від абстрактного {@link Car} та реалізує інтерфейс {@link CargoManagement}.
 */
public class Truck extends Car implements CargoManagement {

    private double currentCargoWeight;
    private final double maxCargoWeight;

    /**
     * Конструктор для вантажної машини.
     * @param maxWeight Максимальна вантажопідйомність у тоннах.
     * @param logFilePath Шлях до лог-файлу.
     * @throws IOException Якщо виникає помилка при роботі з файлом.
     */
    public Truck(double maxWeight, String logFilePath) throws IOException {
        super(logFilePath);
        this.maxCargoWeight = maxWeight;
        this.currentCargoWeight = 0.0;
        logActivity("Об'єкт Truck створено. Max вага: " + maxWeight + "т.");
    }

    /**
     * Реалізація абстрактного методу: перевірка системи керування вантажем.
     * @return Стан вантажного відсіку.
     */
    @Override
    public String checkSpecialSystemStatus() {
        logActivity("Перевірено стан вантажу.");
        return String.format("Вантаж: %.2f т. Макс: %.2f т.", currentCargoWeight, maxCargoWeight);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean loadCargo(double weight) {
        if (currentCargoWeight + weight <= maxCargoWeight) {
            currentCargoWeight += weight;
            logActivity("Завантажено " + weight + "т. Поточна вага: " + currentCargoWeight + "т.");
            System.out.println("-> Вантаж успішно завантажено.");
            return true;
        } else {
            logActivity("ПОМИЛКА: Перевищено максимальну вагу (" + maxCargoWeight + "т).");
            System.out.println("-> ПОМИЛКА: Вантаж занадто важкий. Доступно: " + (maxCargoWeight - currentCargoWeight) + "т.");
            return false;
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void unloadCargo(double weight) {
        if (currentCargoWeight - weight >= 0) {
            currentCargoWeight -= weight;
            logActivity("Розвантажено " + weight + "т. Поточна вага: " + currentCargoWeight + "т.");
            System.out.println("-> Вантаж успішно розвантажено.");
        } else {
            logActivity("ПОМИЛКА: Спроба розвантажити більше, ніж є.");
            System.out.println("-> ПОМИЛКА: Вантаж відсутній.");
        }
    }
    
    /**
     * Перевизначає метод батьківського класу для відображення додаткового статусу вантажівки.
     */
    @Override
    public void displayStatus() {
        super.displayStatus(); 
        System.out.println("Спеціалізована Система (Вантаж): " + checkSpecialSystemStatus());
        System.out.println("----------------------");
    }
}