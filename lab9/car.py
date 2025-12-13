# lab9_package/car.py

from typing import Literal

"""
Базовий клас, що представляє загальний автомобіль.
"""
class Car:
    """
    Клас Car містить базові характеристики та методи для всіх транспортних засобів.
    """
    def __init__(self, brand: str, year: int, engine_on: bool = False):
        """
        Конструктор базового класу.
        :param brand: Марка автомобіля.
        :param year: Рік випуску.
        :param engine_on: Початковий стан двигуна.
        """
        self.brand = brand
        self.year = year
        self._engine_on = engine_on
        print(f"[Car] Об'єкт {self.brand} ({self.year}) створено.")

    def start_engine(self):
        """ Запускає двигун. """
        if not self._engine_on:
            self._engine_on = True
            print(f"[Car] Двигун {self.brand} запущено.")
        else:
            print("[Car] Двигун вже працює.")

    def stop_engine(self):
        """ Зупиняє двигун. """
        if self._engine_on:
            self._engine_on = False
            print(f"[Car] Двигун {self.brand} зупинено.")
        else:
            print("[Car] Двигун вже вимкнений.")

    def get_status(self) -> str:
        """ Повертає поточний статус автомобіля. """
        status = "Працює" if self._engine_on else "Вимкнений"
        return f"Марка: {self.brand}, Рік: {self.year}, Стан двигуна: {status}"
        
    def __str__(self):
        """ Метод для зручного виведення інформації про об'єкт. """
        return self.get_status()


