package ru.student.roads;

import java.util.Map;

/** Город, дороги которого всегда двусторонние (с одинаковой стоимостью). */
public class TwoWayCity extends City {

    public TwoWayCity(String name) {
        super(name);
    }

    public TwoWayCity(String name, Map<City, Integer> roads) {
        super(name);
        for (Map.Entry<City, Integer> e : roads.entrySet()) {
            addRoad(e.getKey(), e.getValue());
        }
    }

    @Override
    public void addRoad(City to, int cost) {
        super.addRoad(to, cost);
        // условие останавливает взаимную рекурсию, когда обратная дорога уже есть
        if (!Integer.valueOf(cost).equals(to.getCost(this))) {
            to.addRoad(this, cost);
        }
    }

    @Override
    public void removeRoad(City to) {
        super.removeRoad(to);
        if (to.getCost(this) != null) {
            to.removeRoad(this);
        }
    }
}
