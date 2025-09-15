package com.itfactory.Workshop2;

import java.util.Scanner;

/*
Creati un program prin care, avand un text introdus la tastatura, sa se numere cate caractere mici are textul
si cate caractere mari are acel text.
 */
public class Problema9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduceti textul: ");
        String text = scanner.nextLine();
        int caractereMici = 0;
        int caractereMari = 0;

        //parcurgem fiecare caracter din text
        for (int i =0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLowerCase(c)) {
                caractereMici++;
            }else if (Character.isUpperCase(c)) {
                caractereMari++;
            }
        }
        System.out.println("Numar de caractere mici: " + caractereMici);
        System.out.println("Numar de caractere mari: " + caractereMari);
    }
}
