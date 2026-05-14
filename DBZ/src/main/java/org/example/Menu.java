package org.example;
import java.io.FileWriter;
import java.io.IOException;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

    Scanner scanner = new Scanner(System.in);
    ArrayList<Fighter>team = new ArrayList<>();
boolean running=true;
    public void menu() {
       while (running)  {
            System.out.println("===DBZ Battle Arena===");
            System.out.println("1) Create Saiyan");
            System.out.println("2) Create Namekian");
            System.out.println("3) View Team");
            System.out.println("4) Calculate Total Team Power");
            System.out.println("5) Start Battle");
            System.out.println("6) Save Battle Report");
            System.out.println("0) Exit");
            System.out.println("choose an option:");
            String choice = scanner.nextLine();
            if (choice.equals("1")) {
                userName("Saiyan");
            }
            if (choice.equals("2")) {
                userName("Namekian");
            }
            if (choice.equals("3")) {
              viewTeam();
            }
            if (choice.equals("4")) {
                calculateTeam();
            }
            if (choice.equals("5")) {
                startBattle();
            }
            if (choice.equals("6")){
                saveTeamToCSV(team);
            }
            if (choice.equals("0")) {
                System.out.println("Logging out...");
                return;
            }
        }
    }
    public void userName(String _name) {
        System.out.println("Enter " + _name + " Name:");
        String name = scanner.nextLine();
        System.out.println("Power Level:");
        int power = scanner.nextInt();
        System.out.println("Health:");
        int health = scanner.nextInt();
        scanner.nextLine();
        Fighter fighter = new Fighter(name, power, health);
        team.add(fighter);
        System.out.println(name + " has been added to team");
    }
   public void calculateTeam() {
       int total = 0;
       for (Fighter f : team) {
           total += f.getPowerLevel();
           System.out.println("Total power:" + total);
       }
   }
        public void saveTeamToCSV(ArrayList<Fighter> team) {
        try {
            FileWriter writer = new FileWriter("fighters.csv");
            for (Fighter f : team) {
                writer.write(f.getName() + "," + f.getPowerLevel() + "," + f.getHealth() + "\n");
            }
            writer.close();
            System.out.println("Battle report saved");
        } catch (IOException e) {
            System.out.println("Error saving file");
            e.printStackTrace();
        }
    }
public void viewTeam(){
        for (Fighter f : team) {
            f.displayInfo();
        }
    }
    public void startBattle() {

        for (int i = 0; i < team.size(); i++) {
            System.out.println(i + ": " + team.get(i).getName());
        }
        System.out.println("Choose attacker:");
        int attackerIndex = scanner.nextInt();
        System.out.println("Choose target:");
        int targetIndex = scanner.nextInt();
        scanner.nextLine();
        Fighter attacker = team.get(attackerIndex);
        Fighter target = team.get(targetIndex);
        attacker.attack(target);
    }
}



