package middle.task.two;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank(5);
        int first = bank.openAccount(600);
        int second = bank.openAccount(200);
        if (bank.transfer(first, second, 350)) {
            System.out.println("Перевод выполнен.");
        }
        if (!bank.transfer(first, second, 300)) {
            System.out.println("Перевод отклонён. Недостаточно средств.");
        }
        System.out.printf("Баланс счетов: %d и %d.%n", bank.getBalance(first), bank.getBalance(second));
    }
}
