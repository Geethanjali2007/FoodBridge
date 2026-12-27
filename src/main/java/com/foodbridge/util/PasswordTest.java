package com.foodbridge.util;

public class PasswordTest {

    public static void main(String[] args) {

        String password = "FoodBridge@123";

        String hashedPassword =
                PasswordUtil.hashPassword(password);

        System.out.println("Generated hash:");
        System.out.println(hashedPassword);

        boolean correctPassword =
                PasswordUtil.verifyPassword(
                        password, hashedPassword);

        boolean wrongPassword =
                PasswordUtil.verifyPassword(
                        "WrongPassword", hashedPassword);

        System.out.println("Correct password: " + correctPassword);
        System.out.println("Wrong password: " + wrongPassword);
    }
}