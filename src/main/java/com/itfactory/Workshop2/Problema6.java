package com.itfactory.Workshop2;
/*
Se da urmatorul text:
"Ma numesc NumePrenume si sunt cursant la cursul de testare din cadrul companiei facebook."
Sa se scrie un program prin care sa se corecteze textul si sa se inlocuiasca cuvintele gresite:
Aspecte:
1. "NumePrenume" - se va inlocui cu numele cursantului.
2. "testare" - se va inlocui cu tipul de curs la care participati.
3. "facebook" - se va inlocui cu numele companiei unde participati la curs.

 */
public class Problema6 {
    public static void main(String[] args) {
        String text = "Ma numesc NumePrenume si sunt cursant la cursul de testare din cadrul companiei facebook.";
        String nume = "Ana";
        String curs = "Java";
        String companie = "IT Factory";
        String textModificat = text.replaceFirst("NumePrenume", nume).replaceFirst("testare", curs).replaceFirst("facebook", companie);
        System.out.println(textModificat);
    }
}
