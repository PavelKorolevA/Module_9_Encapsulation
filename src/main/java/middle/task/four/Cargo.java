package middle.task.four;

public class Cargo {
    private final int weight;

    public Cargo(int weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Вес должен быть положительным.");
        }
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }
}
