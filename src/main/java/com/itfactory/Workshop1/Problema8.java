package com.itfactory.Workshop1;

import java.util.Scanner;

/*
Scrieți un program în care creati o consola interactiva prin care userul poate sa aleaga opțiuni de la 1 la 3. La start-ul programului, va trebui să apară un mesaj cu opțiunile posibile.
a) Pentru opțiunea 1, userul va trebui sa introducă un număr de la 1 la 10. Dacă numărul nu este în acest interval se va afișa un mesaj de eroare.
b) Pentru opțiunea 2 userul va trebui sa introduca doua numere întregi și se va afisa suma acestora
c) Pentru opțiunea 3 userul va trebui sa introducă un număr întreg pozitiv (se va face verificarea) iar pe baza acestuia se vor afișa toate numerele de la 0 pana la acesta.
 */
public class Problema8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Alegeti una dintre optiunile 1, 2 si 3"); //cer un nr
        int optiune = scanner.nextInt(); //scanez un nr
        switch(optiune){
            case 1:
                System.out.println("Introduceti un numar de la 1 la 10");
                int x = scanner.nextInt();
                if (x>0 && x<=10){ //sau x<11
                    System.out.println("Actiune desfasurata cu succes");
                }else {
                    System.out.println("Numar invalid");
                }
                break;
            case 2:
                System.out.println("Introduceti 2 numere intregi");
                int y = scanner.nextInt();
                int z = scanner.nextInt();
                System.out.println("Suma acestora este: " + (y + z));
                break;
            case 3:
                System.out.println("Introduceti un nr intreg pozitiv");
                int numar = scanner.nextInt();
                    if (numar > 0){
                        for (int i=0; i<=numar; i++) {
                            System.out.println("Numerele de la 0 pana la acesta sunt: " + i);
                        }
                    }else{
                        System.out.println("Numar invalid");
                    }
                break;
            default:
                System.out.println("Nu exista aceasta optiune!");
        }
    }
}
