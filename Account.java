public class Account {
    private String id;
    private String name;
    private int balance;

    public Account(String id, String name, int balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public String getID() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    // Nạp tiền
    public void credit(int amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Trừ tiền
    public void debit(int amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Thanh toán không thành công");
        }
    }

    // Chuyển tiền
    public void transferTo(Account account, int amount) {
        if (amount <= balance) {
            this.balance -= amount;
            account.balance += amount;
        } else {
            System.out.println("Chuyển tiền không thành công");
        }
    }

    public String toString() {
        return "Account[id=" + id +
               ", name=" + name +
               ", balance=" + balance + "]";
    }
}
