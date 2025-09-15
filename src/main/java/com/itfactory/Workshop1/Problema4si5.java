package com.itfactory.Workshop1;

import java.util.Scanner;

/*
Creați un proiect in Java în care sa aveti următorul pachet default: "com.itfactory".
	Sa se creeze o clasa (numele il veti alege voi) în care sa aveți o metoda main.
	Cerința este sa cititi două numere de la tastatura si sa afisati restul împărțirii lor.
 */
public class Problema4si5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduceti primul numar ");
        int primulNumar = scanner.nextInt();

        System.out.print("Introduceti al doilea numar ");
        int alDoileaNumar = scanner.nextInt();

        // cu (double) in fata unui numar, transform temporar un nr int in double ca rez sa fie double
        double impartire = (double) primulNumar/alDoileaNumar;

        System.out.println("Rezultatul inmultirii celor 2 numere este " + (primulNumar * alDoileaNumar));
        System.out.println("Rezultatul impartirii celor 2 numere este " + impartire);
        System.out.println("Restul impartirii lor este " + (primulNumar % alDoileaNumar));
    }
}
        /*
        sau: daca nu stiu ce tip de data voi citi: scanner.nextLine()
        Scanner scanner = new Scanner(System.in);
        //linia de mai jos imi returneaza un String (.nextLine returneaza String)
        String primulNumarCititDeLaTastatura = scanner.nextLine();

        //parseInt imi converteste String-ul in int
        int primulNumar = Integer.parseInt(primulNumarCititDeLaTastatura);

        System.out.println(primulNumar/2);
        */