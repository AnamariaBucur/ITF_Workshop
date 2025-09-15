package com.itfactory.Workshop2;

import java.util.Scanner;

/*
Sa se implementeze joculetul Fazan(metoda substring cu doi parametri/argumenti). Fazan presupune ca intr-un grup de membri,
fiecare va incerca sa formeze un cuvant, incepand cu ultimele doua litere ale cuvantului precedent. O sa alegeti un cuvant
initial aleatoriu (presupunem ca incepe calculatorul). Daca utilizatorul introduce un cuvant care nu incepe cu acea grupare,
jocul se termina. Daca sunteti blocati in a introduce un cuvant (Exemplu: dupa cuvintele care se termina in "nt")
utilizatorul o sa introduca un String empty iar programul se termina.
Cuvant de inceput: "animal".
   Introduceti un cuvant care incepe cu "al": alfabet
   Introduceti un cuvant care incepe cu "et": etaj
   Introduceti un cuvant care incepe cu "aj": altceva
   Jocul s-a terminat!

 */
public class Problema11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        String cuvantCurent = "Animal";
        String ultimeleDouaLitere;
        String cuvantNou;
        boolean jocInDesfasurare = true;

        while (jocInDesfasurare) {
            ultimeleDouaLitere = cuvantCurent.substring(cuvantCurent.length()-2);
            System.out.println("Introduceti un cuvant care incepe cu: " + ultimeleDouaLitere);
            cuvantNou = scanner.nextLine();

            if (cuvantNou.isEmpty()) {
                jocInDesfasurare = false;
                System.out.println("Jocul s-a terminat.");
            }else if (cuvantNou.startsWith(ultimeleDouaLitere)) {
                cuvantCurent = cuvantNou;
            }else {
                jocInDesfasurare = false;
                System.out.println("Jocul s-a terminat.");
            }
        }
    }
}
