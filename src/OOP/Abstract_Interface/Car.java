package OOP.Abstract_Interface;

interface Moveable {
    public void move();
}

class Car implements Moveable {
    public void move() {
        System.out.println("Car is moving");
    }
}

class Human implements Moveable {
    public void move() {
        System.out.println("Car is moving");
    }
}

