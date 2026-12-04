package org.example;

import java.util.Scanner;

public class Task1_1ManualTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("проверка скобок");
        String s = scanner.nextLine();

        Task1_1 solver = new Task1_1();
        System.out.println(solver.isValid(s));
    }
}