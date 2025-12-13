package KI_301.Hnidets.Lab2;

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


public class Car implements AutoCloseable {

    private final Engine engine;
    private final Transmission transmission;
    private final ClimateControl climateControl;
    private boolean isRunning;
    private DriveMode currentMode;
    private final PrintWriter logger;

    /**
     * @param logFilePath Шлях до лог-файлу
     * @throws IOException 
     */
    public Car(String logFilePath) throws IOException {
        this.engine = new Engine();
        this.transmission = new Transmission(Gear.PARK);
        this.climateControl = new ClimateControl(20);
        this.currentMode = DriveMode.COMFORT;
        this.isRunning = false;
        this.logger = new PrintWriter(new FileWriter(logFilePath, true),true);
        logActivity("Об'єкт Car створено з налаштуваннями за замовчуванням.");
    }


    /**
     * @param initialTemp Початкова температура клімату
     * @param initialGear Початкова передача
     * @param initialMode Початковий режим водіння
     * @param logFilePath Шлях до лог-файлу
     * @throws IOException 
     */
    public Car(int initialTemp, Gear initialGear, DriveMode initialMode, String logFilePath) throws IOException {
        this.engine = new Engine();
        this.transmission = new Transmission(initialGear);
        this.climateControl = new ClimateControl(initialTemp);
        this.currentMode = initialMode;
        this.isRunning = false;
        this.logger = new PrintWriter(new FileWriter(logFilePath, true), true);
        logActivity("Об'єкт Car створено з параметрами: Temp=" + initialTemp + ", Gear=" + initialGear + ", Mode=" + initialMode);
    }

    public void startEngine() {
        if (!isRunning) {
            this.isRunning = true;
            engine.start();
            logActivity("Двигун запущено.");
        }
    }

    public void stopEngine() {
        if (isRunning) {
            this.isRunning = false;
            engine.stop();
            // Встановлюємо на Паркінг для безпеки
            transmission.setGear(Gear.PARK); 
            logActivity("Двигун зупинено.");
        }
    }

    /**
     * @param temperature Нова температура в градусах 
     */
    public void setClimateTemperature(int temperature) {
        climateControl.setTargetTemperature(temperature);
        logActivity("Встановлено нову температуру клімат-контролю: " + temperature + "°C.");
    }

    /** * @param newMode Новий режим водіння.
     */
    public void setDriveMode(DriveMode newMode) {
        this.currentMode = newMode;
        logActivity("Змінено режим водіння на: " + newMode);
    }

    /** * @param newGear Нова передача.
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

    public boolean isRunning() { return this.isRunning; }

    public int getClimateTemperature() { return climateControl.getTargetTemperature(); }

    public void displayStatus() {
        String status = "--- СТАТУС МАШИНИ ---\n" + 
                        "Стан: " + (isRunning ? "Працює" : "Вимкнено") + "\n" + 
                        "Режим Водіння: " + currentMode + "\n" + 
                        "Температура Клімату: " + climateControl.getTargetTemperature() + "°C\n" + 
                        "Передача: " + transmission.getGear() + "\n" + 
                        "Двигун: " + (engine.isRunning() ? "Активний" : "Вимкнений") + "\n" + 
                        "----------------------";
        System.out.println(status);
        logActivity("Запит статусу машини.");
    }

    public void activateParkingAssist() {
        logActivity("Режим допомоги паркування активовано.");
        System.out.println("Система допомоги паркування активована.");
    }

    public String checkOilLevel() {
        logActivity("Виконано перевірку рівня оливи.");
        return "Рівень оливи в нормі.";
    }

    /** * @param message Повідомлення для запису.
     */
    private void logActivity(String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        logger.println("[" + timestamp + "] " + message);
    }

    // Метод закриття лог-файлу
    @Override
    public void close() {
        logActivity("Роботу завершено. Файл логів закрито.");
        logger.close();
    }
}