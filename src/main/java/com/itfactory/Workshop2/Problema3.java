package com.itfactory.Workshop2;

import java.util.Scanner;

/*
Sa se creeze un program in care se calculeaza pretul unei cantitati de produse.
Pentru aceasta se vor citi urmatoarele 3 variabile: numele produsului, pretul produsului si cantitatea.
Se cere ca in functie de datele introduse sa se calculeze pretul final.
Se va afisa un mesaj similar: "Pentru produsele de tip {nume produs} si cantitatea {cantitate} , pretul este de {pret calculat}";
Aspecte:
1. "Cumpar atatea produse cu numele pe care il citesc si calculez pretul total"
 */
public class Problema3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.println("Introduceti numele produsului: ");
        String produs = scanner.nextLine();

        System.out.println("Introduceti pretul produsului: ");
        double pret = Double.parseDouble(scanner.nextLine());
        //double pret = scanner.nextDouble();

        System.out.println("Introduceti cantitatea: ");
        int cantitate = Integer.parseInt(scanner.nextLine());

        double pretTotal = pret * cantitate;
        System.out.println("Pentru produsul " + produs + " si cantitatea " + cantitate + ", pretul este de " + pretTotal + " lei");

        scanner.close();
    }
}

