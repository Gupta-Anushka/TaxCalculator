package tax;

import model.Item;

import java.util.List;

public class TaxCalculator {
    List<Taxes> taxTypes;
    public TaxCalculator (List<Taxes> taxTypes){
        this.taxTypes = taxTypes;
    }
    public double calcTotal(Item item) {
        double total = 0.0;
        for (Taxes tax : taxTypes) {
            total += tax.calcTax(item);
        }
        return total;

    }

}


