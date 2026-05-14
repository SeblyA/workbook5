package org.example;

public class Saiyan extends Fighter {
    public Saiyan (String name,int powerLevel,int health){
        super(name,powerLevel,health);
    }
    public void transform(){
        int newPowerLevel= getPowerLevel()*2;
                setPowerLevel(newPowerLevel);
        System.out.println(getName()+ "transforms into Super saiyan!");

        System.out.println("New power level is "+ getPowerLevel());
    }


    }
