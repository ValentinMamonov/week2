public class BankAccount {

    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    // Метод для пополнения счёта
    public void deposit(double amount) {
        balance += amount;
    }

    // Метод для снятия денег
    public void withdraw(double amount) {
        if (amount > balance)
            System.out.println("Ошибка: недостаточно средств на счёте!");
        else
            balance -= amount;
    }

    // Метод для получения текущего баланса
    public double getBalance() {
        return balance;
    }

    // Для удобства — вывод информации
    public String printInfo() {
        return "Банковский счёт: " + accountNumber +
                "\nБаланс: " + balance;
    }
}
