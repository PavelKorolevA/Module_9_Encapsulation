package middle.task.four;

public class Main {
    public static void main(String[] args) {
        Elevator elevator = new Elevator();
        elevator.add(new Cargo(300));
        elevator.add(new Cargo(200));
        if (!elevator.add(new Cargo(1))) {
            System.out.println("Лифт перегружен.");
        }
        if (!elevator.push()) {
            System.out.println("Лифт не может ехать.");
        }
        elevator.pop();

        elevator.add(new Cargo(300));
        elevator.add(new Cargo(200));
        if (elevator.push()) {
            System.out.println("Лифт приехал.");
            System.out.println("Выгружено предметов: " + elevator.pop().size());
        }
    }
}
