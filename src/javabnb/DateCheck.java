package javabnb;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.InputMismatchException;
import java.util.Scanner;

public class DateCheck {
    private int day;
    private int month;
    private int year;
    private int reservYear;
    private LocalDate start;
    private LocalDate end;
    private long daysDuration;
    private String StartDate;
    private String EndDate;

    public DateCheck() {
    }

    // a static final array with max days of each month
    private static final int[] daysPerMonth = { 0, 31, 28, 31, 30, 31, 30, 31, 30, 31, 30, 31, 30 };

    public void dateInputs() {

        Scanner input = new Scanner(System.in);

        // creating a date format and taking the local date of the system
        DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate now = LocalDate.now();

        // reading the starting year, month, day with all checks
        boolean condition;
        boolean valid = false;
        do {
            condition = true;
            do {
                try {
                    System.out.print("\nGive the starting year: ");
                    year = input.nextInt();
                    if (year < 2022) {
                        System.out.println("\nYou can't give a year of the past!");
                    } else if (year > 9999) {
                        System.out.println("\nWe dont support this year date.");
                    } else {
                        condition = false;
                    }
                } catch (InputMismatchException e) {
                    System.err.printf("\nInput error!\nExpected a number.\n");
                    input.nextLine();
                }
            } while (condition);

            condition = true;
            do {
                try {
                    System.out.print("\nGive the number of the starting month: ");
                    month = input.nextInt();
                    if (month <= 0 || month > 12) {
                        System.out.println("\nMonth must be from 1-12!");
                    } else {
                        condition = false;
                    }
                } catch (InputMismatchException e) {
                    System.err.printf("\nInput error!\nExpected a number.\n");
                    input.nextLine();
                }
            } while (condition);

            condition = true;
            do {
                try {
                    System.out.print("\nGive the number of the starting day: ");
                    day = input.nextInt();
                    if (day <= 0 || (day > daysPerMonth[month] && !(month == 2 && day == 29))) {
                        System.out.println("\nThis day is out of range for the specific month and year!");
                    } else if (month == 2 && day == 29 && !(year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))) {
                        System.out.println("\nThis day is out of range for the specific month and year!");
                    } else {
                        condition = false;
                    }
                } catch (InputMismatchException e) {
                    System.err.printf("\nInput error!\nExpected a number.\n");
                    input.nextLine();
                }
            } while (condition);

            // creating a string of starting date
            StartDate = String.format("%02d/%02d/%d", day, month, year);
            System.out.println("\nStarting date: " + StartDate);

            reservYear = year;// reservation year (of starting date) for the reservation code creation

            // reading the ending year, month, day wiyh all checks
            condition = true;
            do {
                try {
                    System.out.print("\nGive the ending year: ");
                    year = input.nextInt();
                    if (year < 2022) {
                        System.out.println("\nYou can't give a year of the past!");
                    } else if (year > 9999) {
                        System.out.println("\nWe dont support this year date.");
                    } else {
                        condition = false;
                    }
                } catch (InputMismatchException e) {
                    System.err.printf("\nInput error!\nExpected a number.\n");
                    input.nextLine();
                }
            } while (condition);

            condition = true;
            do {
                try {
                    System.out.print("\nGive the number of the ending month: ");
                    month = input.nextInt();
                    if (month <= 0 || month > 12) {
                        System.out.println("\nMonth must be from 1-12!");
                    } else {
                        condition = false;
                    }
                } catch (InputMismatchException e) {
                    System.err.printf("\nInput error!\nExpected a number.\n");
                    input.nextLine();
                }
            } while (condition);

            condition = true;
            do {
                try {
                    System.out.print("\nGive the number of the ending day: ");
                    day = input.nextInt();
                    if (day <= 0 || (day > daysPerMonth[month] && !(month == 2 && day == 29))) {
                        System.out.println("\nThis day is out of range for the specific month and year!");
                    } else if (month == 2 && day == 29 && !(year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))) {
                        System.out.println("\nThis day is out of range for the specific month and year!");
                    } else {
                        condition = false;
                    }
                } catch (InputMismatchException e) {
                    System.err.printf("\nInput error!\nExpected a number.\n");
                    input.nextLine();
                }
            } while (condition);

            // creating a string of ending date
            EndDate = String.format("%02d/%02d/%d", day, month, year);
            System.out.println("\nEnding date: " + EndDate);

            // converting the starting date and ending date strings to a local date with the
            // format df
            start = LocalDate.parse(StartDate, df);
            end = LocalDate.parse(EndDate, df);

            // counting the days duration of the reservation
            daysDuration = 1 + ChronoUnit.DAYS.between(start, end);

            // checking if the 2 dates are after now, ending date is after starting date and
            // days duration aren't more than 15
            if (end.isAfter(start)) {
                if (start.isAfter(now)) {
                    if (daysDuration <= 15) {
                        valid = true;
                    } else {
                        System.out.println("\nThe reservation shoulden't be more than 15 days.");
                    }
                } else {
                    System.out.println("\nStarting date should be a future date.");
                }
            } else {
                System.out.println("\nEnding date should be after starting date.");
            }

        } while (valid == false);

        input.close();
    }

    public int getReservYear() {
        return reservYear;
    }

    public LocalDate getStart() {
        return start;
    }

    public LocalDate getEnd() {
        return end;
    }

    public long getDaysDuration() {
        return daysDuration;
    }

    public String getStartDate() {
        return StartDate;
    }

    public String getEndDate() {
        return EndDate;
    }
}