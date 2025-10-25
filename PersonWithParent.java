public class PersonWithParent {
    private Name name;
    private int height;
    private PersonWithParent father;

    public PersonWithParent(Name name, int height) {
        this.name = name;
        this.height = height;
        this.father = null;
    }

    public void setFather(PersonWithParent father) {
        this.father = father;
    }

    private void inmidFromFather() {
        if (father != null && father.name != null) {
            if ((name.getLastName() == null || name.getLastName().isEmpty())
                    && father.name.getLastName() != null) {
                name.setLastName(father.name.getLastName());
            }

            if ((name.getMiddleName() == null || name.getMiddleName().isEmpty())
                    && father.name.getFirstName() != null) {
                String fathersName = father.name.getFirstName();
                String middleName = fathersName + "ович";
                name.setMiddleName(middleName);
            }
        }
    }

    public String toString() {
        inmidFromFather();
        return name + ", рост: " + height;
    }

    public Name getName() {
        return name;
    }

    public int getHeight() {
        return height;
    }

    public PersonWithParent getFather() {
        return father;
    }
}

