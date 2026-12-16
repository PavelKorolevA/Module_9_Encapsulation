package middle.task.three;

public class Car {
    private final String number;

    public Car(String number) {
        if (number.isBlank()) {
            throw new IllegalArgumentException("Номер машины не может быть пустым.");
        }
        this.number = number.strip().toUpperCase(java.util.Locale.ROOT);
    }

    public String getNumber() {
        return number;
    }
}
