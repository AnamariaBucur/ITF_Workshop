package com.itfactory.Workshop2;

import java.util.Scanner;

/*
Sa se creeze un program in care se vor citi de la tastatura siruri de caractere pana cand introduc textul "stop";
 */
public class Problema4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text;
        System.out.println("Introduceti textul: ");

        do {
            text = scanner.nextLine();
        }while (!text.equals("stop"));
        System.out.println("Program oprit");
        scanner.close();
    }
}