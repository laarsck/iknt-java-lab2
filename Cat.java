public class Cat {
    private String name;

    public Cat(String name) {
        this.name =name;
    }

    public String toString() {
        return "кот: " + name;
    }

    public void meow() {
        System.out.println(name + ": мяу!");
    }

    public void meow(int count) {
        System.out.print(name + ": ");
        for (int i = 0; i < count; i++) {
            System.out.print("мяу");
            if (i < count - 1) {
                System.out.print("-");
            }
        }
        System.out.println("!");
    }

    public String getName() {
        return name;
    }

}

