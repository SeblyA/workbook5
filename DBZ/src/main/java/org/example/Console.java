package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Console {

    Scanner scanner = new Scanner(System.in);
    ArrayList<Fighter>team = new ArrayList<>();
boolean running=true;
    public void menu() {
       while(running)  {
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
                System.out.println("Enter Saiyan Name:");
                String name = scanner.nextLine();
                System.out.println("Power Level:");
                int power = scanner.nextInt();
                System.out.println("Health:");
                int health = scanner.nextInt();
                Fighter fighter = new Fighter(name, power, health);
                team.add(fighter);
                System.out.println(name + " has been added to team");
            }
            if (choice.equals("2")) {
                System.out.println("Enter Namekian Name:");
                String name = scanner.nextLine();
                System.out.println("Power Level:");
                int power = scanner.nextInt();
                System.out.println("Health:");
                int health = scanner.nextInt();
                Fighter fighter = new Fighter(name, power, health);
                team.add(fighter);
                System.out.println(name + " has been added to team");
            }
            if (choice.equals("3")) {
                for (Fighter fighter : team) {
                    fighter.displayInfo();
                }

            }

            if (choice.equals("4")) {
                int total = 0;
                for (Fighter fighter : team) {
                    total += fighter.getHealth();
                    System.out.println("Total power:"+ total);

                }

            }

            if (choice.equals("5")){
                for (int i = 0; i < team.size(); i++){
                    System.out.println(team.get(i).getName());
                    System.out.println("Choose attacker:");
                    int attackerIndex = scanner.nextInt();

                    System.out.println("Choose target:");
                    int targetIndex = scanner.nextInt();

                    Fighter attacker = team.get(attackerIndex);
                    Fighter target = team.get(targetIndex);

                    attacker.attack();
                }
            }
            if (choice.equals("6")){
                saveTeamToCSV();
            }

            if (choice.equals("0")) {
                System.out.println("Logging out...");
                return;
            }
        }
    }
    public void saveTeamToCSV() {
        try {
            FileWriter writer = new FileWriter("fighters.csv");
            for (Fighter f : team) {
                writer.write(f.getName() + "," + f.getPowerLevel() + "," + f.getHealth() + "\n");
            }

            writer.close();

            System.out.println("Team saved to fighters.csv");
        } catch (IOException e) {
            System.out.println("Error saving file");
            e.printStackTrace();
        }
    }

}



