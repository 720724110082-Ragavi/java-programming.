class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculatePay());
    }
}

class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patientsSeen;

    Doctor(int id, String name, double salary,
           String specialization, double fee, int patients) {
        super(id, name, salary);
        this.specialization = specialization;
        consultationFee = fee;
        patientsSeen = patients;
    }

    double calculatePay() {
        return salary + consultationFee * patientsSeen;
    }
}

class Nurse extends Staff {
    String shift;
    int wardNumber;
    double nightAllowance;

    Nurse(int id, String name, double salary,
          String shift, int wardNumber, double allowance) {
        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
        nightAllowance = allowance;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("Night"))
            return salary + nightAllowance;

        return salary;
    }
}

class Technician extends Staff {
    String labName;
    String certifications;
    double certificationBonus;

    Technician(int id, String name, double salary,
               String labName, String certifications,
               double bonus) {
        super(id, name, salary);
        this.labName = labName;
        this.certifications = certifications;
        certificationBonus = bonus;
    }

    double calculatePay() {
        return salary + certificationBonus;
    }
}

public class HospitalManagement {
    public static void main(String[] args) {

        Staff[] staff = {
            new Doctor(101, "Ravi", 30000,
                       "Cardiology", 500, 20),

            new Nurse(102, "Priya", 20000,
                      "Night", 5, 3000),

            new Technician(103, "Arun", 18000,
                           "Blood Lab", "DMLT", 2000)
        };

        System.out.println("Hospital Payroll Report");

        for (Staff s : staff) {
            System.out.println("----------------");
            s.display();
        }
    }
}