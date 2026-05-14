package org.example;

public class  Fighter  {
    private   String name;
    private  int powerLevel;
    private  int health;
    public  Fighter (String name, int powerLevel, int health) {
        this.name = name;
        this.powerLevel = powerLevel;
        this.health = health;
    }

    public void attack(){
        System.out.println(name+"Attacking fighter"+powerLevel);
    }
    public void damage(int damage) {
        health -= damage;
        if (health < 0) {
            health = 0;
        }
        System.out.println(name + "takes" + damage + "damage");
        System.out.println("Health left:" + health);

    }


      void  displayInfo(){
        System.out.println("Name:"+name);
        System.out.println("Power:"+powerLevel);
        System.out.println("Health:"+health);

    }
    public String getName() {
        return name;
    }

    public int getPowerLevel() {
        return powerLevel;
    }

    public int getHealth() {
        return health;
    }

    public void setPowerLevel(int powerLevel) {
        this.powerLevel = powerLevel;
    }

    public void setHealth(int health) {
        this.health = health;
    }

}
