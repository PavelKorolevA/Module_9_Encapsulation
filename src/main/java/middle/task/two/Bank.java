package middle.task.two;

import middle.task.one.BankAccount;

public class Bank {
    private final BankAccount[] accounts;
    private int count;

    public Bank(int maxAccounts) {
        if (maxAccounts <= 0) {
            throw new IllegalArgumentException("Число счетов должно быть положительным.");
        }
        accounts = new BankAccount[maxAccounts];
    }

    public int openAccount(int openingBalance) {
        if (count == accounts.length) {
            throw new IllegalStateException("Достигнут лимит счетов.");
        }
        accounts[count] = new BankAccount(openingBalance);
        return ++count;
    }

    public int getBalance(int accountNumber) {
        return account(accountNumber).getBalance();
    }

    public void deposit(int accountNumber, int money) {
        account(accountNumber).push(money);
    }

    public boolean transfer(int from, int to, int amount) {
        return account(from).transferTo(account(to), amount);
    }

    private BankAccount account(int number) {
        if (number < 1 || number > count) {
            throw new IllegalArgumentException("Такого счёта нет: " + number);
        }
        return accounts[number - 1];
    }
}
