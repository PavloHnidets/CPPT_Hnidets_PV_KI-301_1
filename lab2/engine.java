package KI_301.Hnidets.Lab2.components;

// Клас, що імітує двигун
public class Engine {
    private boolean isRunning = false;

    public void start() {
        this.isRunning = true;
        System.out.println(" > [Engine] Запущено.");
    }

    public void stop() {
        this.isRunning = false;
        System.out.println(" > [Engine] Зупинено.");
    }

    public boolean isRunning() {
        return isRunning;
    }
}