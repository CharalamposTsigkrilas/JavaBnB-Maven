package javabnb;

import java.util.InputMismatchException;
import java.util.Scanner;

public class House {

    private String municipality;
    private String address;
    private String AFM;
    private int peopleCapacity;
    private int bedrooms;
    private String Internet;
    private String TV;
    private String kitchen;
    private String parking;
    private String view;
    private double MetroStation;
    private double dailyCost;
    private float comfortLevel;
    private String uniqueIDnumber;
    private String type; // House type (detached house or apartment)
    private String booked;
    private long totalRentalTime;

    public House() {
    }

    public House(String municipality, String address, String AFM, int peopleCapacity,
            int bedrooms, String Internet, String TV, String kitchen, String parking,
            String view, double MetroStation, double dailyCost, float comfortLevel,
            String uniqueIDnumber, String type, String booked, long totalRentalTime) {

        this.municipality = municipality;
        this.address = address;
        this.AFM = AFM;
        this.peopleCapacity = peopleCapacity;
        this.bedrooms = bedrooms;
        this.Internet = Internet;
        this.TV = TV;
        this.kitchen = kitchen;
        this.parking = parking;
        this.view = view;
        this.MetroStation = MetroStation;
        this.dailyCost = dailyCost;
        this.comfortLevel = comfortLevel;
        this.uniqueIDnumber = uniqueIDnumber;
        this.type = type;
        this.booked = booked;
        this.totalRentalTime = totalRentalTime;
    }

    public void registrationData(String AFM, String address) {
        Scanner input = new Scanner(System.in);

        boolean condition = true;
        do {
            boolean hasDigit = false;
            System.out.print("\nGive municipality: ");
            municipality = input.nextLine();
            for (char c : municipality.toCharArray()) {
                if (Character.isDigit(c)) {
                    System.out.println("\nMunicipality mustn't contain numbers.");
                    hasDigit = true;
                    break;
                }
            }
            if (hasDigit == false) {
                condition = false;
            }
        } while (condition);

        this.address = address;

        this.AFM = AFM;

        condition = true;
        do {
            try {
                System.out.print("\nGive people capacity: ");
                peopleCapacity = input.nextInt();
                if (peopleCapacity <= 0) {
                    System.out.printf("\nHouse should fit at least one people.\n");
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
                System.out.print("\nGive number of bedrooms: ");
                bedrooms = input.nextInt();
                if (bedrooms <= 0) {
                    System.out.printf("\nHouse should have at least one bedroom.\n");
                } else {
                    condition = false;
                }
            } catch (InputMismatchException e) {
                System.err.printf("\nInput error!\nExpected a number.\n");
                input.nextLine();
            }
        } while (condition);
        input.nextLine();

        System.out.println("\nWhat service of Internet does it has?");
        System.out.print("Type the name of the service: ");
        Internet = input.nextLine();

        condition = true;
        do {
            System.out.println("\nDoes it has TV?");
            System.out.print("Type 'yes' or 'no': ");
            TV = input.nextLine();
            if (TV.equals("yes") || TV.equals("no")) {
                condition = false;
            } else {
                System.out.printf("\nInput error!\nExpected the word 'yes' or the word 'no'.\n");
            }
        } while (condition);

        condition = true;
        do {
            System.out.println("\nDoes it has kitchen?");
            System.out.print("Type 'yes' or 'no': ");
            kitchen = input.nextLine();
            if (kitchen.equals("yes") || kitchen.equals("no")) {
                condition = false;
            } else {
                System.out.printf("\nInput error!\nExpected the word 'yes' or the word 'no'.\n");
            }
        } while (condition);

        condition = true;
        do {
            System.out.println("\nDoes it has private parking?");
            System.out.print("Type 'yes' or 'no': ");
            parking = input.nextLine();
            if (parking.equals("yes") || parking.equals("no")) {
                condition = false;
            } else {
                System.out.printf("\nInput error!\nExpected the word 'yes' or the word 'no'.\n");
            }
        } while (condition);

        condition = true;
        do {
            System.out.println("\nWhat view does it has?");
            System.out.print("Type 'road', 'mountain' or 'sea': ");
            view = input.nextLine();
            if (view.equals("road") || view.equals("mountain") || view.equals("sea")) {
                condition = false;
            } else {
                System.out.printf("\nInput error!\nExpected one of the words: 'road','mountain' or 'sea'.\n");
            }
        } while (condition);

        condition = true;
        do {
            try {
                System.out.println("\nHow far is the closest Metro Station?");
                System.out.print("Type distance (in km): ");
                MetroStation = input.nextDouble();
                if (MetroStation < 0) {
                    System.out.printf("\nKm distance can't be negative!\n");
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
                System.out.println("\nHow much money is the daily accommondation cost?");
                System.out.print("Type cost (in euros): ");
                dailyCost = input.nextDouble();
                if (dailyCost <= 0) {
                    System.out.printf("\nCost can't be a negative amount neither zero!\n");
                } else {
                    condition = false;
                }
            } catch (InputMismatchException e) {
                System.err.printf("\nInput error!\nExpected a number.\n");
                input.nextLine();
            }
        } while (condition);

        comfortLevel = (float) peopleCapacity / bedrooms;

        input.nextLine();
        input.close();
    }

    public void setUniqueIDnumber(int fourDigit) {
        uniqueIDnumber = municipality.substring(0, 2) + "-" + String.format("%04d", fourDigit);
    }

    public String getMunicipality() {
        return municipality;
    }

    public String getAddress() {
        return address;
    }

    public String getAFM() {
        return AFM;
    }

    public int getPeopleCapacity() {
        return peopleCapacity;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public String getInternet() {
        return Internet;
    }

    public String getTV() {
        return TV;
    }

    public String getKitchen() {
        return kitchen;
    }

    public String getParking() {
        return parking;
    }

    public String getView() {
        return view;
    }

    public double getMetroStation() {
        return MetroStation;
    }

    public double getDailyCost() {
        return dailyCost;
    }

    public float getComfortLevel() {
        return comfortLevel;
    }

    public String getUniqueIDnumber() {
        return uniqueIDnumber;
    }

    public String getType() {
        return type;
    }

    public String getBooked() {
        return booked;
    }

    public void setBooked(String booked) {
        this.booked = booked;
    }

    public void setType(String type) {
        this.type = type;
    }

    public long getTotalRentalTime() {
        return totalRentalTime;
    }

    public void setTotalRentalTime(long totalRentalTime) {
        this.totalRentalTime = totalRentalTime;
    }
}