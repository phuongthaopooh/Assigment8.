package Lec9_Inheritance.Super.Example;

public class PolymorphismExample {

    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.makeSound();

        Dogs dog = new Dogs();
        dog.makeSound();

        Cat cat = new Cat();
        cat.makeSound();

    }
}
