package com.inventory.repository;

import com.inventory.model.Product;
import com.inventory.util.Serializer;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class FileProductRepository implements ProductRepository {
    private final Path filePath;
    private final Serializer<Product> serializer;

    public FileProductRepository(String fileName, Serializer<Product> serializer) {
        this.filePath = Path.of(fileName);
        this.serializer = serializer;
        try {
            if (!Files.exists(filePath)) {
                Files.createFile(filePath);
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize storage file", e);
        }
    }

    @Override
    public Product save(Product product) {
        List<Product> products = findAll();
        products.add(product);
        writeAll(products);
        return product;
    }

    @Override
    public Optional<Product> findById(String id) {
        return findAll().stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Product> findAll() {
        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            return reader.lines()
                    .map(serializer::deserialize)
                    .filter(p -> p != null)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new RuntimeException("Error reading data", e);
        }
    }

    @Override
    public void deleteById(String id) {
        List<Product> products = findAll().stream()
                .filter(p -> !p.getId().equals(id))
                .collect(Collectors.toList());
        writeAll(products);
    }

    @Override
    public void update(Product product) {
        List<Product> products = findAll().stream()
                .map(p -> p.getId().equals(product.getId()) ? product : p)
                .collect(Collectors.toList());
        writeAll(products);
    }

    private void writeAll(List<Product> products) {
        try (BufferedWriter writer = Files.newBufferedWriter(filePath, StandardOpenOption.TRUNCATE_EXISTING)) {
            for (Product product : products) {
                String line = serializer.serialize(product);
                if (line != null && !line.isEmpty()) {
                    writer.write(line);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error writing data", e);
        }
    }
}
