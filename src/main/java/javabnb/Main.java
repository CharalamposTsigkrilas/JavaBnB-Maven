package javabnb;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main {    

    // Blah blah
    public static void main(String[] args) {        
        
        Scanner input=new Scanner(System.in);

        ArrayList<House> houseList = new ArrayList<>();
        ArrayList<Users> userList = new ArrayList<>();
        ArrayList<Reservations> reservationList = new ArrayList<>();

        int choice;
        int peopleCapacity=0;
        int maxCodeForTheMunicipality;
        int maxCodeForTheYear;
        int fourDigit;
        int fiveDigit;
        double charge;
        double totalCost;
        String AFM;
        String municipality;
        String email;
        String changeOrCanel;
        String UID;
        String URC;
        String OT;
        String OneOrAll;
        boolean condition;
        boolean alreadyThere;
        boolean hasHouse;                

        System.out.print("Welcome to JavaBnB!\n\n"); 

        //do-while loop will be executed as long as choice is not 5
        do{ 
            //taking the local date of the system
            LocalDate now = LocalDate.now();
            
            //every time the choice loop is starting we check if any house reservation has been passed
            //if it has, we remove this reservation in order to make the house free
            for(Reservations r: reservationList){
                if(now.isAfter(r.getEnd())){
                    for(House h: houseList){
                        if((h.getUniqueIDnumber()).equals(r.getUniqueIDnumber())){
                            h.setBooked("free");
                            break;
                        }
                    }
                    reservationList.remove(r);
                }
            }
            do{
                //if user types characters instead of numbers an exception happens with the try-catch
                try{
                    System.out.println("\nWhat would you like to do?");
                    System.out.printf("%s%n%s%n%s%n%s%n%s%n","1. Property registration","2. Create a reservation","3. Reservation change/cancel","4. Display reports","5. Exit");
                    System.out.print("\nType a number from 1 to 5: ");
                    choice = input.nextInt();
                    break;
                }
                catch(InputMismatchException e){
                    System.err.printf("\nInput error!\nExpected a number.\n");
                    input.nextLine();
                }
            }while(true);            
            input.nextLine();
            
            //for options 1-4 program will do the right process and will call the specific class for the option that user wants
            switch (choice){
                
                case 1:                    
                    System.out.printf("\nYou chose Property registration.\n");
                    //new owner object is been created and enters data 
                    Owners owner=new Owners();
                    
                    //entering the AFM. User is owner
                    owner.setAFM();
                    owner.setWhatUser("owner");
                    
                    //searching if the owner is already in platform
                    //if yes, we set his/her data from the first time
                    alreadyThere = false;        
                    for(Users us: userList){
                        if(us.getAFM().equals(owner.getAFM()) && us.getWhatUser().equals("owner")){
                            alreadyThere = true;
                            System.out.println("\nOwner is already in platform.");
                            owner.setAddress(((Owners)us).getAddress());
                            owner.setName(((Owners)us).getName());
                            owner.setIDnumber(((Owners)us).getIDnumber());                            
                            break;
                        }
                    }
                    
                    //if no, he/she enters data for first time
                    if(alreadyThere == false){
                        System.out.println("\nNew owner.");
                        owner.dataForNewUser();
                        System.out.print("\nGive the address of house: ");            
                        String address= input.nextLine();
                        owner.setAddress(address);
                    }
                    //adding owner to the arrayList of users
                    userList.add(owner);
                    
                    //asking the type of the house in order to know which subclass we should use
                    condition=true;
                    String type;
                    
                    //checking if the user gives detached house or apartment
                    do{
                        System.out.println("\nWhat type is the house?");
                        System.out.print("Type 'detached house' or 'apartment': ");            
                        type= input.nextLine();
                        if(type.equals("detached house") || type.equals("apartment")){
                            condition=false;   
                        }else{
                            System.out.printf("\nInput error!\nExpected the words 'detached house' or the word 'apartment'.\n");
                        }
                    }while(condition);  
                    
                    
                    if(type.equals("detached house")){

                        DetachedHouse DHs = new DetachedHouse();
                        
                        //register data for the house with owner's AFM and the address he/she gave
                        DHs.registrationData(owner.getAFM(), owner.getAddress());
                        DHs.detachedHouseExtras();
                        
                        //searching the biggest 4digit for the municipality in order to create the Unique ID number
                        maxCodeForTheMunicipality=-1;
                            for(House h: houseList){
                                if(DHs.getMunicipality().equals(h.getMunicipality())){
                                    fourDigit=Integer.parseInt(h.getUniqueIDnumber().substring(3));
                                    if(fourDigit>maxCodeForTheMunicipality){
                                        maxCodeForTheMunicipality=fourDigit;
                                    }
                                }
                            }
                        
                        DHs.setUniqueIDnumber(maxCodeForTheMunicipality+1);
                        DHs.setBooked("free");
                        DHs.setType(type);
                        DHs.setTotalRentalTime(0);
                        houseList.add(DHs);
                        System.out.println("\nOwner Unique ID number: "+DHs.getUniqueIDnumber());
                        
                        
                    }else{

                        Apartment APs = new Apartment();
                        
                        //register data for the house with owner's AFM and the address he/she gave
                        APs.registrationData(owner.getAFM(), owner.getAddress());
                        APs.apartmentExtras();
                        
                        //searching the biggest 4digit for the municipality in order to create the Unique ID number
                        maxCodeForTheMunicipality=-1;
                            for(House h: houseList){
                                if(APs.getMunicipality().equals(h.getMunicipality())){
                                    fourDigit=Integer.parseInt(h.getUniqueIDnumber().substring(3));
                                    if(fourDigit>maxCodeForTheMunicipality){
                                        maxCodeForTheMunicipality=fourDigit;
                                    }
                                }
                            }
                        
                        APs.setUniqueIDnumber(maxCodeForTheMunicipality+1);
                        APs.setBooked("free");
                        APs.setType(type);
                        APs.setTotalRentalTime(0);
                        houseList.add(APs);
                        System.out.println("\nOwner Unique ID number: "+APs.getUniqueIDnumber());    
                        }                                        
                        
                    System.out.println("Owner's AFM: "+owner.getAFM());                    
                    System.out.println("Owner's name and surname: "+owner.getName()+"\n");
                    
                    break;  
                    
                case 2:
                    
                    System.out.printf("\nYou chose to Create a reservation.\n");
                    Tenants tenant=new Tenants();
                    
                    //entering the AFM. User is owner
                    tenant.setAFM();
                    tenant.setWhatUser("tenant");
                    
                    //searching if the tenant is already in platform
                    //if yes, we set his/her data from the first time
                    alreadyThere = false;        
                    for(Users us: userList){
                        if(us.getAFM().equals(tenant.getAFM()) && us.getWhatUser().equals("tenant")){
                            alreadyThere = true;
                            System.out.println("\nTenant is already in platform.");
                            tenant.setName(((Tenants)us).getName());
                            tenant.setIDnumber(((Tenants)us).getIDnumber());
                            tenant.setEmail(((Tenants)us).getEmail());                            
                            break;
                        }
                    }
                    //if no, he/she enters data for first time
                    if(alreadyThere == false){
                        System.out.println("\nNew tenant.");
                        tenant.dataForNewUser();                        
                        condition=true;
                        do{
                            System.out.print("\nGive your email: ");            
                            email = input.nextLine();
                            if(email.matches("^[\\w-\\.+]*[\\w-_\\.]\\@([\\w]+\\.)+[\\w]+[\\w]$")){
                                condition=false;
                            }else{
                                System.out.println("\nThe email should have a form like this: xxxxx@yyyy.zzz .");
                            }
                        }while(condition);
                        tenant.setEmail(email);
                    }
                    userList.add(tenant);

                    //asking for the number of people and municipality that tenant wants for the house(with checks)
                    condition=true;
                    do{
                        try{
                            System.out.println("\nHow many people will inhabit in the house?");
                            System.out.print("Give number of people : ");                
                            peopleCapacity = input.nextInt();               
                            if(peopleCapacity<=0){
                                System.out.printf("\nAt least one people should inhabit.\n");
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
                    
                    condition=true;
                    do{
                        boolean hasDigit=false; 
                        System.out.print("\nGive the municipality you want to inhabit: ");
                        municipality=input.nextLine();
                        for (char c : municipality.toCharArray()) {
                            if (Character.isDigit(c)) {
                                System.err.println("\nMunicipality mustn't contain numbers.");
                                hasDigit=true;
                                break;                          
                            }
                        }
                        if(hasDigit==false){
                            condition=false;    
                        }
                    }while(condition);

                    DateCheck dc=new DateCheck();
                    dc.dateInputs();
                    
                    //searching and printing all the available houses
                    hasHouse = false;
                    for(House h: houseList){
                        if((peopleCapacity <= h.getPeopleCapacity()) && municipality.equals(h.getMunicipality())
                                && (h.getBooked().equals("free"))){
                            
                            if(h.getAFM().equals(tenant.getAFM())){
                                continue;
                            }
                            hasHouse = true;                            
                            System.out.println("\nDaily accomondation cost(euros): "+h.getDailyCost());
                            System.out.println("Unique ID number: "+h.getUniqueIDnumber());
                        }
                    }
                    
                    
                    if(hasHouse == false){
                        System.out.println("\nNo houses where found.");
                        System.out.println("\nNo reservations happened.");
                         
                    }else{
                        //if at least one house has been found then we ask the tenant, 
                        //to give the Unique ID number of the house that he/she would like to rent
                        condition=true;
                        do{
                            System.out.print("\nType the Unique ID number of the house that you would like to rent: ");
                            UID=input.nextLine();
                            
                            //searching the houseList and if the Unique ID number is found we make a new reservation
                            for(House h: houseList){
                                if((peopleCapacity <= h.getPeopleCapacity()) && municipality.equals(h.getMunicipality()) 
                                        && (h.getBooked().equals("free")) && (UID.equals(h.getUniqueIDnumber()))){
                                    
                                    if(h.getAFM().equals(tenant.getAFM())){
                                        continue;
                                    }                            
                                    h.setBooked("booked");
                                    condition=false;
                                    
                                    //new object for reservation with all appropriate data
                                    Reservations reservation=new Reservations(tenant.getAFM(), dc.getStart(), dc.getEnd(), dc.getReservYear(),
                                            municipality, h.getUniqueIDnumber(), dc.getDaysDuration(), dc.getStartDate(), dc.getEndDate());
                                    
                                    //searching the biggest 5digit for the municipality at reservation year in order to create the Unique ID number
                                    maxCodeForTheYear=-1;
                                    for(Reservations r: reservationList){
                                        if(municipality.equals(r.getMunicipality())){
                                            if(dc.getReservYear()==r.getReservYear()){
                                                fiveDigit=Integer.parseInt(r.getReservationCode().substring(8));
                                                if(fiveDigit>maxCodeForTheYear){
                                                    maxCodeForTheYear=fiveDigit;
                                                }
                                            }
                                        }
                                    }
                                    reservation.setReservationCode(maxCodeForTheYear+1);
                                    //setting the total cost and adding the reservation duration to the total rental time
                                    reservation.setTotalCost(h.getDailyCost()*dc.getDaysDuration());
                                    h.setTotalRentalTime(h.getTotalRentalTime()+dc.getDaysDuration());
                                    
                                    System.out.println("\nReservation code: "+reservation.getReservationCode());
                                    System.out.println("Rental intervals: "+dc.getDaysDuration()+" days.");
                                    System.out.printf("Total rent cost: %.2f euros.\n", reservation.getTotalCost());
                                    
                                    //adding the reservation to the arraylist
                                    reservationList.add(reservation);
                                    break;
                                }
                            }
                            if(condition){
                                System.out.println("\nThis Unique ID number was not found.");
                            }
                        //if the Unique ID number is not found, it will ask again  
                        }while(condition);    
                    }
                    break;   
                    
                case 3:
                    
                    System.out.printf("\nYou chose Reservation change/cancel.\n");
                    
                    //asking for what action, the tenant want to do
                    condition=true;
                    do{
                        System.out.println("\nWould you like to change or cancel your reservation?");
                        System.out.print("Type 'change' or 'cancel': ");
                        changeOrCanel= input.nextLine();
                        if(changeOrCanel.equals("change") || changeOrCanel.equals("cancel")){
                            condition=false;   
                        }else{
                            System.out.printf("\nInput error!\nExpected the word 'change' or the word 'cancel'.\n");
                        }
                    }while(condition);
                    
                    //reading the reservation code of the reservation that tenant want to change or cancel
                    System.out.print("\nType the reservation code of the house that you would like to change/cancel reservation: ");
                    URC=input.nextLine();
                    
                    //searching if the reservation code exists
                    condition=true;
                    for(Reservations r: reservationList){
                        if(URC.equals(r.getReservationCode())){
                            condition=false;
                            break;
                        }
                    }
                    
                    //if yes, we start searching again for the reservation in each choice
                    if(condition==false){
                        
                        //if the choice is change we find the house and making the right changes
                        if(changeOrCanel.equals("change")){
                            for(Reservations r: reservationList){
                                if(URC.equals(r.getReservationCode())){
                                    if(1<=ChronoUnit.DAYS.between(now, r.getStart())+1){
                                        
                                        //new object for DateCheck in order to read again the Dates and check them
                                        DateCheck ndc=new DateCheck();
                                        ndc.dateInputs();
                                        
                                        //set all the changes in this reservation
                                        r.setStart(ndc.getStart());
                                        r.setEnd(ndc.getEnd());
                                        r.setReservYear(ndc.getReservYear());
                                        r.setStartDate(ndc.getStartDate());
                                        r.setEndDate(ndc.getEndDate());
                                        
                                        //making the 5digit for the reservation code again
                                        maxCodeForTheYear=-1;
                                        for(House h: houseList){
                                            //switching the total rental time of the house and set the new total cost of this reservation
                                            if((h.getUniqueIDnumber()).equals(r.getUniqueIDnumber())){
                                                r.setTotalCost(ndc.getDaysDuration()*h.getDailyCost());
                                                h.setTotalRentalTime(h.getTotalRentalTime()-r.getDaysDuration());
                                                h.setTotalRentalTime(h.getTotalRentalTime()+ndc.getDaysDuration());
                                            }                                
                                            if((h.getMunicipality()).equals(r.getMunicipality())){
                                                if(ndc.getReservYear()==r.getReservYear()){
                                                    fiveDigit=Integer.parseInt(r.getReservationCode().substring(8));
                                                    if(fiveDigit>maxCodeForTheYear){
                                                        maxCodeForTheYear=fiveDigit;
                                                    }
                                                }
                                            }                                
                                        }
                                        r.setReservationCode(maxCodeForTheYear+1);
                                        r.setDaysDuration(ndc.getDaysDuration());
                                        
                                        System.out.println("\nReservation code: "+r.getReservationCode());
                                        System.out.println("New starting date: "+ndc.getStartDate());
                                        System.out.println("New ending date: "+ndc.getEndDate());
                                        
                                        System.out.println("\nChange completed!");
                                    }else{
                                        //if days before the starting date are less than 1, the change cant be happened
                                        System.out.println("\nChange can't be happened.");
                                    }
                                    break;
                                }
                            }
                            
                        }else{
                           //if the choice is cancel we find this reservation and remove it from the reservation arraylist
                           for(Reservations r: reservationList){
                                if(URC.equals(r.getReservationCode())){                                    
                                    charge=0.1*r.getTotalCost() + r.getTotalCost()/(ChronoUnit.DAYS.between(now, r.getStart())+1);
                                    
                                    for(House h: houseList){
                                        if((h.getUniqueIDnumber()).equals(r.getUniqueIDnumber())){
                                            //also making the right changes at that house
                                            h.setTotalRentalTime((h.getTotalRentalTime())-(r.getDaysDuration()));
                                            h.setBooked("free");
                                        }
                                    }
                                    
                                    System.out.println("\nReservation code: "+r.getReservationCode());
                                    System.out.printf("\nYour charge is %.2f euros.\n",charge);
                                        
                                    reservationList.remove(r);
                                    System.out.println("\nCancel completed!");
                                }
                                break;
                            }                             
                        }
                    }else{
                        System.out.println("\nNo houses where found.");
                        System.out.println("\nNo change/cancel hapened.");
                    }
        
                    break;  
                    
                case 4:
                    
                    System.out.printf("\nYou chose to Display reports.\n");
                     
                   //Asking for owner's AFM and what user he/she is and checking if are valid
                    condition=true;
                    do{
                        System.out.print("\nGive your AFM: ");
                        AFM=input.nextLine();

                        if(AFM.matches("^[0-9]{9}$")){
                            condition=false;                
                        }else{
                            System.out.printf("\nInput error!\nExpected a nine digit number from 000000000 to 999999999.\n");
                        } 
                    }while(condition);
                    
                    condition=true;
                    do{
                        System.out.println("\nAre you an owner or a tenant?");
                        System.out.print("Type 'owner' or 'tenant': ");
                        OT= input.nextLine();            
                        if(OT.equals("owner") || OT.equals("tenant")){
                            condition=false;   
                        }else{
                            System.out.printf("\nInput error!\nExpected the word 'owner' or the word 'tenant'.\n");
                        }
                    }while(condition);
                    
                    
                    if(OT.equals("owner")){
                        //if the user is owner we ask if he/she want to see all the houses or a specific one
                        condition=true;
                        do{
                            System.out.println("\nDo you want to see one specific house or all?");
                            System.out.print("Type 'one' or 'all': ");
                            OneOrAll= input.nextLine();            
                            if(OneOrAll.equals("one") || OneOrAll.equals("all")){
                                condition=false;   
                            }else{
                                System.out.printf("\nInput error!\nExpected the word 'one' or the word 'all'.\n");
                            }
                        }while(condition);
                        
                        if(OneOrAll.equals("one")){
                                //if chose one, asking for Unique ID number of the house
                                System.out.print("\nType the Unique ID number of the house that you would like to see: ");
                                UID=input.nextLine();
                                
                                //searching the house list and if this id is found, all characteristics will be printed
                                condition=true;
                                for(House h: houseList){
                                    if(UID.equals(h.getUniqueIDnumber()) && h.getAFM().equals(AFM)){ 
                                    //one more check for the AFM to confirm that the user is owner
                                                
                                        System.out.println("\nMunicipality: "+h.getMunicipality());
                                        System.out.println("Address: "+h.getAddress());
                                        System.out.println("People capacity: "+h.getPeopleCapacity());
                                        System.out.println("Bedrooms: "+h.getBedrooms());
                                        System.out.println("Internet service: "+h.getInternet());
                                        System.out.println("TV: "+h.getTV());
                                        System.out.println("Kitchen: "+h.getKitchen());
                                        System.out.println("Private Parking: "+h.getParking());
                                        System.out.println("View: "+h.getView());
                                        System.out.printf("Closest Metro station distance: %.3f km\n",h.getMetroStation());
                                        System.out.printf("Daily cost: %.2f euros\n",h.getDailyCost());
                                        System.out.printf("Comfort level: %.1f\n",h.getComfortLevel());
                                        System.out.println("House type: "+h.getType());
                                        
                                        if(h.getType().equals("apartment")){ 
                                            
                                            System.out.println("\nFloor: "+((Apartment)h).getFloor());
                                            System.out.println("Balcony: "+((Apartment)h).getBalcony());
                                            System.out.println("Elevator: "+((Apartment)h).getElevator());
                                            
                                        }else{
                                            
                                            System.out.println("\nGarden: "+((DetachedHouse)h).getGarden());
                                            if((((DetachedHouse)h).getGarden()).equals("yes")){
                                                System.out.printf("Garden size: %.3f kms^2\n",((DetachedHouse)h).getGardenSize());
                                                System.out.printf("Garden price: %.3f euros\n",((DetachedHouse)h).getGardenPrice());
                                            }
                                            
                                            System.out.println("\nSwimming pool: "+((DetachedHouse)h).getSwimmingPool());
                                            if((((DetachedHouse)h).getSwimmingPool()).equals("yes")){
                                                System.out.printf("Swimming pool size: %.3f kms^2\n",((DetachedHouse)h).getSwimmingPoolSize());
                                                System.out.printf("Swimming pool price: %.3f euros\n",((DetachedHouse)h).getSwimmingPoolPrice());
                                            }
                                            
                                            System.out.println("\nBarbeque: "+((DetachedHouse)h).getBarbeque());
                                        }
                                        
                                        System.out.println("\nAvailability: "+h.getBooked());
                                        System.out.println("Total rental time: "+h.getTotalRentalTime()+" days");
                                        System.out.println("Unique ID number: "+h.getUniqueIDnumber());
                                        
                                        condition=false;                                   
                                        break;
                                    }
                                }
                                if(condition){
                                    System.out.println("\nThis Unique ID number was not found.");
                                }

                        }else{
                            //if chose all, all of his/her houses will be printed
                            hasHouse=false;
                            for(House h: houseList){
                                    if(h.getAFM().equals(AFM)){
                                        hasHouse=true;
                                        System.out.println("\nMunicipality: "+h.getMunicipality());
                                        System.out.println("Address: "+h.getAddress());
                                        System.out.println("People capacity: "+h.getPeopleCapacity());
                                        System.out.println("Bedrooms: "+h.getBedrooms());
                                        System.out.println("Internet service: "+h.getInternet());
                                        System.out.println("TV: "+h.getTV());
                                        System.out.println("Kitchen: "+h.getKitchen());
                                        System.out.println("Private Parking: "+h.getParking());
                                        System.out.println("View: "+h.getView());
                                        System.out.printf("Closest Metro station distance: %.3f km\n",h.getMetroStation());
                                        System.out.printf("Daily cost: %.2f euros\n",h.getDailyCost());
                                        System.out.printf("Comfort level: %.1f\n",h.getComfortLevel());
                                        System.out.println("House type: "+h.getType());
                                        
                                        if(h.getType().equals("apartment")){ 
                                            
                                            System.out.println("\nFloor: "+((Apartment)h).getFloor());
                                            System.out.println("Balcony: "+((Apartment)h).getBalcony());
                                            System.out.println("Elevator: "+((Apartment)h).getElevator());
                                            
                                        }else{
                                            
                                            System.out.println("\nGarden: "+((DetachedHouse)h).getGarden());
                                            if((((DetachedHouse)h).getGarden()).equals("yes")){
                                                System.out.printf("Garden size: %.3f kms^2\n",((DetachedHouse)h).getGardenSize());
                                                System.out.printf("Garden price: %.3f euros\n",((DetachedHouse)h).getGardenPrice());
                                            }
                                            
                                            System.out.println("\nSwimming pool: "+((DetachedHouse)h).getSwimmingPool());
                                            if((((DetachedHouse)h).getSwimmingPool()).equals("yes")){
                                                System.out.printf("Swimming pool size: %.3f kms^2\n",((DetachedHouse)h).getSwimmingPoolSize());
                                                System.out.printf("Swimming pool price: %.3f euros\n",((DetachedHouse)h).getSwimmingPoolPrice());
                                            }
                                            
                                            System.out.println("\nBarbeque: "+((DetachedHouse)h).getBarbeque());
                                        }
                                        
                                        System.out.println("\nAvailability: "+h.getBooked());
                                        System.out.println("Total rental time: "+h.getTotalRentalTime()+" days");
                                        System.out.println("Unique ID number: "+h.getUniqueIDnumber());
                                    }        
                            }
                            if(hasHouse==false){
                                System.out.println("\nNo houses where found.");
                            }
                        }
                        
                    }else{
                        //if the user is tenant we search all of his/her reservations(if he/she has any)
                        hasHouse=false;
                        totalCost=0;
                        for(Reservations r: reservationList){
                            if(AFM.equals(r.getAFM())){
                                hasHouse=true;
                                //adding the total cost of reservations for this owner ant printing all the reservation details
                                totalCost+=r.getTotalCost();
                                System.out.println("\nStarting date: "+r.getStartDate());
                                System.out.println("Ending date: "+r.getEndDate());
                                System.out.println("Days duration: "+(r.getDaysDuration()+1)+" days");
                                System.out.printf("Total cost: %.2f euros\n", r.getTotalCost());
                                System.out.println("Reservation code: "+r.getReservationCode());
                            }
                        }
                        
                        if(hasHouse==false){
                            System.out.println("\nNo houses where found.");
                        }else{
                            System.out.printf("\nTotal cost of all reservations: %.2f euros\n", totalCost);
                        }
                    }
                    
                    break; 
                    
                default:
                    
                    //if the user gives any number except from 1 to 5, an error will be printed
                    if(choice!=5){
                        System.out.println("\nInput error!\nExpected a number from 1 to 5.\n");  //if input is not 1-5, will ask again for input                    
                    }
                    break;                    
            }            
        }while(choice!=5);
        //if choice is 5 the program finishes
        System.out.println("\nThe process has finished successfully.\n");
    }   
}