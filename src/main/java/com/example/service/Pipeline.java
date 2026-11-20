package com.example.service;

import com.example.model.Order;
import com.example.reader.ReaderCoordinator;
import com.example.writer.FinalInformation;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Pipeline {
    private ReaderCoordinator readerCoordinator;
    private OrderProcessor orderProcessor;
    private FinalInformation finalInformation;
    private final List<Order> allOrders = new ArrayList<>();

    public Pipeline(ReaderCoordinator readerCoordinator, OrderProcessor orderProcessor, FinalInformation finalInformation) {
        this.readerCoordinator = readerCoordinator;
        this.orderProcessor = orderProcessor;
        this.finalInformation = finalInformation;
    }

    public void go(String file, double priceKg) throws IOException {
        allOrders.addAll(readerCoordinator.read(file, priceKg));
    }

    public void process(String output) throws IOException {
        List<Order> orders = allOrders.stream()
                .sorted(Comparator.comparing(Order::getDateTime))
                .toList();

        orderProcessor.assignDiscount(orders);


        System.out.println("Информация о компаниях: ");
        Map<String, Double> totals = orderProcessor.calculateTotals(orders); //общая сумма компании
        totals.forEach((name, sum) -> System.out.println(name + " - " + sum));

        finalInformation.writeFile(totals, output);
        System.out.println();
        System.out.println("Файл записан: - " + output);


    }
}


