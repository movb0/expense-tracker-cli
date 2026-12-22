package org.example;

public class Main {
    public static void main(String[] args) {
      Expense expense1 = new Expense(1500,"Food", "Dinner");
      Expense expense2 = new Expense(4000,"Utility bills", "Electricity bill");

        System.out.println("Expense 1");
        System.out.printf("Amount: %.2f%n", expense1.amount);
        System.out.println("Category: " + expense1.category);
        System.out.println("Description: " + expense1.description);

        System.out.println("Expense 2");
        System.out.printf("Amount: %.2f%n", expense2.amount);
        System.out.println("Category: " + expense2.category);
        System.out.println("Description: " + expense2.description);

    }
    }
