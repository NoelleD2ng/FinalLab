/**
 * Stores a citizen's name.
 *
 * @author Noelle Dang
 * @version v1.0
 * @since 12/16/2026
 */
public class Citizen {
    private String firstName;
    private String lastName;

    /**
     * Initializes the name to No Name.
     */
    public Citizen() {
        firstName = "No Name";
        lastName = "No Name";
    }

    /**
     * Initializes the citizen's name.
     *
     * @param inFirst first name
     * @param inLast last name
     */
    public Citizen(String inFirst, String inLast) {
        firstName = inFirst;
        lastName = inLast;
    }

    /**
     * Sets the first name.
     *
     * @param inFirst first name
     */
    public void setFirstName(String inFirst) {
        firstName = inFirst;
    }

    /**
     * Returns the first name.
     *
     * @return first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the last name.
     *
     * @param inLast last name
     */
    public void setLastName(String inLast) {
        lastName = inLast;
    }

    /**
     * Returns the last name.
     *
     * @return last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Returns the full name.
     *
     * @return first and last name
     */
    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}
