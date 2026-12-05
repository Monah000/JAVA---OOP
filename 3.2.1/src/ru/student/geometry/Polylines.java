package ru.student.geometry;

import java.util.ArrayList;
import java.util.List;

public class Polylines {
    private Polylines() { }

    /** Объединяет ломаные всех переданных объектов в одну Ломаную. */
    public static Polyline union(PolylineSource... sources) {
        List<Point> all = new ArrayList<>();
        for (PolylineSource s : sources) {
            for (Point p : s.getPolyline().getPoints()) {
                all.add(p);
            }
        }
        return new Polyline(all.toArray(new Point[0]));
    }
}
