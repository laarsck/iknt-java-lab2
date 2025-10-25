public class NameFour {
    private String firstName;
    private String lastName;
    private String middleName;

    public NameFour(String firstName) {
        this.firstName = firstName;
        this.lastName = null;
        this.middleName = null;
    }

    public NameFour(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = null;
    }

    public NameFour(String firstName, String lastName, String middleName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String toString() {
        StringBuilder result_name = new StringBuilder();

        if (lastName != null && !lastName.isEmpty()) {
            result_name.append(lastName);
        }

        if (firstName != null && !firstName.isEmpty()) {
            if (result_name.length()>0) result_name.append(" ");
            result_name.append(firstName);
        }

        if (middleName != null && !middleName.isEmpty()) {
            if (result_name.length()>0) result_name.append(" ");
            result_name.append(middleName);
        }

        return result_name.toString();
    }
}
