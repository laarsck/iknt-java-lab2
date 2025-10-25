public class Name {
    private String lastName;
    private String firstName;
    private String middleName;

    public Name(String lastName, String firstName, String middleName) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
    }

    public Name(String lastName, String firstName) {
        this(lastName, firstName, null);
    }

    public Name(String firstName) {
        this(null, firstName, null);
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
