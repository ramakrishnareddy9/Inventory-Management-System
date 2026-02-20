package com.inventory;

import com.inventory.repository.FileProductRepository;
import com.inventory.repository.ProductRepository;
import com.inventory.service.ProductService;
import com.inventory.ui.ConsoleUI;
import com.inventory.util.ProductCsvSerializer;
import com.inventory.util.Serializer;
import com.inventory.model.Product;

public class Main {
    public static void main(String[] args) {
        Serializer<Product> serializer = new ProductCsvSerializer();
        ProductRepository repository = new FileProductRepository("products.txt", serializer);
        ProductService service = new ProductService(repository);
        ConsoleUI ui = new ConsoleUI(service);
        ui.start();
    }
}
