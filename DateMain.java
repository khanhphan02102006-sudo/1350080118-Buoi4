public class Main {
    public static void main(String[] args) {

        Date d = new Date(29, 2, 2024);

        System.out.println(d);
        System.out.println("Leap year: " + d.isLeapYear());

        d.setYear(2023);
        System.out.println(d);
        System.out.println("Leap year: " + d.isLeapYear());
    }
}
