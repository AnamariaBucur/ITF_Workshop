package com.itfactory.Workshop2;
/*
Se da urmatorul text:
"avion avion avion avion avion avion avion avion , masina masina masina masina masina masina masina"
Scrieti un program prin care sa se inlocuiasca primele 5 instante ale cuvantului "avion" cu cuvantul "racheta" si
primele 3 instante ale cuvantului "masina" cu cuvantul "autobuz" din textul dat.
 */
public class Problema7 {
    public static void main(String[] args) {
        String text = "avion avion avion avion avion avion avion avion , masina masina masina masina masina masina masina";
        //inlocuiesc primele 5 aparitii de "avion" cu "racheta"
        for (int i = 0; i<5; i++) {
            text = text.replaceFirst("avion", "racheta");
        }

        //inlocuiesc primele 3 aparitii de "masina" cu "autobuz"
        for (int i =0; i<3; i++) {
            text = text.replaceFirst("masina", "autobuz");
        }
        System.out.println(text);
    }
}
