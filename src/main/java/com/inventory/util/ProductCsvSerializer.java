package com.inventory.util;

import com.inventory.model.Product;

public class ProductCsvSerializer implements Serializer<Product> {

    @Override
    public String serialize(Product product) {
        if (product == null)
            return "";
        return String.join(",",
                escape(product.getId()),
                escape(product.getName()),
                escape(product.getCategory()),
                String.valueOf(product.getQuantity()),
                String.valueOf(product.getPrice()));
    }

    @Override
    public Product deserialize(String line) {
        if (line == null || line.trim().isEmpty())
            return null;
        String[] parts = line.split(",", -1); // Allow empty trailing
        if (parts.length < 5)
            return null;

        try {
            String id = unescape(parts[0]);
            String name = unescape(parts[1]);
            String category = unescape(parts[2]);
            int quantity = Integer.parseInt(parts[3].trim());
            double price = Double.parseDouble(parts[4].trim());
            return new Product(id, name, category, quantity, price);
        } catch (NumberFormatException e) {
            System.err.println("Error parsing line: " + line);
            return null;
        }
    }

    // Very basic escaping for CSV purposes (handling commas if needed)
    private String escape(String data) {
        if (data == null)
            return "";
        return data.replace(",", ";"); // Replace comma with semicolon to avoid breaking CSV structure
    }

    private String unescape(String data) {
        if (data == null)
            return "";
        return data.replace(";", ","); // Restore comma if needed, though simple replacement is lossy.
    }
}
