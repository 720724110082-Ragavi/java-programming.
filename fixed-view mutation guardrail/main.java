import java.util.Arrays;
import java.util.List;

public class RosterGuardrail {

    static void resetShiftRoster(
        String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);
    }

    public static void main(String[] args) {

        String[] roster = {
            "Manager", "Developer", "Tester"
        };

        List<String> list = Arrays.asList(roster);

        System.out.println("Original Roster: " + list);

        resetShiftRoster(roster, "OPEN");

        System.out.println("Updated Roster: " + list);

        // Changing an element is allowed.
        list.set(0, "Admin");

        System.out.println("After Set: " + Arrays.toString(roster));

        // Structural modification is not allowed.
        try {
            list.add("HR");
        } catch (UnsupportedOperationException e) {
            System.out.println(
                "Add Operation Not Allowed");
        }
    }
}