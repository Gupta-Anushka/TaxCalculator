package service;

import model.Basket;
import model.Item;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Parser {
    private static final String REGEX = "(\\d+) (.+) at (\\d+\\.\\d{2})";

    public Basket parse(String[] lines) {

        Basket basket = new Basket();

        Pattern pattern = Pattern.compile(REGEX);

        for (String line : lines) {
            Matcher matcher = pattern.matcher(line.trim());
            if (matcher.matches()) {

                int quantity = Integer.parseInt(matcher.group(1));
                String name = matcher.group(2);

                double price = Double.parseDouble(matcher.group(3));

                boolean imported = name.contains("imported");
                boolean exempt = isExempt(name);

                Item item = new Item(quantity, name, price, imported, exempt);
                basket.addItem(item);
            }
        }
        return basket;
    }

    private boolean isExempt(String name) {
        String lower = name.toLowerCase();
        return lower.contains("book") || lower.contains("chocolate") || lower.contains("pill");
    }
}

