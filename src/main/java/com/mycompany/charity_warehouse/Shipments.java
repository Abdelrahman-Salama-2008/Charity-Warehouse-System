package com.mycompany.charity_warehouse;


public class Shipments {
    private String category;
    private int requestAmount;
    private String city;
    private String status;
    private String method;
    
    
    //constructor
    
    public Shipments(String category, int requestAmount, String city){
        this.category = category;
        this.requestAmount = requestAmount;
        this.city = city;
        status = "pending";
    }
    
    
    public boolean checkStock(int current)//condition 1: returns true if there are enough stock and false if not
    {
                if(requestAmount <= current)
                {
                    System.out.println("success");
                    return true;
                }
                else
                {
                    System.out.println("not enough stocks");
                    return false;
                }
    }
    
    
    public void checkLocation()//condition 2: check if the city is jeddah or not and update method based on that
    {
        if (city.equalsIgnoreCase("Jeddah"))
            method = "Delivery";
        else
            method = "Pickup";
    }
    
    public boolean processOrder(int current){ //checks the stock and then checks the location and will give true or false
        if(checkStock(current)){
            checkLocation();
            status = "order placed";
            return true;
        }else
        {
            status = "rejected";
            return false;
        }
    }
    
    //getters
    
    public String getStatus(){
        return status;
    }
    
    public String getMethod(){
        return method;
    }
    
    public String getCategory(){
        return category;
    }
    
    public int getRequestAmount(){
        return requestAmount;
    }
    public String getCity(){
        return city;
    }
    
}