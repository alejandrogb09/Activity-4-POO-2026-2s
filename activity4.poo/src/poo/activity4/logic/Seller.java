package poo.activity4.logic;

import java.util.Scanner;

public class Seller {

    private String firstName;
    private String lastName;
    private int age;

    public Seller(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void verifyAge(int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Age cannot be negative or greater than 120.");
        }
        if (age <= 18) {
            throw new IllegalArgumentException("Seller must be over 18 years old.");
        }
        this.age = age;
    }

    public String getFormattedDetails() {
        return "Seller first name = " + firstName + System.lineSeparator()
                + "Seller last name = " + lastName + System.lineSeparator()
                + "Seller age = " + age;
    }

    public void print() {
        System.out.println(getFormattedDetails());
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Seller first name = ");
            String firstName = scanner.next();

            System.out.print("Seller last name = ");
            String lastName = scanner.next();

            System.out.print("Seller age = ");
            int age = scanner.nextInt();

            Seller seller = new Seller(firstName, lastName);
            seller.verifyAge(age);
            seller.print();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}