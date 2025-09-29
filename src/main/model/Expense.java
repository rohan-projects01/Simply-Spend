package model;

import java.time.LocalDate;

public class Expense {
    private int price;
    private LocalDate date;
    private String category;
    
    // REQUIRES: price > 0, date be >= today's date, Length of category name must be > 0.
    // EFFECTS: creates an expense object, with a price, date of purchase, and category. 
    public Expense(int price,LocalDate date,String category){
        // constructor
    }


    public int getPrice(){
        return 0; //stub

    }

    public LocalDate getDate(){
        return LocalDate.now(); //stub
    }

    public String getCategory(){
        return null; // stub
    }

    public int setPrice(int price){
        return 0; //stub
    }

    public LocalDate setDate(LocalDate date){
        return LocalDate.now(); //stub
    }

    public String setCategory(String category){
        return null; //stub
    }
}
 