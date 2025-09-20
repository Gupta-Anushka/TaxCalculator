package service;

import model.Basket;
import model.Item;
import tax.TaxCalculator;



public class Receipt {

   public static TaxCalculator calculator;
    public Receipt(TaxCalculator calculator){
        this.calculator = calculator;
    }
    public static void receipt(Basket basket) {
        double itemTax = 0.0;
        double totalTax = 0.0;

        for(Item item : basket.getItems()){
            double tax = calculator.calcTotal(item);
            double finalP = item.getPrice() + tax;

            itemTax  += finalP;
            totalTax += tax;


            System.out.printf("%d %s: %.2f%n",

                item.getQuantity(),
                item.getName(),
                finalP);


        }

        System.out.printf("Sales Tax: %.2f%n" , totalTax );
        System.out.printf("Total : %.2f%n" , itemTax );


    }
}
