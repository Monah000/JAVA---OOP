public class Gun {
    private final int maxAmmo;
    private int ammo;

    public Gun(int maxAmmo, int ammo) {
        if (maxAmmo <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть положительной");
        }
        if (ammo < 0 || ammo > maxAmmo) {
            throw new IllegalArgumentException("Начальное число патронов должно быть от 0 до " + maxAmmo);
        }
        this.maxAmmo = maxAmmo;
        this.ammo = ammo;
    }

    /** Пустой пистолет заданной вместимости. */
    public Gun(int maxAmmo) {
        this(maxAmmo, 0);
    }

    /** Пистолет по умолчанию: вместимость 5, заряжен полностью. */
    public Gun() {
        this(5, 5);
    }

    public int getMaxAmmo() { return maxAmmo; }
    public int getAmmo() { return ammo; }
    public boolean isLoaded() { return ammo > 0; }

    /** Заряжает патроны, возвращает количество не поместившихся (лишних). */
    public int load(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Отрицательного числа патронов быть не может: " + count);
        }
        int fit = Math.min(count, maxAmmo - ammo);
        ammo += fit;
        return count - fit;
    }

    /** Разряжает пистолет, возвращает количество извлечённых патронов. */
    public int unload() {
        int result = ammo;
        ammo = 0;
        return result;
    }

    public void shoot() {
        if (ammo > 0) {
            System.out.println("Бах!");
            ammo--;
        } else {
            System.out.println("Клац!");
        }
    }
}
