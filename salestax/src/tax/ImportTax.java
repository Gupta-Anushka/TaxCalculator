package tax;

import model.Item;
import tax.Taxes;
import util.Roundoff;

public class ImportTax implements Taxes {

    private static final double Rate = 0.05;


    @Override
    public double calcTax(Item item){
        if(!item.isImported()){
            return 0.0;
        }
        return Roundoff.roundVal(item.getPrice() * Rate);

    }
}
