public class Person {
    private NameFour name;
    private int height;
    private Person father;

    public Person(NameFour name, int height, Person father) {
        this.name = name;
        this.height = height;
        this.father = father;
        inmidFromFather();
    }

    public Person(String firstName, int height) {
        this(new NameFour(firstName), height, null);
    }

    public Person(String firstName, int height, Person father) {
        this(new NameFour(firstName), height, father);
    }

    public Person(NameFour name, int height) {
        this(name, height, null);
    }


    private void inmidFromFather() {
        if (father != null && father.name != null) {
            if (name.getLastName() == null && father.name.getLastName() != null) {
                name.setLastName(father.name.getLastName());
            }

            if (name.getMiddleName() == null && father.name.getFirstName() != null) {
                String fathersFirstName = father.name.getFirstName();
                String middleName = fathersFirstName + "ович";
                name.setMiddleName(middleName);
            }
        }
    }

    public String toString() {
        return name + ", " + height;
    }

    public NameFour getName() {
        return name;
    }

    public int getHeight() {
        return height;
    }

    public Person getFather() {
        return father;
    }
}
