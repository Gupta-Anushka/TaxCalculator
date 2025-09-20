import model.Basket;
import service.Receipt;
import tax.ImportTax;
import tax.SalesTax;
import tax.TaxCalculator;
import tax.Taxes;
import service.Parser;


import java.util.*;

import static javax.swing.text.html.HTML.Tag.P;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Parser parser = new Parser();

        List<Taxes> taxTypes = Arrays.asList(new SalesTax(), new ImportTax());

        TaxCalculator calculator = new TaxCalculator(taxTypes);


        Receipt receipt = new Receipt(calculator);


        System.out.println("Tax Calculator");
        System.out.println("Enter items");
        System.out.println("Press Enter on empty line to finish your basket");

        while (true) {
            List<String> inputlines = new ArrayList<>();

            System.out.println("Enter basket items:");

            while (true) {
                String line = sc.nextLine().trim();

                if (line.isEmpty()) {
                    break;
                }

                inputlines.add(line);
            }

            if (inputlines.isEmpty()) {
                System.out.println("No items entered.\n");
                continue;
            }

            Basket basket = parser.parse(inputlines.toArray(new String[0]));

            System.out.println("\nReceipt:");


            receipt.receipt(basket);
            System.out.println();
        }
    }
}
