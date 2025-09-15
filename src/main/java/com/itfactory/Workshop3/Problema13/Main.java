package com.itfactory.Workshop3.Problema13;

import com.itfactory.Workshop3.Problema13.FormeGeometrice.Dreptunghi;
import com.itfactory.Workshop3.Problema13.FormeGeometrice.Patrat;
import com.itfactory.Workshop3.Problema13.FormeGeometrice.Triunghi;

/*
veti instantia obiectele cerute si veti folosi obiectele pentru a calcula, dupa caz, perimetrele, ariile.
 */
public class Main {
    public static void main(String[] args) {
        Triunghi triunghi = new Triunghi(4,3,2.5);
        Patrat patrat = new Patrat(2.3);
        Dreptunghi dreptunghi = new Dreptunghi(2,2.1);

        System.out.println("Perimetrul triunghiului este: " + triunghi.perimetruTriunghi());

        System.out.println("Perimetrul patratului este: " + patrat.perimetruPatrat());
        System.out.println("Aria patratului este: " + patrat.ariePatrat());

        System.out.println("Perimetrul dreptunghiuuli este: " + dreptunghi.perimetruDreptunghi());
        System.out.println("Aria dreptunghiului este: " + dreptunghi.arieDreptunghi());
    }
}
