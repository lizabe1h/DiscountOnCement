package com.example.reader;

import com.example.model.Order;
import java.io.IOException;
import java.util.List;

public class ReaderCoordinator {
    private List<IOrderReader> readers;

    public ReaderCoordinator(List<IOrderReader> readers) {
        this.readers = readers;
    }

    public List<Order> read(String pathToFile, double priceKg) throws IOException {
        for (IOrderReader reader : readers) {
            if (reader.canRead(pathToFile)) {
                return reader.read(pathToFile, priceKg);
            }
        } throw new IllegalArgumentException("Нечитаемый формат: - " + pathToFile);
    }
}
