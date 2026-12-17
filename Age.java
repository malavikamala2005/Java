package com.test;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.Period;

public class Age {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Birth Year (ex: 2005): ");
        int birthYear = sc.nextInt();

        System.out.print("Enter Birth Month (1-12): ");
        int birthMonth = sc.nextInt();

        System.out.print("Enter Birth Date (1-31): ");
        int birthDay = sc.nextInt();

        LocalDate birthDate = LocalDate.of(birthYear, birthMonth, birthDay);
        LocalDate today = LocalDate.now();

        Period age = Period.between(birthDate, today);

        System.out.println("Your Age is: " + age.getYears() + " Years, " + age.getMonths() + " Months, " + age.getDays() + " Days");
    }
}