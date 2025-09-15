package com.itfactory.Workshop1.Problema3;
/***
 * Creati un program simplu in care sa calculati si sa afisati perimetrul unui triunghi
 *  Pentru aceasta va trebui sa definiti variabilele necesare si sa afisati rezultatul
 * Ce este perimetrul unui triunghi?
 *** Este suma lungimilor laturilor
 */
public class Primitive5 {
    public static void main(String[] args) {
        double latura1 = 2.6;
        int latura2 = 3;
        double latura3 = 8.5;
        double perimetruTriunghi = latura1 + latura2 + latura3;
        System.out.println("Perimetrul triunghiului este " + perimetruTriunghi);
        //sau, fara sa creez variabila perimetruTriunghi
        System.out.println("Perimetrul triunghiului este " + (latura1 + latura2 + latura3));
    }
}
