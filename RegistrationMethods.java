import java.util.*;
import java.io.*;

/**
 * Processes car registration records.
 *
 * @author Noelle Dangx
 * @version v1.0
 * @since 12/16/2026
 */
public class RegistrationMethods {
    private String inputFileName;
    private String outputFileName;
    public static final int REG_MONTH = 4;
    public static final int REG_YEAR = 2026;

    /**
     * Gets the input and output file paths.
     *
     * @throws IOException if the output file cannot be opened
     */
    public void setFileNames() throws IOException {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
        inputFileName = keyboard.nextLine();
        File inputFile = new File(inputFileName);

        while (!inputFile.isFile()) {
            System.out.println("File not found. Please try again.");
            System.out.print("Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
            inputFileName = keyboard.nextLine();
            inputFile = new File(inputFileName);
        }

        System.out.print("Enter the path where output.txt should be saved (ie c:/tmp/output.txt): ");
        outputFileName = keyboard.nextLine();
        File outputFile = new File(outputFileName);

        while (outputFile.getCanonicalFile().equals(inputFile.getCanonicalFile())) {
            System.out.println("Please choose a different file for the output.");
            System.out.print("Enter the path where output.txt should be saved (ie c:/tmp/output.txt): ");
            outputFileName = keyboard.nextLine();
            outputFile = new File(outputFileName);
        }

        FileWriter output = new FileWriter(outputFileName);
        output.close();
        keyboard.close();
    }

    /**
     * Counts the records in the input file.
     *
     * @return number of car owners
     * @throws IOException if the input file cannot be opened
     */
    public int getArraySize() throws IOException {
        File file = new File(inputFileName);
        Scanner input = new Scanner(file);
        int size = 0;

        if (input.hasNextLine()) {
            input.nextLine();
        }

        while (input.hasNextLine()) {
            String line = input.nextLine();

            if (!line.trim().isEmpty()) {
                size++;
            }
        }

        input.close();
        return size;
    }

    /**
     * Reads the file and fills the array.
     *
     * @param inArray array of car owners
     * @throws IOException if the input file cannot be opened
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException {
        File file = new File(inputFileName);
        Scanner input = new Scanner(file);
        int element = 0;

        if (input.hasNextLine()) {
            input.nextLine();
        }

        while (input.hasNextLine()) {
            String line = input.nextLine();

            if (!line.trim().isEmpty()) {
                String[] data = line.split(",");
                inArray[element] = new CarOwner(data[1], data[0], data[2],
                        Integer.parseInt(data[3]), Integer.parseInt(data[4]));
                element++;
            }
        }

        input.close();
    }

    /**
     * Writes a list of owners to the output file.
     *
     * @param inMsg section heading
     * @param inArray array of car owners
     * @throws IOException if the output file cannot be opened
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException {
        FileWriter file = new FileWriter(outputFileName, true);
        PrintWriter output = new PrintWriter(file);

        output.println(inMsg);

        for (CarOwner owner : inArray) {
            output.println(owner);
        }

        output.println();
        output.close();
    }

    /**
     * Finds owners with expired registrations.
     *
     * @param inArray array of car owners
     * @return owners with expired registrations
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray) {
        int monthsTotal = REG_YEAR * 12 + REG_MONTH;
        int count = 0;

        for (int i = 0; i < inArray.length; i++) {
            int months = monthsTotal - (inArray[i].getYear() * 12 + inArray[i].getMonth());

            if (months > 12) {
                count++;
            }
        }

        CarOwner[] overdue = new CarOwner[count];
        int element = 0;

        for (int i = 0; i < inArray.length; i++) {
            int months = monthsTotal - (inArray[i].getYear() * 12 + inArray[i].getMonth());

            if (months > 12) {
                overdue[element] = inArray[i];
                element++;
            }
        }

        return overdue;
    }

    /**
     * Finds owners whose registrations are almost due.
     *
     * @param inArray array of car owners
     * @return owners with registrations 10 to 12 months old
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray) {
        int monthsTotal = REG_YEAR * 12 + REG_MONTH;
        int count = 0;

        for (int i = 0; i < inArray.length; i++) {
            int months = monthsTotal - (inArray[i].getYear() * 12 + inArray[i].getMonth());

            if (months > 9 && months <= 12) {
                count++;
            }
        }

        CarOwner[] almostDue = new CarOwner[count];
        int element = 0;

        for (int i = 0; i < inArray.length; i++) {
            int months = monthsTotal - (inArray[i].getYear() * 12 + inArray[i].getMonth());

            if (months > 9 && months <= 12) {
                almostDue[element] = inArray[i];
                element++;
            }
        }

        return almostDue;
    }

    /**
     * Returns the output file path.
     *
     * @return output file path
     */
    public String getOutputFileName() {
        return outputFileName;
    }
}
