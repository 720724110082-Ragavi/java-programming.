
public class Attendance {

    public static void main(String[] args) {

        final int policyCode = 101;

        String name = "Ragavi";

        // Permanent Employee
        int permanentDays = 2;
        double permanentSalary = 30000;
        double permanentDeduction = 500;

        System.out.println("Permanent Employee Details");
        System.out.println("Employee Name: " + name);
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Present Days: " + permanentDays);

        double permanentTotal =
            permanentSalary - (permanentDeduction * (30 - permanentDays));

        System.out.println("Salary Deduction: " +
            (permanentDeduction * (30 - permanentDays)));

        System.out.println("Final Salary: " + permanentTotal);

        System.out.println();

        // Contract Employee
        int contractDays = 25;
        double contractSalary = 20000;
        double dailyDeduction = 300;

        System.out.println("Contract Employee Details");
        System.out.println("Employee Name: " + name);
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Present Days: " + contractDays);

        double absentDays = 30 - contractDays;
        double contractTotal =
            contractSalary - (dailyDeduction * absentDays);

        System.out.println("Salary Deduction: " +
            (dailyDeduction * absentDays));

        System.out.println("Final Salary: " + contractTotal);
    }
}
