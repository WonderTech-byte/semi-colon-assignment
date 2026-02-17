package oop;

public class Airplane extends Vehicle implements moveable{

    @Override
    void move() {
        System.out.println("moves on air");
    }

    @Override
    public void moveablef() {
        System.out.println("moves on the AAAAirr");
    }
}
