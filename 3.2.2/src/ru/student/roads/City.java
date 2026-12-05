package ru.student.roads;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class City {
    private final String name;
    private final Map<City, Integer> roads = new LinkedHashMap<>();

    public City(String name) {
        this.name = name;
    }

    /** Города можно создавать с заранее заданными дорогами. */
    public City(String name, Map<City, Integer> roads) {
        this(name);
        for (Map.Entry<City, Integer> e : roads.entrySet()) {
            addRoad(e.getKey(), e.getValue());
        }
    }

    public String getName() {
        return name;
    }

    /** Новая дорога или обновление стоимости уже существующей (прямая дорога в город только одна). */
    public void addRoad(City to, int cost) {
        if (to == null) {
            throw new IllegalArgumentException("Город назначения не указан");
        }
        if (cost < 0) {
            throw new IllegalArgumentException("Стоимость не может быть отрицательной");
        }
        roads.put(to, cost);
    }

    public void removeRoad(City to) {
        roads.remove(to);
    }

    /** null, если прямой дороги нет. */
    public Integer getCost(City to) {
        return roads.get(to);
    }

    /** Копия: изменить дороги можно только через методы города. */
    public Map<City, Integer> getRoads() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(roads));
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name).append(": [");
        boolean first = true;
        for (Map.Entry<City, Integer> e : roads.entrySet()) {
            if (!first) sb.append(", ");
            sb.append(e.getKey().name).append(": ").append(e.getValue());
            first = false;
        }
        return sb.append(']').toString();
    }
}
