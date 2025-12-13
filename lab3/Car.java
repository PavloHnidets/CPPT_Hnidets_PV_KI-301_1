package KI_301.Hnidets.Lab3;

// Імпорти з пакету Lab2
import KI_301.Hnidets.Lab2.components.ClimateControl;
import KI_301.Hnidets.Lab2.components.Engine;
import KI_301.Hnidets.Lab2.components.Transmission;
import KI_301.Hnidets.Lab2.enums.DriveMode;
import KI_301.Hnidets.Lab2.enums.Gear;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Абстрактний базовий клас {@code Car} для всіх транспортних засобів.
 * Використовує компоненти з пакету {@code KI_301.Hnidets.Lab2}.
 * Реалізує інтерфейс {@code AutoCloseable} для автоматичного закриття лог-файлу.
 */
public abstract class Car implements AutoCloseable {

    protected final Engine engine;
    protected final Transmission transmission;
    protected final ClimateControl climateControl;
    protected boolean isRunning;
    protected DriveMode currentMode;
    protected final PrintWriter logger;

    /**
     * Конструктор для створення об'єкта Car з налаштуваннями за замовчуванням.
     * @param logFilePath Шлях до лог-файлу.
     * @throws IOException Якщо виникає помилка при роботі з файлом.
     */
    public Car(String logFilePath) throws IOException {
        this.engine = new Engine();
        this.transmission = new Transmission(Gear.PARK);
        this.climateControl = new ClimateControl(20);
        this.currentMode = DriveMode.COMFORT;
        this.isRunning = false;
        this.logger = new PrintWriter(new FileWriter(logFilePath, true),true);
        logActivity("Об'єкт Car (абстрактний) створено.");
    }

    /**
     * Абстрактний метод для перевірки специфічних систем транспортного засобу.
     * Повинен бути реалізований у кожному конкретному підкласі (наприклад, Truck).
     * @return Рядок зі станом спеціалізованої системи.
     */
    public abstract String checkSpecialSystemStatus();

    /**
     * Запускає двигун.
     */
    public void startEngine() {
        if (!isRunning) {
            this.isRunning = true;
            engine.start();
            logActivity("Двигун запущено.");
        }
    }

    /**
     * Зупиняє двигун та встановлює передачу на паркінг.
     */
    public void stopEngine() {
        if (isRunning) {
            this.isRunning = false;
            engine.stop();
            transmission.setGear(Gear.PARK); 
            logActivity("Двигун зупинено.");
        }
    }

    /**
     * Встановлює нову температуру клімат-контролю.
     * @param temperature Нова температура в градусах Цельсія.
     */
    public void setClimateTemperature(int temperature) {
        climateControl.setTargetTemperature(temperature);
        logActivity("Встановлено нову температуру клімат-контролю: " + temperature + "°C.");
    }

    /**
     * Змінює режим водіння.
     * @param newMode Новий режим водіння (COMFORT, SPORT, ECO, SNOW).
     */
    public void setDriveMode(DriveMode newMode) {
        this.currentMode = newMode;
        logActivity("Змінено режим водіння на: " + newMode);
    }

    /**
     * Переключає передачу. Запобігає зміні передач, крім PARK, при вимкненому двигуні.
     * @param newGear Нова передача.
     */
    public void shiftGear(Gear newGear) {
        if (!isRunning && newGear != Gear.PARK) {
            logActivity("ПОМИЛКА: Не можна змінювати передачу на " + newGear + ", коли двигун вимкнений.");
            System.out.println("ПОМИЛКА: Спочатку запустіть двигун.");
            return;
        }
        transmission.setGear(newGear);
        logActivity("Переключено передачу на: " + newGear);
    }

    /**
     * Відображає поточний статус автомобіля (загальні параметри).
     */
    public void displayStatus() {
        String status = "--- СТАТУС ТРАНСПОРТНОГО ЗАСОБУ ---\n" + 
                        "Стан: " + (isRunning ? "Працює" : "Вимкнено") + "\n" + 
                        "Режим Водіння: " + currentMode + "\n" + 
                        "Температура Клімату: " + climateControl.getTargetTemperature() + "°C\n" + 
                        "Передача: " + transmission.getGear() + "\n" + 
                        "Двигун: " + (engine.isRunning() ? "Активний" : "Вимкнений") + "\n"; 
        System.out.println(status);
        logActivity("Запит статусу транспортного засобу.");
    }

    /**
     * Активує систему допомоги паркування.
     */
    public void activateParkingAssist() {
        logActivity("Режим допомоги паркування активовано.");
        System.out.println("Система допомоги паркування активована.");
    }

    /**
     * Перевіряє рівень оливи (імітація).
     * @return Рядок зі станом рівня оливи.
     */
    public String checkOilLevel() {
        logActivity("Виконано перевірку рівня оливи.");
        return "Рівень оливи в нормі.";
    }

    /**
     * Записує активність у лог-файл.
     * @param message Повідомлення для запису.
     */
    protected void logActivity(String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        logger.println("[" + timestamp + "] " + message);
    }

    /**
     * Закриває лог-файл при завершенні роботи об'єкта.
     */
    @Override
    public void close() {
        logActivity("Роботу завершено. Файл логів закрито.");
        logger.close();
    }
}

Код файлу CargoManagement.java:
package KI_301.Hnidets.Lab3;

/**
 * Інтерфейс {@code CargoManagement} визначає методи для взаємодії
 * з вантажним відсіком або причепом транспортного засобу.
 * <p>Використовується для класів, що мають справу з перевезенням вантажів,
 * наприклад, {@link Truck}.</p>
 */
public interface CargoManagement {
    /**
     * Завантажує вантаж на машину.
     * @param weight Вага вантажу, який завантажується (у тоннах).
     * @return {@code true}, якщо завантаження пройшло успішно (не перевищено максимальну вагу),
     * {@code false} інакше.
     */
    boolean loadCargo(double weight);

    /**
     * Розвантажує певний вантаж.
     * @param weight Вага вантажу, який розвантажується (у тоннах).
     */
    void unloadCargo(double weight);
}