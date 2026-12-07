class Wallet {

    private double balance;
    private final int id;
    private String lastWithdrawMode = "None";

    static int counter = 1;

    Wallet() {
        this.balance = 0;
        this.id = counter++;
    }

    Wallet(double balance) {
        this.balance = balance;
        this.id = counter++;
    }

    void deposit(double amount) {
        this.balance = this.balance + amount;
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            this.balance = this.balance - amount;
            this.lastWithdrawMode = "Normal";
        }
    }

    void withdraw(double amount, String mode) {
        if (amount <= balance && (mode.equals("ATM") || mode.equals("ONLINE"))) {
            this.balance = this.balance - amount;
            this.lastWithdrawMode = mode;
        }
    }

    void display() {
        System.out.println("Wallet ID: " + this.id);
        System.out.println("Balance: " + this.balance);
        System.out.println("Last Withdraw Mode: " + this.lastWithdrawMode);
        System.out.println();
    }
}

public class Alltask {

    static void addBonus(Wallet wallet, double amount) {
        wallet.deposit(amount);
    }

    static void swap(Wallet w1, Wallet w2) {
        Wallet temp = w1;
        w1 = w2;
        w2 = temp;
    }

    public static void main(String[] args) {

        Wallet wallet1 = new Wallet(1000);
        Wallet wallet2 = new Wallet(2000);

        wallet1.withdraw(200);
        wallet2.withdraw(300, "ATM");

        addBonus(wallet1, 500);

        swap(wallet1, wallet2);

        wallet1.display();
        wallet2.display();
    }
}