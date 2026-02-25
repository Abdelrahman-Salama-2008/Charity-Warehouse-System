package com.mycompany.charity_warehouse;
import java.util.Random;

public class Warehouse {
    Random random = new Random(); //random number generator
    private String[] categories = {"Food", "Clothes", "Toys"};
    private  int sections = categories.length; // it will be the number of section so i dont hard code anything
    private  int[] current = new int[sections];
    private  int maxcap = 15; // the default is 15 and it can be canged in the set later (no hard coding)
    private  int[] max = {maxcap, maxcap, maxcap};
    private  String[] status = new String[sections];
    
    //constructor
    public Warehouse()
    {
        for(int i = 0; i < sections; i++)
        {
            current[i] = random.nextInt(max[i] + 1);
        }
        
        checkStatus();// it has a loop in it to work for all the categories
    }
    public Warehouse(int max) // another constructor if we pass the max for the categories
    {
        this();
        setMax(max);
    }
    
    public boolean capacityCheck(String category) // condition 1: returns true if there space and false if there is no space
    {
        for(int i = 0; i < sections; i++)
        {
            if(category.equalsIgnoreCase(categories[i]))
            {
                if(current[i] < max[i])
                {
                    System.out.println("there is place for the item");
                    return true;
                }
                else
                {
                    System.out.println("no space for the item");
                    return false;
                } 
            }
        }
        System.out.println("category not found");
        return false;
        
    }
    
    
    public void checkStatus() // condition 2 : checks if the current is equal or less than 5 items in each category 
                              //and sets a boolean true if it low and if not sets the boolean false
    { 
        for(int i = 0; i < sections; i++)
        {
            if(current[i] <= 5)
            {
                status[i] = "low Stocks";
            }
            else
            {
                status[i] = "not low Stocks";
            }
        }
    }
    
    public String requestingItems(String category, int itemCount)
    {
        for (int i = 0; i < sections; i++)
        {
            if(category.equalsIgnoreCase(categories[i]) && itemCount <= current[i] && itemCount > 0)
            {
                current[i] -= itemCount;
                checkStatus();
                return "request successfull";
            }
        }  
        return "Error: request failed";
    }
    
    
    public boolean addingItems(String category, int itemCount) //method to add items in categories. check if there space 
                                                           //and checks if the int input is positive number
                                                           //returns String success or failed
    {
        for (int i = 0; i < sections; i++)
        {
            if(category.equalsIgnoreCase(categories[i]) && itemCount > 0 && (current[i] + itemCount) <= max[i])
            {
                current[i] += itemCount;
                checkStatus();
                System.out.println("added successfuly");
                return true;
            }
        }  
        System.out.println("Error: items not added");
        return false;
    }
    
    //getters
    
    public String[] getCategory(){
        return categories;
    }
    
    public int getCurrent(String category)
    {
        for (int i = 0; i < sections; i++)
        {
            if(category.equalsIgnoreCase(categories[i]))
            {
                return current[i];
            }
        }
        System.out.println("category not found");
        return -1; //indicates something wrong or category not found
    }
    
    public int getSections()
    {
        return sections;
    }
    
    public int getMax(String category)
    {
        for (int i = 0; i < sections; i++)
        {
            if(category.equalsIgnoreCase(categories[i]))
            {
                return max[i];
            }
        }
        System.out.println("category not found");
        return -1; //indicates something wrong or category not found
    }
    
    public String getLowStocks(String category){
        for (int i = 0; i < sections; i++)
        {
            if(category.equalsIgnoreCase(categories[i]))
            {
                return status[i];
            }
        }
        System.out.println("category not found");
        return "category not found";
        
    }
    
    //setters
    
    public void setMax(int max) //sets and change max
    {
        if(max > 0)
            maxcap = max;
        
        for (int i = 0; i < sections; i++)
        {
            this.max[i] = maxcap;
        }
    }
    
    
}
