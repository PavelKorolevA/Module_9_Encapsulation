package hard.task;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank(1000, 5);
        int first = bank.openAccount(400).orElseThrow();
        int second = bank.openAccount(400).orElseThrow();
        if (bank.openAccount(300).isEmpty()) {
            System.out.println("Недостаточно средств в резерве банка.");
        }
        bank.transfer(first, second, 150);
        System.out.printf("Счета: %d и %d. На счетах: %d. Резерв: %d.%n",
                bank.getBalance(first), bank.getBalance(second), bank.totalInAccounts(), bank.getReserve());

        bank.deposit(second, 200);
        bank.transfer(second, first, 50);
        System.out.printf("Счета: %d и %d. На счетах: %d. Резерв: %d.%n",
                bank.getBalance(first), bank.getBalance(second), bank.totalInAccounts(), bank.getReserve());
    }
}
