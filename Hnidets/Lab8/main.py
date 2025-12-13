import sys
import math
import struct # Модуль для роботи з двійковими даними (числами)

# --- Налаштування файлів ---
FNAME_TXT = 'result_hnidets.txt'
FNAME_BIN = 'result_hnidets.bin'

# --- 1. Функція обчислення ---

def calc(x: float) -> float:
    """
    Обчислює вираз y = 2x / sin(x).
    
    :param x: Кут у градусах (float).
    :return: Результат обчислення.
    :raises ZeroDivisionError: Якщо sin(x) дорівнює нулю.
    """
    if x is None:
        raise ValueError("Вхідний кут x не може бути None.")

    radians = math.radians(x)
    sin_x = math.sin(radians)

    # Перевірка на ділення на нуль: sin(x) = 0 при x = 0, 180, 360...
    # Використовуємо малу похибку (epsilon) для порівняння з нулем.
    if abs(sin_x) < 1e-9:
        raise ZeroDivisionError(f"При x = {x} sin(x) = 0. Ділення на нуль неможливе.")
    
    # Формула Варіанта 5
    result = (2 * x) / sin_x
    return result

# --- 2. Функції запису результатів ---

def write_txt(result: float):
    """
    Записує числове значення результату в текстовий файл.
    :param result: Результат обчислення.
    """
    try:
        # Використовуємо 'w' (write) для перезапису
        with open(FNAME_TXT, 'w', encoding='utf-8') as f:
            f.write(str(result))
    except Exception as e:
        print(f"Помилка запису в текстовий файл: {e}", file=sys.stderr)

def write_bin(result: float):
    """
    Записує результат обчислення (double) у двійковий файл.
    Використовує модуль struct для пакування числа у формат 'd' (double).
    :param result: Результат обчислення.
    """
    try:
        # 'wb' (write binary)
        # Пакуємо Python float у 8-байтний двійковий формат IEEE 754 (double)
        packed_data = struct.pack('d', result) 
        with open(FNAME_BIN, 'wb') as f:
            f.write(packed_data)
    except Exception as e:
        print(f"Помилка запису в двійковий файл: {e}", file=sys.stderr)


# --- 3. Функції читання результатів ---

def read_txt() -> str:
    """
    Зчитує дані з текстового файлу.
    :return: Зчитаний рядок або повідомлення про помилку.
    """
    try:
        # 'r' (read), явно вказуємо кодування
        with open(FNAME_TXT, 'r', encoding='utf-8') as f:
            data = f.read().strip()
    except FileNotFoundError:
        data = "Файл не знайдено."
    except Exception as e:
        data = f"Помилка читання текстового файлу: {e}"
    return data

def read_bin() -> float | str:
    """
    Зчитує двійкові дані з файлу та розпаковує їх у float.
    :return: Зчитане число (float) або повідомлення про помилку.
    """
    try:
        # 'rb' (read binary)
        with open(FNAME_BIN, 'rb') as f: 
            data_bytes = f.read()
            # Розпаковуємо 8 байт у формат 'd' (double)
            data_float = struct.unpack('d', data_bytes)[0]
    except FileNotFoundError:
        return "Файл не знайдено."
    except struct.error:
        return "Помилка розпакування двійкових даних."
    except Exception as e:
        return f"Помилка читання двійкового файлу: {e}"
    
    return data_float


# --- 4. Головна програма-драйвер ---

def print_results_from_files(calc_result):
    """
    Виводить на екран результати, зчитані з файлів, та порівнює їх.
    """
    txt_data = read_txt()
    bin_data = read_bin()

    print("\n--- Результати читання файлів ---")
    print(f"Зчитано з {FNAME_TXT} (текст): {txt_data}")
    print(f"Зчитано з {FNAME_BIN} (двійковий): {bin_data}")

    # Перевірка коректності читання двійкового формату
    if isinstance(bin_data, float) and abs(bin_data - calc_result) < 1e-9:
        print("\n[Статус] Зчитування двійкового файлу успішне.")
    elif isinstance(bin_data, str) and bin_data != "Файл не знайдено.":
        print(f"\n[Статус] Помилка двійкового читання: {bin_data}")
        
    # Перевірка коректності читання текстового формату
    if str(calc_result) in str(txt_data):
        print("[Статус] Зчитування текстового файлу успішне.")
    else:
        print("[Статус] Помилка текстового читання або вмісту.")


def main():
    """
    Основна функція програми: запит даних, обчислення, запис/читання.
    """
    print("--- Програма для обчислення y = 2x / sin(x) ---")
    
    try:
        # Запит кута x. Дозволяємо дробові числа (float)
        x_str = input("Введіть кут x у градусах (можна дробове): ")
        x = float(x_str) 
        
        # Обчислення
        result = calc(x)
        
        # Запис
        write_txt(result)
        write_bin(result)
        
        print(f"\nРезультат обчислення: {result:.4f}")
        
        # Читання та вивід
        print_results_from_files(result)

    except ValueError:
        # Ловить, якщо input не може бути перетворений на float
        print("\nПомилка: введено некоректне число.", file=sys.stderr)
    except ZeroDivisionError as e:
        # Ловить, якщо sin(x) = 0
        print(f"\nПомилка обчислення: {e}", file=sys.stderr)
    except Exception as e:
        print(f"\nСталася невідома помилка: {e}", file=sys.stderr)
        
    finally:
        print("\nПрограма завершила роботу.")

# Перевірка, чи файл запускається безпосередньо
if __name__ == "__main__":
    main()