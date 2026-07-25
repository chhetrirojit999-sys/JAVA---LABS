package Unit3;

abstract class Animal {

    abstract void sound();
}

class Dog extends Animal {

    void sound() {
        System.out.println("Dog barks");
    }
}

public class Lab3 {

    public static void main(String[] args) {

        Animal a = new Dog();
        a.sound();
    }
}