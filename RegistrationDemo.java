import java.io.IOException;

/**
 * Runs the registration program.
 *
 * @author Noelle Dang
 * @version v1.0
 * @since 12/16/2026
 */
public class RegistrationDemo {
    /**
     * Reads registrations and writes the results.
     *
     * @param args command-line arguments
     * @throws IOException if a file cannot be opened
     */
    public static void main(String[] args) throws IOException {
        RegistrationMethods dmv = new RegistrationMethods();
        dmv.setFileNames();

        int size = dmv.getArraySize();
        CarOwner[] ltState = new CarOwner[size];
        dmv.processTextToArray(ltState);

        dmv.printArrayToFile("List of Car Owners", ltState);

        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("Owners with Expired Registration", overdue);

        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);

        System.out.println("The output file can be found at: " + dmv.getOutputFileName());
    }
}
