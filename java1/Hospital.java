
public class Hospital {

    public static void main(String[] args) {

        final int inpatientId = 101;
        final int outpatientId = 102;

        String name = "Ragavi";

        double inpatientCharge = 5000;
        double roomCharge = 2000;

        double outpatientCharge = 1500;
        double consultationCharge = 500;

        System.out.println("Inpatient Details");
        System.out.println("Patient ID: " + inpatientId);
        System.out.println("Patient Name: " + name);

        double totalInpatient = inpatientCharge + roomCharge;

        System.out.println("Treatment Charge: " + totalInpatient);

        System.out.println();

        System.out.println("Outpatient Details");
        System.out.println("Patient ID: " + outpatientId);
        System.out.println("Patient Name: " + name);

        double totalOutpatient =
            outpatientCharge + consultationCharge;

        System.out.println("Treatment Charge: " + totalOutpatient);
    }
}
