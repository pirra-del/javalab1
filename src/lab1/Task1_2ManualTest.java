package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class Task1_2ManualTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("arr: ");
        String[] p = sc.nextLine().trim().split("\\s+");
        int[] arr = new int[p.length];
        for (int i = 0; i < p.length; i++) arr[i] = Integer.parseInt(p[i]);

        System.out.print("val: ");
        int val = Integer.parseInt(sc.nextLine().trim());

        int k = new Task1_2().removeElementInplace(arr, val);

        System.out.println("k = " + k);
        System.out.println("final = " + Arrays.toString(Arrays.copyOf(arr, k)));
    }
}