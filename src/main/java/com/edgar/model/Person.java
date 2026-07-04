package com.edgar.model;

public abstract class Person implements Printable {

    private String firstName;
    private String lastName;

    public Person(String firstName,
                  String lastName) {

        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name must not be empty");
        }

        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last name must not be empty");
        }

        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void printName() {
        System.out.println(firstName + " " + lastName);
    }

    public abstract void printInformation();
}