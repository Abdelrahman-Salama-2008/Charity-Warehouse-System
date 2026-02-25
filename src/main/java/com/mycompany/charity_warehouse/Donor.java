package com.mycompany.charity_warehouse;


public class Donor {
    private String donorID;
    private int donationCount = 0;
    private int age = 0;
    private String Eligibility;
    private String isVIP = "Regular Donor";
    
    //constructor
    public Donor(String donorID, int age)
    {
        if(age >= 0){
            this.age = age;
        }
        
        if(donorID != null && !donorID.trim().isEmpty())
            this.donorID = donorID;
        else
            this.donorID = "unknown";
        
        checkAge();
         
    }
    
    
    public void donation(int items){ 
        if(items >0) // traking how many items donated
            donationCount += items;
        
        checkVIP();
    }
    
    private void checkAge(){
        if(age >= 12) //condition 1 (age verification) checks if the donor's age is greater than or equal to 12 and setting the Eligibility to eligible or Ineligible
        {
            Eligibility = "Eligible Donor";
        }
        else{
            Eligibility = "Ineligible Donor";
        }
            
    }
    
    private void checkVIP()// condition 2 (VIP Eligibility) it check if the donationCount is greater than 5 if yes then the donor is vip else the donor is a regular
    {
        if(donationCount > 5)
            isVIP = "VIP Donor";
    }
    
    //getters
    
    public String getDonorID(){
        return donorID;
    }
    
    public String getEligibility(){
        return Eligibility;
    }
    
    public String getIsVIP(){
        return isVIP;
    }
    
    public int getAge(){
        return age;
    }
    
    public int getDonationCount(){
        return donationCount;
    }
    
    //setters
    
    public void setAge(int age){
        if(age >= 12)
            this.age = age;
    }
    
    public void setDonorID(String donorID){
        if(donorID != null && !donorID.trim().isEmpty())
            this.donorID = donorID;
    }
}
