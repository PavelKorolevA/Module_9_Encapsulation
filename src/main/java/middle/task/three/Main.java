package middle.task.three;

public class Main {
    public static void main(String[] args) {
        Parking parking = new Parking(20);
        for (int i = 1; i <= 20; i++) {
            parking.push(new Car("А" + i));
        }
        Car extra = new Car("А21");
        System.out.println(parking.push(extra) ? "Машина заехала." : "Свободных мест нет.");
        parking.pop("А1");
        System.out.println("Свободно после выезда: " + parking.freeSpaces());
        System.out.println(parking.push(extra) ? "Машина заехала." : "Свободных мест нет.");
    }
}
