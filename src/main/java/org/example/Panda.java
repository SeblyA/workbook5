package org.example;

public class Panda extends Animal {
    // Panda is child class of animal
    public void Talk() {
        System.out.println("wu wu");
    }

    @Override
    void Eat() {
        System.out.println("This animal can eat now");
    }


}
