package com.mycompany.charity_warehouse;

import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Charity_warehouse 
{
    public static ArrayList<Donor> donors = new ArrayList<>();
    public static ArrayList<DonationItem> items = new ArrayList<>();
    public static ArrayList<Shipments> shipments = new ArrayList<>();

    public static Warehouse warehouse = new Warehouse();
    public static void main(String[] args) 
    {
        JOptionPane.showMessageDialog(null, "welcome to charity warehouse manager system");
        int choice;
        do
        {
            choice = Integer.parseInt(JOptionPane.showInputDialog("Charity warehouse menu:\n1-donors\n2-categories\n3-Donate\n4-Request order\n5-Exit\nChoice: "));
            switch(choice){
                case 1:
                    showDonors();
                    break;
                case 2: 
                    showCategories();
                    break;
                case 3:
                    donate();
                    break;
                case 4:
                    request();
                    break;
                case 5:
                    JOptionPane.showMessageDialog(null, "thank you for using the app");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "invalid option");
                    break;

            }
        }while(choice != 5);
    }
    
    private static void showCategories()
    {
        int sections = warehouse.getSections();
        String message = "";
        String[] categories = warehouse.getCategory();
        for(int i = 0; i < sections; i++)
        {
            message += categories[i];
            message += warehouse.getCurrent(categories[i]);
            message += "/";
            message += warehouse.getMax(categories[i]);
            if(warehouse.getLowStocks(categories[i]).equalsIgnoreCase("low Stocks"))
            {
                message += " (low Stocks!)";
            }
            message += "\n";
        }
        JOptionPane.showMessageDialog(null, message);
    }
    
    private static void donate()
    {
        int age;
        Donor d;
        String donorId = JOptionPane.showInputDialog("Enter donor id: ");
        if(isIdAvalable(donorId) == null)
        {
            age = Integer.parseInt(JOptionPane.showInputDialog("creating account\nEnter age: "));
            d = new Donor(donorId, age);
            donors.add(d);
        }
        else
        {
            d = isIdAvalable(donorId);
        }
        
        if(d.getEligibility().equalsIgnoreCase("Eligible Donor"))
        {
            String itemName = JOptionPane.showInputDialog("Enter item name: ");
            String category = JOptionPane.showInputDialog("-Food\n-Clothes\n-Toys\ncategory: ");
            int till_expired = Integer.parseInt(JOptionPane.showInputDialog("days till expiry: "));
            int amount = Integer.parseInt(JOptionPane.showInputDialog("Amount: "));
            DonationItem item = new DonationItem(itemName, category, till_expired);
            items.add(item);
            //JOptionPane.showMessageDialog(null, item.getStatus() );
        
        
            if(item.getStatus().equalsIgnoreCase("accepted"))
            {
                warehouse.addingItems(category, amount);
                d.donation(amount);//we want to increment the donor
            JOptionPane.showMessageDialog(null, "item name: "+itemName+"\ncategory: "+category+"\ntill_expiry: "+till_expired+"\namount: "+ amount + "\n donation: "+ item.getStatus()); //added successfuly
            }
        }else
        {
            JOptionPane.showMessageDialog(null, "too young");
        }
    }
    
    private static void request()
    {
        
        int age;
        Donor d;
        String donorId = JOptionPane.showInputDialog("Enter donor id: ");
        if(isIdAvalable(donorId) == null)
        {
            age = Integer.parseInt(JOptionPane.showInputDialog("creating account\nEnter age: "));
            d = new Donor(donorId, age);
            donors.add(d);
        }else
            d = isIdAvalable(donorId);
        
        
        if(d.getEligibility().equalsIgnoreCase("Eligible Donor"))
        {
            
            String category = JOptionPane.showInputDialog("-Food\n-Clothes\n-Toys\ncategory: ");
            int amount = Integer.parseInt(JOptionPane.showInputDialog("Amount: "));
            String city = JOptionPane.showInputDialog("Enter city: ");
            int current = warehouse.getCurrent(category);
            Shipments shipment = new Shipments(category, amount, city);
            if(shipment.processOrder(current))
            {
                warehouse.requestingItems(category, amount);
            }
        
            JOptionPane.showMessageDialog(null, "category: "+ category+ "\n amount: "+amount+"\n city: " + city+"\npickup/delivery: "+ shipment.getMethod()+"\nstatus: "+ shipment.getStatus());
        }else
        {
            JOptionPane.showMessageDialog(null, "too young");
        }
    }
    
    private static void showDonors()
    {
        if(donors.size() == 0)
        {
            JOptionPane.showMessageDialog(null, "no Users stored");
        }
        else
        {
            String message ="";
            for(Donor donor : donors)
            {
                message += "Donor ID: ";
                message += donor.getDonorID();
                message += "\nDonation count: ";
                message += donor.getDonationCount();
                message += "\nAge: ";
                message += donor.getAge();
                message += "\nStatus: ";
                message += donor.getIsVIP();
                message += "\nEligiblity: ";
                message += donor.getEligibility();
                message += "\n -------- \n";
            }
            JOptionPane.showMessageDialog(null, message);
        }
    }
    
    private static Donor isIdAvalable(String id)
    {
        
        for(Donor donor : donors){
            if(id.equals(donor.getDonorID()))
            {
                return donor;
            }
            
        }
        return null;
    }
}
