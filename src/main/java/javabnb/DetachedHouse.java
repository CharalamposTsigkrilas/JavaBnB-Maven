package javabnb;

import java.util.InputMismatchException;
import java.util.Scanner;

public class DetachedHouse extends House{
    private String garden;
    private float gardenPrice;
    private float gardenSize;
    private String swimmingPool;
    private float swimmingPoolPrice;
    private float swimmingPoolSize;
    private String barbeque;

    public DetachedHouse() {
        super();
    }

    public DetachedHouse(String garden, float gardenPrice, float gardenSize,
            String swimmingPool, float swimmingPoolPrice, float swimmingPoolSize,
            String barbeque, String municipality, String address, String AFM, 
            int peopleCapacity, int bedrooms, String Internet, String TV,
            String kitchen, String parking, String view, double MetroStation, 
            double dailyCost, float comfortLevel, String uniqueIDnumber, 
            String type, String booked, long totalRentalTime) {
        
        super(municipality, address, AFM, peopleCapacity, bedrooms, Internet, TV,
                kitchen, parking, view, MetroStation, dailyCost, comfortLevel, 
                uniqueIDnumber, type, booked, totalRentalTime);
        
        this.garden = garden;
        this.gardenPrice = gardenPrice;
        this.gardenSize = gardenSize;
        this.swimmingPool = swimmingPool;
        this.swimmingPoolPrice = swimmingPoolPrice;
        this.swimmingPoolSize = swimmingPoolSize;
        this.barbeque = barbeque;
    }

    public void detachedHouseExtras(){
            
        Scanner input=new Scanner(System.in);    
            
            //reading all variables with validation check
            
            boolean condition=true;
            do{
                System.out.println("\nDoes it has garden?");
                System.out.print("Type 'yes' or 'no': ");
                garden= input.nextLine();
                if(garden.equals("yes") || garden.equals("no")){
                condition=false;   
                }else{
                    System.out.printf("\nInput error!\nExpected the word 'yes' or the word 'no'.\n");
                }
            }while(condition);
            
            if(garden.equals("yes")){
                
                condition=true;
                do{
                    try{
                        System.out.println("\nWhat is the price of the garden?");
                        System.out.print("Give price (in euros): ");
                        this.gardenPrice = input.nextFloat();               
                        if(this.gardenPrice<0){
                            System.out.printf("\nGarden price can't be negative!\n");
                        }else{
                            condition=false;
                        }
                    }
                    catch(InputMismatchException e){
                        System.err.printf("\nInput error!\nExpected a number.\n");
                        input.nextLine();
                    }
                }while(condition);
                
                condition=true;
                do{
                    try{
                        System.out.println("\nWhat is the size of the garden?");
                        System.out.print("Give size (in km^2): ");
                        this.gardenSize = input.nextFloat();               
                        if(this.gardenSize<=0){
                            System.out.printf("\nGarden size should be more than zero km^2!\n");
                        }else{
                            condition=false;
                        }
                    }
                    catch(InputMismatchException e){
                        System.err.printf("\nInput error!\nExpected a number.\n");
                        input.nextLine();
                    }
                }while(condition);
                input.nextLine();
            }
            
            condition=true;
            do{
                System.out.println("\nDoes it has swimmingPool?");
                System.out.print("Type 'yes' or 'no': ");
                swimmingPool= input.nextLine();
                if(swimmingPool.equals("yes") || swimmingPool.equals("no")){
                    condition=false;   
                }else{
                    System.out.printf("\nInput error!\nExpected the word 'yes' or the word 'no'.\n");
                }
            }while(condition);
            
            if(swimmingPool.equals("yes")){
                
                condition=true;
                do{
                    try{
                        System.out.println("\nWhat is the price of the swimming pool?");
                        System.out.print("Give price (in euros): ");
                        this.swimmingPoolPrice = input.nextFloat();               
                        if(this.swimmingPoolPrice<0){
                            System.out.printf("\nswimming pool price can't be negative!\n");
                        }else{
                            condition=false;
                        }
                    }
                    catch(InputMismatchException e){
                        System.err.printf("\nInput error!\nExpected a number.\n");
                        input.nextLine();
                    }
                }while(condition);
                
                condition=true;
                do{
                    try{
                        System.out.println("\nWhat is the size of the swimming pool?");
                        System.out.print("Give size (in km^2): ");
                        this.swimmingPoolSize = input.nextFloat();               
                        if(this.swimmingPoolSize<=0){
                            System.out.printf("\nswimming pool size should be more than zero km^2!\n");
                        }else{
                            condition=false;
                        }
                    }
                    catch(InputMismatchException e){
                        System.err.printf("\nInput error!\nExpected a number.\n");
                        input.nextLine();
                    }
                }while(condition);
                input.nextLine();
            }
            
            condition=true;
            do{
                System.out.println("\nDoes it has barbeque?");
                System.out.print("Type 'yes' or 'no': ");
                barbeque = input.nextLine();
                if(barbeque.equals("yes") || barbeque.equals("no")){
                condition=false;   
                }else{
                    System.out.printf("\nInput error!\nExpected the word 'yes' or the word 'no'.\n");
                }
            }while(condition);
    }

    public String getGarden() {
        return garden;
    }

    public float getGardenPrice() {
        return gardenPrice;
    }

    public float getGardenSize() {
        return gardenSize;
    }

    public String getSwimmingPool() {
        return swimmingPool;
    }

    public float getSwimmingPoolPrice() {
        return swimmingPoolPrice;
    }

    public float getSwimmingPoolSize() {
        return swimmingPoolSize;
    }

    public String getBarbeque() {
        return barbeque;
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
    public void registrationData(String AFM, String address) {
        super.registrationData(AFM, address);
    }

    @Override
    public void setUniqueIDnumber(int fourDigit) {
        super.setUniqueIDnumber(fourDigit); 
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