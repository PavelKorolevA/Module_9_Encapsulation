package middle.task.three;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class Parking {
    private final int capacity;
    private final Map<String, Car> cars = new HashMap<>();

    public Parking(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть положительной.");
        }
        this.capacity = capacity;
    }

    public boolean push(Car car) {
        return freeSpaces() > 0 && cars.putIfAbsent(car.getNumber(), car) == null;
    }

    public boolean pop(String number) {
        return cars.remove(number.strip().toUpperCase(Locale.ROOT)) != null;
    }

    public int freeSpaces() {
        return capacity - cars.size();
    }
}
