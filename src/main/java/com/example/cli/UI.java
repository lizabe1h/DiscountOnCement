package com.example.cli;

import com.example.service.Pipeline;

import java.io.IOException;
import java.util.Scanner;

public class UI {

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

        Pipeline pipeline = new Pipeline();
                pipeline.go(fileOne, fileTwo, finish, price);
        System.out.println("Заключение: " + finish);
    }
}
