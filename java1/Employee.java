
public class Employee {

    public static void main(String[] args) {

        final int empId1 = 101;
        final int empId2 = 102;

        String name1 = "Ragavi";
        String name2 = "Ragavi";

        double teachingSalary = 30000;
        double adminSalary = 25000;

        System.out.println("Teaching Staff Details");
        System.out.println("Employee ID: " + empId1);
        System.out.println("Employee Name: " + name1);
        System.out.println("Salary: " + (teachingSalary + 5000));

        System.out.println();

        System.out.println("Administrative Staff Details");
        System.out.println("Employee ID: " + empId2);
        System.out.println("Employee Name: " + name2);
        System.out.println("Salary: " + (adminSalary + 3000));
    }
}
