package ru.student.weapons;

/**
 * Корень иерархии оружия. Количество патронов никогда не бывает отрицательным.
 *
 * Отличия от рисунка 2.10 (там были ошибки): getAmmo() возвращает true, когда патрон
 * действительно извлечён, а load() добавляет патроны, а не заменяет их.
 */
public abstract class Weapon {
    protected int ammo;

    public Weapon(int ammo) {
        if (ammo < 0) {
            throw new IllegalArgumentException("Количество патронов не может быть отрицательным");
        }
        this.ammo = ammo;
    }

    public abstract void shoot();

    /** Сколько патронов сейчас в оружии. */
    public int ammo() {
        return ammo;
    }

    /** Извлекает один патрон. true - патрон был, false - патронов нет. */
    public boolean getAmmo() {
        if (ammo == 0) {
            return false;
        }
        ammo--;
        return true;
    }

    /** Добавляет патроны, возвращает число не поместившихся (у базового оружия лимита нет). */
    public int load(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Отрицательного числа патронов быть не может: " + count);
        }
        ammo += count;
        return 0;
    }
}
