package Unit3;

class Person {

    private String name;

    public void setName(String n) {
        name = n;
    }

    public String getName() {
        return name;
    }
}

public class Lab5 {

    public static void main(String[] args) {

        Person p = new Person();

        p.setName("Rozit");

        System.out.println("Name: " + p.getName());
    }
}