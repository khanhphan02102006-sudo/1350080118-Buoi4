package Employee;

public class Main {
    public static void main(String[] args) {
        Employee e = new Employee(1, "An", "Nguyen", 1000);

        System.out.println(e.getFullName());
        System.out.println(e.getSalary());
        System.out.println(e.getAnnualSalary());

        e.upToSalary(10);

        System.out.println(e.getSalary());
        System.out.println(e.toString());
    }
}
