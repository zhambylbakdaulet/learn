package OOP;

public class Animal {
    public void makeSound() {
        System.out.println("Who are you?");
    }
}

class Dog extends Animal {
    public void makeSound() {
        super.makeSound();
        System.out.println("I'm a Dog");
    }
}

class Cat extends Animal {
    public void makeSound() {
        super.makeSound();
        System.out.println("I'm a Cat");
    }
}

class Cow extends Animal {
    public void makeSound() {
        super.makeSound();
        System.out.println("I'm a Cow");
    }
}





