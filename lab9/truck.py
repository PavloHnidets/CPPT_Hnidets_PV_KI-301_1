# lab9_package/truck.py

from .car import Car # Імпорт базового класу з того ж пакета
from typing import Literal

"""
Похідний клас, що представляє вантажну машину.
"""
class Truck(Car):
    """
    Клас Truck успадковує Car та додає функціонал для керування вантажем.
    """
    def __init__(self, brand: str, year: int, max_load: float, current_load: float = 0.0):
        """
        Конструктор похідного класу.
        :param max_load: Максимальна вантажопідйомність (тонни).
        :param current_load: Поточний вантаж (тонни).
        """
        super().__init__(brand, year)
        self.max_load = max_load
        self._current_load = current_load
        print(f"[Truck] Вантажівка готова. Макс. вага: {self.max_load:.2f} т.")

    def load_cargo(self, weight: float) -> bool:
        """
        Завантажує вантаж.
        :param weight: Вага, що завантажується.
        :return: True, якщо завантаження успішне, False, якщо перевищено ліміт.
        """
        if self._current_load + weight <= self.max_load:
            self._current_load += weight
            print(f"[Truck] Завантажено {weight:.2f} т. Поточний вантаж: {self._current_load:.2f} т.")
            return True
        else:
            available = self.max_load - self._current_load
            print(f"[Truck] ПОМИЛКА: Ліміт перевищено. Доступно: {available:.2f} т.")
            return False

    def unload_cargo(self, weight: float):
        """
        Розвантажує вантаж.
        :param weight: Вага, що розвантажується.
        """
        if self._current_load >= weight:
            self._current_load -= weight
            print(f"[Truck] Розвантажено {weight:.2f} т. Поточний вантаж: {self._current_load:.2f} т.")
        else:
            print(f"[Truck] ПОМИЛКА: Недостатньо вантажу для розвантаження {weight:.2f} т.")

    def get_status(self) -> str:
        """ Перевизначений метод: Повертає статус машини та інформацію про вантаж. """
        base_status = super().get_status()
        return f"{base_status}, Вантаж: {self._current_load:.2f} т (Макс: {self.max_load:.2f} т)"

    def __str__(self):
        """ Метод для зручного виведення інформації про об'єкт. """
        return self.get_status()
