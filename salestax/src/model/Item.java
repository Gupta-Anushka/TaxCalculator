package model;

public class Item {
    private final int quantity;
    private final String name;
    private final double price;
    private final boolean imported;
    private final boolean exempt;

    public Item(int quantity , String name , double price , boolean imported , boolean exempt){
        this.quantity = quantity;
        this.name = name;
        this.price = price;
        this.imported = imported;
        this.exempt = exempt;
    }


    public int getQuantity() {

        return quantity;
    }



    public String getName() {

        return name;
    }

    public double getPrice() {

        return price;
    }

    public boolean isImported() {

        return imported;
    }


    public boolean isExempt() {

        return exempt;
    }

}



