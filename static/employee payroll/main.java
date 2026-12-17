class Employee {
    static int count = 1000;

    int id;
    String name;
    double salary;

    Employee(String name, double salary) {
        count++;
        id = count;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Ravi", 25000);
        Employee e2 = new Employee("Priya", 30000);
        Employee e3 = new Employee("Arun", 28000);
        Employee e4 = new Employee("Divya", 35000);
        Employee e5 = new Employee("Kumar", 40000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        System.out.println("Total Employees: " + (count - 1000));
    }
}