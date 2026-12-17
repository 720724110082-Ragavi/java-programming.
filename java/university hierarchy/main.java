class Institution implements AutoCloseable {
    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution Created");
    }

    public void close() {
        System.out.println("Institution Cleaned");
    }
}

class College extends Institution {
    String university;
    int departments;

    College(String name, String location,
            String university, int departments) {
        super(name, location);
        this.university = university;
        this.departments = departments;
        System.out.println("College Created");
    }

    public void close() {
        System.out.println("College Cleaned");
        super.close();
    }
}

class Department extends College {
    String deptName;
    String hod;

    Department(String name, String location,
               String university, int departments,
               String deptName, String hod) {
        super(name, location, university, departments);
        this.deptName = deptName;
        this.hod = hod;
        System.out.println("Department Created");
    }

    public void close() {
        System.out.println("Department Cleaned");
        super.close();
    }
}

public class UniversityHierarchy {
    public static void main(String[] args) {

        try (Department d = new Department(
            "ABC Institution", "Chennai",
            "Anna University", 10,
            "Information Technology", "Ravi"
        )) {
            System.out.println("Department: " + d.deptName);
            System.out.println("HOD: " + d.hod);
        }
    }
}