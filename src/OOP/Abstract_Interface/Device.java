package OOP.Abstract_Interface;

abstract class Device {
    public abstract void turnOn();
    public void turnOff() {
        System.out.println("Device turned off");
    }
}

class Phone extends Device {
    public void turnOn() {
        System.out.println("Device turned on");
    }

}

class Mobile extends Device {
    public void turnOn() {
        System.out.println("Device turned off");
    }

}
