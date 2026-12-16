package hard.task;

import java.util.OptionalInt;

public class Bank {
    private final middle.task.two.Bank accounts;
    private final int maxBalance;
    private int reserve;

    public Bank(int maxBalance, int maxAccounts) {
        if (maxBalance <= 0) {
            throw new IllegalArgumentException("Баланс банка должен быть положительным.");
        }
        this.maxBalance = maxBalance;
        reserve = maxBalance;
        accounts = new middle.task.two.Bank(maxAccounts);
    }

    public OptionalInt openAccount(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным.");
        }
        if (amount > reserve) {
            return OptionalInt.empty();
        }
        int number = accounts.openAccount(amount);
        reserve -= amount;
        return OptionalInt.of(number);
    }

    public boolean deposit(int number, int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной.");
        }
        if (amount > reserve) {
            return false;
        }
        accounts.deposit(number, amount);
        reserve -= amount;
        return true;
    }

    public boolean transfer(int from, int to, int amount) {
        return accounts.transfer(from, to, amount);
    }

    public int getBalance(int number) {
        return accounts.getBalance(number);
    }

    public int getReserve() {
        return reserve;
    }

    public int totalInAccounts() {
        return maxBalance - reserve;
    }
}
