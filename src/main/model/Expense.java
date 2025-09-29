package model;

import java.time.LocalDate;

public class Expense {
    private int price;
    private LocalDate date;
    private String category;
    
    // REQUIRES: price > 0, date be >= today's date, Length of category name must be > 0.
    // EFFECTS: creates an expense object, with a price, date of purchase, and category. 
    public Expense(int price,LocalDate date,String category){
        this.price = price;
        this.date = date;
        this.category = category;
    }


    public int getPrice(){
        return price;

    }

    public LocalDate getDate(){
        return date;
    }

    public String getCategory(){
        return category;
    }

    public void setPrice(int price){
        this.price = price;
    }

    public void setDate(LocalDate date){
        this.date = date;
    }

    public void setCategory(String category){
        this.category = category;
    }
}
 