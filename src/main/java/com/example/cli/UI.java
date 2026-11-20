package com.example.cli;

import com.example.service.Pipeline;

import java.io.IOException;
import java.util.Scanner;

public class UI {
    private Pipeline pipeline;

    public UI(Pipeline pipeline) {
        this.pipeline = pipeline;
    }

    public void run() throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Файл1 : ");
        String fileOne = scanner.nextLine();

        System.out.println("Файл2 : ");
        String fileTwo = scanner.nextLine();

        System.out.println("Записать результат: ");
        String finish = scanner.nextLine();

        System.out.println("Цена за 1кг: ");
        double price = scanner.nextDouble();

                pipeline.go(fileOne, price);
                pipeline.go(fileTwo, price);
                pipeline.process(finish);
        System.out.println("Заключение: " + finish);
    }
}
