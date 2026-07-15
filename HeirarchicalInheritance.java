// Parent Class
class Animal {
    String name;

    Animal(String name) {
        this.name = name;
        System.out.println("Animal Constructor Called");
    }

    void display() {
        System.out.println("Animal Name: " + name);
    }
}

// Child Class 1
class Dog extends Animal {

    Dog(String name) {
        super(name);   // Calls Animal constructor
        System.out.println("Dog Constructor Called");
    }

    void sound() {
        System.out.println("Dog barks");
    }
}

// Child Class 2
class Cat extends Animal {

    Cat(String name) {
        super(name);   // Calls Animal constructor
        System.out.println("Cat Constructor Called");
    }

    void sound() {
        System.out.println("Cat meows");
    }
}

// Main Class
public class HierarchicalInheritance {
    public static void main(String[] args) {

        Dog d = new Dog("Tommy");
        System.out.println();
        d.display();
        d.sound();

        System.out.println();

        Cat c = new Cat("Kitty");
        System.out.println();
        c.display();
        c.sound();
    }
}