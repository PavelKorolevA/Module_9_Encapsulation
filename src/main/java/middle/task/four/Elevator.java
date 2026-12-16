package middle.task.four;

import java.util.ArrayList;
import java.util.List;

public class Elevator {
    private static final int CAPACITY = 500;

    private final List<Cargo> cargo = new ArrayList<>();
    private long loadWeight;
    private boolean arrived;

    public boolean add(Cargo item) {
        if (arrived) {
            throw new IllegalStateException("Сначала выгрузите груз.");
        }
        cargo.add(item);
        loadWeight += item.getWeight();
        return isEnabled();
    }

    public boolean isEnabled() {
        return loadWeight <= CAPACITY;
    }

    public boolean push() {
        if (cargo.isEmpty() || !isEnabled() || arrived) {
            return false;
        }
        arrived = true;
        return true;
    }

    public List<Cargo> pop() {
        List<Cargo> unloaded = List.copyOf(cargo);
        cargo.clear();
        loadWeight = 0;
        arrived = false;
        return unloaded;
    }
}
