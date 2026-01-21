public class Main {
    public static void main(String[] args) {

        Account a = new Account("A01", "Account A", 50);
        Account b = new Account("B01", "Account B", 10);

        a.transferTo(b, 10);

        System.out.println(a);
        System.out.println(b);
    }
}
