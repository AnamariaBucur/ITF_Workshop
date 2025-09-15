package com.itfactory.Workshop2;

import java.util.Scanner;

/*
Se citesc doua variabile de tip String de la tastatura, din care unul va reprezenta un text oarecare,
iar cel de al doilea reprezinta un keyword care se va cauta in text.
Se cere sa se numere de cate ori apare keyword-ul in textul respectiv.
 */
public class Problema10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.println("Introduceti textul: ");
        String text = scanner.nextLine();

        System.out.println("Introduceti keyword-ul: ");
        String keyword = scanner.nextLine();

        int count = 0;
        int index = 0;

        if (keyword.isEmpty()) {
            System.out.println("Keyword-ul este gol. Nu se poate cauta.");
        }
        while ((index = text.indexOf(keyword, index)) !=-1) {
            count++;
            index += keyword.length(); //sare peste aparitia gasita
        }
        System.out.println("Keyword-ul " + keyword + " apare de " + count + " ori in text.");
        scanner.close();
    }
}
