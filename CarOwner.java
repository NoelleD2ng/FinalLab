/**
 * Stores a car owner's registration.
 *
 * @author Noelle Dang
 * @version v1.0
 * @since 12/16/2026
 */
public class CarOwner extends Citizen {
    private String license;
    private int month;
    private int year;

    /**
     * Initializes the car owner with default values.
     */
    public CarOwner() {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }

    /**
     * Initializes a car owner's information.
     *
     * @param inFirst first name
     * @param inLast last name
     * @param inLicense license number
     * @param inMonth registration month
     * @param inYear registration year
     */
    public CarOwner(String inFirst, String inLast, String inLicense,
                    int inMonth, int inYear) {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }

    /**
     * Sets the license.
     *
     * @param inLicense license number
     */
    public void setLicense(String inLicense) {
        license = inLicense;
    }

    /**
     * Returns the license.
     *
     * @return license number
     */
    public String getLicense() {
        return license;
    }

    /**
     * Sets the registration month.
     *
     * @param inMonth registration month
     */
    public void setmonth(int inMonth) {
        month = inMonth;
    }

    /**
     * Returns the registration month.
     *
     * @return registration month
     */
    public int getMonth() {
        return month;
    }

    /**
     * Sets the registration year.
     *
     * @param inYear registration year
     */
    public void setYear(int inYear) {
        year = inYear;
    }

    /**
     * Returns the registration year.
     *
     * @return registration year
     */
    public int getYear() {
        return year;
    }

    /**
     * Returns the owner's registration information.
     *
     * @return name, license, month and year
     */
    @Override
    public String toString() {
        return super.toString() + "\t\t" + license + "\t\t" + month + "/" + year;
    }
}
