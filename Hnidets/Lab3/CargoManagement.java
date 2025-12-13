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