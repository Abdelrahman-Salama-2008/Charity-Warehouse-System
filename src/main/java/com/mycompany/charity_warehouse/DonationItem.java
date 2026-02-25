package com.mycompany.charity_warehouse;


public class DonationItem { //condition 2 check if the item is food and if it has 30 days or more till expiry date
    
    private String itemName;
    private String category = "other";
    private String status;
    
    
    
    public DonationItem(String itemName, String category, int till_expiry)
    {
        if(itemName != null && !itemName.trim().isEmpty())
        {
            this.itemName = itemName;
        }
        if(checkCategory(category))
        {
            checkExpiry(till_expiry, category);
        }
    }
    
    
    public String getStatus(){
        return status;
    }
    
    public String getCategory()
    {
        return category;
    }
            
    public void checkExpiry(int till_expiry, String category)
    {
        if (category.equalsIgnoreCase("Food"))
        {
            if(till_expiry < 30)
            {
                System.out.println("item needs to be 30 days or more till expiry date");
                status = "rejected";
            }
            else
                status = "accepted";
        }
        else
        {
            status = "accepted";
        }
        
            
    }
    
    
    
    public boolean checkCategory(String category) // checkes the allowed items
    {
        if(category.equalsIgnoreCase("Food") || category.equalsIgnoreCase("Clothes") || category.equalsIgnoreCase("Toys"))
        {
            System.out.println("storing successful");
            this.category = category;
            return true;
        }
        else
        {
            System.out.println("Rejected (Invalid Category)");
            status = "rejected";
            return false;
        }
    }
}
