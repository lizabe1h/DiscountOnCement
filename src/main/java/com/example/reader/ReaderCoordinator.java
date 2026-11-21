package com.example.reader;

import com.example.model.Order;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReaderCoordinator {
    private Map<String, IOrderReader> readersExtension;

    public ReaderCoordinator(List<IOrderReader> readers) {
        this.readersExtension = new HashMap<>();
        for (IOrderReader reader : readers) {
            readersExtension.put(reader.getExtension(), reader);
        }
    }

    public List<Order> read(String pathToFile, double priceKg) throws IOException {
        String extension = getExtension(pathToFile);
        IOrderReader reader = readersExtension.get(extension);
        if (reader == null) {
            throw new IllegalArgumentException("Нечитаемый формат: - " + pathToFile);
        }
        return reader.read(pathToFile, priceKg);
    }

    private String getExtension(String path) {
        int i = path.lastIndexOf(".");
        if (i == -1) {
            return "";
        } else {
            return path.substring(i);
        }
    }
}

