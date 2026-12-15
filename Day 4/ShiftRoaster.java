import java.util.Arrays;
import java.util.List;

class ShiftRoster {

    static List<String> resetShiftRoster(String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);

        return Arrays.asList(roster);
    }

    public static void main(String[] args) {

        String roster[] = {"Manager", "Worker", "Supervisor"};

        List<String> list = resetShiftRoster(roster, "OPEN");

        System.out.println("After Reset: " + list);

        list.set(1, "Worker");

        System.out.println("Updated List: " + list);
        System.out.println("Updated Array: " + Arrays.toString(roster));

        try {
            list.add("Manager");
        }
        catch (UnsupportedOperationException e) {
            System.out.println("Cannot add elements to fixed-size list");
        }
    }
}