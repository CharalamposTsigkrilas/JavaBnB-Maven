package javabnb;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Apartment extends House {
    private int floor;
    private String elevator;
    private String balcony;

    public Apartment() {
        super();
    }

    public Apartment(int floor, String elevator, String balcony, String municipality,
            String address, String AFM, int peopleCapacity, int bedrooms, String Internet,
            String TV, String kitchen, String parking, String view, double MetroStation,
            double dailyCost, float comfortLevel, String uniqueIDnumber, String type,
            String booked, long totalRentalTime) {

        super(municipality, address, AFM, peopleCapacity, bedrooms, Internet, TV,
                kitchen, parking, view, MetroStation, dailyCost, comfortLevel,
                uniqueIDnumber, type, booked, totalRentalTime);

        this.floor = floor;
        this.elevator = elevator;
        this.balcony = balcony;
    }

    public void apartmentExtras() {

        Scanner input = new Scanner(System.in);

        // reading all variables with validation check

        boolean condition = true;
        do {
            try {
                System.out.println("\nIn which floor is the apartment?");
                System.out.println(
                        "If it is on the ground floor type zero, or a negative number if it's under the ground.");
                System.out.print("Type a number: ");
                floor = input.nextInt();
                condition = false;
            } catch (InputMismatchException e) {
                System.err.printf("\nInput error!\nExpected a number.\n");
                input.nextLine();
            }
        } while (condition);
        input.nextLine();

        condition = true;
        do {
            System.out.println("\nDoes it has elevator?");
            System.out.print("Type 'yes' or 'no': ");
            elevator = input.nextLine();
            if (elevator.equals("yes") || elevator.equals("no")) {
                condition = false;
            } else {
                System.out.printf("\nInput error!\nExpected the word 'yes' or the word 'no'.\n");
            }
        } while (condition);

        condition = true;
        do {
            System.out.println("\nDoes it has balcony?");
            System.out.print("Type 'yes' or 'no': ");
            balcony = input.nextLine();
            if (balcony.equals("yes") || balcony.equals("no")) {
                condition = false;
            } else {
                System.out.printf("\nInput error!\nExpected the word 'yes' or the word 'no'.\n");
            }
        } while (condition);

        input.close();
    }

    public int getFloor() {
        return floor;
    }

    public String getElevator() {
        return elevator;
    }

    public String getBalcony() {
        return balcony;
    }

    @Override
    public String getBooked() {
        return super.getBooked();
    }

    @Override
    public String getType() {
        return super.getType();
    }

    @Override
    public String getUniqueIDnumber() {
        return super.getUniqueIDnumber();
    }

    @Override
    public float getComfortLevel() {
        return super.getComfortLevel();
    }

    @Override
    public double getDailyCost() {
        return super.getDailyCost();
    }

    @Override
    public double getMetroStation() {
        return super.getMetroStation();
    }

    @Override
    public String getView() {
        return super.getView();
    }

    @Override
    public String getParking() {
        return super.getParking();
    }

    @Override
    public String getKitchen() {
        return super.getKitchen();
    }

    @Override
    public String getTV() {
        return super.getTV();
    }

    @Override
    public String getInternet() {
        return super.getInternet();
    }

    @Override
    public int getBedrooms() {
        return super.getBedrooms();
    }

    @Override
    public int getPeopleCapacity() {
        return super.getPeopleCapacity();
    }

    @Override
    public String getAFM() {
        return super.getAFM();
    }

    @Override
    public String getAddress() {
        return super.getAddress();
    }

    @Override
    public String getMunicipality() {
        return super.getMunicipality();
    }

    @Override
    public void setUniqueIDnumber(int fourDigit) {
        super.setUniqueIDnumber(fourDigit);
    }

    @Override
    public void registrationData(String AFM, String address) {
        super.registrationData(AFM, address);
    }

    @Override
    public void setBooked(String booked) {
        super.setBooked(booked);
    }

    @Override
    public void setType(String type) {
        super.setType(type);
    }
}