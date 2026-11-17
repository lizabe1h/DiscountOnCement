package com.example.service;

import com.example.model.Order;
import com.example.reader.HashOrderReader;
import com.example.reader.IOrderReader;
import com.example.reader.PipeOrderReader;
import com.example.reader.ReaderCoordinator;
import com.example.writer.FinalInformation;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Pipeline {
    public void go(String file1, String file2, String output, double priceKg) throws IOException{


        List<IOrderReader> readers = List.of(new PipeOrderReader(), new HashOrderReader()); // Чтение
        ReaderCoordinator readerCoordinator = new ReaderCoordinator(readers);

        List<Order> ordersAll = new ArrayList<>(); //сохранение
        ordersAll.addAll(readerCoordinator.read(file1, priceKg));
        ordersAll.addAll(readerCoordinator.read(file2, priceKg));


        List<Order> orders = ordersAll.stream() //сортиров по времени
                .sorted(Comparator.comparing(Order::getDateTime))
                .toList();

        IDiscount strategy = new CementDiscount(); //cкидка на цемент
        OrderProcessor orderProcessor = new OrderProcessor(strategy);
        orderProcessor.assignDiscount(orders);

        System.out.println("Информация о компаниях: ");
        Map<String, Double> totals = orderProcessor.calculateTotals(orders); //общая сумма компании
        totals.forEach((name, sum) -> System.out.println(name + " - " + sum));

        FinalInformation finalInformation = new FinalInformation();
        finalInformation.writeFile(totals, output);
        System.out.println();
        System.out.println("Файл записан: - " + output);


    }
}


