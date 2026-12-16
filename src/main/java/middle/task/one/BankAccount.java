package middle.task.one;

public class BankAccount {
    private int balance;

    public BankAccount(int balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным.");
        }
        this.balance = balance;
    }

    public int getBalance() {
        return balance;
    }

    public void push(int money) {
        requirePositive(money);
        balance = Math.addExact(balance, money);
    }

    public void pop(int money) {
        if (!withdraw(money)) {
            System.out.println("Недостаточно средств.");
        }
    }

    public boolean transferTo(BankAccount target, int money) {
        requirePositive(money);
        if (target == this || money > balance || money > Integer.MAX_VALUE - target.balance) {
            return false;
        }
        balance -= money;
        target.balance += money;
        return true;
    }

    private boolean withdraw(int money) {
        requirePositive(money);
        if (money > balance) {
            return false;
        }
        balance -= money;
        return true;
    }

    private static void requirePositive(int money) {
        if (money <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной.");
        }
    }
}
