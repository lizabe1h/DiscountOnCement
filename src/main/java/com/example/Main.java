package com.example;

import com.example.cli.UI;
import com.example.reader.HashOrderReader;
import com.example.reader.IOrderReader;
import com.example.reader.PipeOrderReader;
import com.example.reader.ReaderCoordinator;
import com.example.service.CementDiscount;
import com.example.service.IDiscount;
import com.example.service.OrderProcessor;
import com.example.service.Pipeline;
import com.example.writer.FinalInformation;

import java.io.IOException;
import java.util.List;


public class Main {
    public static void main(String[] args) throws IOException {
        List<IOrderReader> orderReaders = List.of(new PipeOrderReader(), new HashOrderReader());
        ReaderCoordinator coordinator = new ReaderCoordinator(orderReaders);

        IDiscount discount = new CementDiscount();
        OrderProcessor orderProcessor = new OrderProcessor(discount);

        FinalInformation finalInformation = new FinalInformation();

        Pipeline pipeline = new Pipeline(coordinator, orderProcessor, finalInformation);

        new UI(pipeline).run();

    }
}
