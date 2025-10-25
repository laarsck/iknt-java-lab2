public class Main {
    public static void main(String[] args) {
        Name name_one = new Name("Клеопатра");
        Name name_two = new Name("Пушкин", "Александр", "Сергеевич");
        Name name_three = new Name("Маяковский", "Владимир");

        System.out.println("Задание 1.3\n");

        System.out.println("• " + name_one);
        System.out.println("• " + name_two);
        System.out.println("• " + name_three);

        System.out.println("\nЗадание 2.2\n");

        PersonName personName_one = new PersonName(name_one, 152);
        PersonName personName_two = new PersonName(name_two, 167);
        PersonName personName_three = new PersonName(name_three, 189);

        System.out.println("• Человек с Именем " + personName_one);
        System.out.println("• Человек с Именем " + personName_two);
        System.out.println("• Человек с Именем " + personName_three);

        System.out.println("\nЗадание 2.3\n");

        Name one_Name = new Name("Чудов", "Иван");
        Name two_Name = new Name("Чудов", "Петр");
        Name three_Name = new Name("Борис");

        PersonWithParent ivan = new PersonWithParent(one_Name, 175);
        PersonWithParent petr = new PersonWithParent(two_Name, 180);
        PersonWithParent boris = new PersonWithParent(three_Name, 185);

        petr.setFather(ivan);
        boris.setFather(petr);

        System.out.println("Иван - " + ivan);
        System.out.println("Петр - " + petr);
        System.out.println("Борис - " + boris);

        System.out.println("\nЗадание 3.3\n");

        City a = new City("A");
        City b = new City("B");
        City c = new City("C");
        City d = new City("D");
        City e = new City("E");
        City f = new City("F");

        a.addRoute("B", 5);
        a.addRoute("F", 1);
        a.addRoute("D", 6);
        b.addRoute("A", 5);
        b.addRoute("C", 3);
        c.addRoute("B", 3);
        c.addRoute("D", 4);
        d.addRoute("A", 6);
        d.addRoute("C", 4);
        d.addRoute("E", 2);
        e.addRoute("F", 2);
        f.addRoute("B", 1);
        f.addRoute("E", 2);

        City[] cities = {a, b, c, d, e, f};
        for (City city : cities) {
            System.out.println(city);
        }

        System.out.println("\n\nЗадание 4.5\n");

        NameFour name1 = new NameFour("Клеопатра");
        NameFour name2 = new NameFour("Алескандр", "Сергеевич","Пушкин");
        NameFour name3 = new NameFour("Владимир", "Маяковский");
        NameFour name4 = new NameFour("Христофор","Бонифатьевич");

        printName(name1);
        printName(name2);
        printName(name3);
        printName(name4);

        System.out.println("Задание 4.6\n");

        Person one = new Person("Лев", 170);
        printPerson(one);

        NameFour twoName = new NameFour("Сергей", "Пушкин");
        Person two = new Person(twoName, 168, one);
        printPerson(two);

        Person three = new Person("Александр", 167, two);
        printPerson(three);

        System.out.println("Задание 5.2\n");

        Cat bars = new Cat("Барсик");
        bars.meow();
        bars.meow(3);
    }

    public static void printName(NameFour name){
        System.out.println("Имя - " + (name.getFirstName() != null ? name.getFirstName() : "отстутствует"));
        System.out.println("Фамилия - " + (name.getLastName() != null ? name.getLastName() : "отстутствует"));
        System.out.println("Отчество - " + (name.getMiddleName() != null ? name.getMiddleName() : "отстутствует"));
        System.out.println();
    }

    public static void printPerson(Person person) {
        System.out.println("ФИО человека: " + person.getName());
        System.out.println("Рост: " + person.getHeight());
        System.out.println("Отец: " + (person.getFather() != null ? person.getFather().getName() : "отстутствует"));
        System.out.println("Имя: " + person.getName().getFirstName());
        System.out.println("Фамилия: " + (person.getName().getLastName() != null ? person.getName().getLastName() : "отстутствует"));
        System.out.println("Отчество: " + (person.getName().getMiddleName() != null ? person.getName().getMiddleName() : "отстутствует"));
        System.out.println();
    }
}
