package middle.task.one;

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000);
        account.push(500);
        account.pop(300);
        account.pop(8000);
        System.out.println("Баланс: " + account.getBalance());
    }
}
