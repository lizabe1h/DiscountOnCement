package com.example.reader;

import com.example.exception.OrderException;
import com.example.model.Company;
import com.example.model.Order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import java.util.regex.Pattern;


public abstract class AbstractOrderReader implements IOrderReader {
    public abstract String getDelimiter();


    @Override
    public List<Order> read(String pathFile, double priceKg) throws IOException {
        return Files.lines(Path.of(pathFile))
                .map(line -> parseLine(line, priceKg))   // ← вызов метода
                .toList();
    }

    public Order parseLine(String line, double priceKg) {
        try {
            String[] parts = line.split(Pattern.quote(getDelimiter()));
            return new Order( new Company(parts[1]),
                    LocalDateTime.parse(parts[0]),
                    Double.parseDouble(parts[2]),
                    priceKg);
        } catch (Exception exception) {
            throw new OrderException("Нет возможности преобразования строки " + line, exception);
        }
    }
}