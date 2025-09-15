package javabnb;

import java.util.Scanner;

public class Users {
    private String AFM;
    private String name;    
    private String IDnumber;
    private String whatUser;

    public Users() {
    }
    
    Scanner input = new Scanner(System.in);

    public void dataForNewUser(){
        boolean condition=true;
        //checking that name doesn't contain numbers
        do{
            boolean hasDigit=false;
            System.out.print("\nGive your Name and Surname: ");
            name=input.nextLine();
           
            for (char c : name.toCharArray()) {
                if (Character.isDigit(c)) {
                    System.out.println("\nName and Surname mustn't contain numbers");
                    hasDigit=true;                       
                    break;                          
                }
            }
            if(hasDigit==false){
                condition=false;    
            }                                
        }while(condition);
        
            condition=true;
            do{            
                System.out.print("\nGive ID Number: ");
                IDnumber=input.nextLine();
                    
                if(IDnumber.matches("^[A-Z]{2}[0-9]{6}$")){
                    condition=false;
                }else{
                    System.out.printf("\nInput error!\nExpected an ID number from AA000000 to ZZ999999.\n");
                }
            }while(condition);
            
    }

    public String getAFM() {
        return AFM;
    }
    
    public void setAFM() {
        
        boolean condition=true;       
        //Asking for owner's AFM and checking if is valid
        do{
            System.out.print("\nGive your AFM: ");
            AFM=input.nextLine();

            if(AFM.matches("^[0-9]{9}$")){
                condition=false;                
            }else{
                System.out.printf("\nInput error!\nExpected a nine digit number from 000000000 to 999999999.\n");
            } 
        }while(condition);
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIDnumber() {
        return IDnumber;
    }

    public void setIDnumber(String IDnumber) {
        this.IDnumber = IDnumber;
    }

    public String getWhatUser() {
        return whatUser;
    }

    public void setWhatUser(String whatUser) {
        this.whatUser = whatUser;
    }   
}