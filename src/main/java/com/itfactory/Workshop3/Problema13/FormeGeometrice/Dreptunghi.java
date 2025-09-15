package com.itfactory.Workshop3.Problema13.FormeGeometrice;

/*
Se va crea o clasa Dreptunghi impreuna cu doua proprietati care reprezinta lungimea si latimea
Se cere sa se creeze doua metode in clasa, una care calculeaza perimetrul unui dreptunghi, iar unul care calculeaza aria unui dreptunghi.
(Perimetrul este suma latimilor si a lungimilor unui dreptunghi iar aria este produsul lungimii cu cel al latimii.
Atentie: Dreptunghiul are cate 2 laturi egale).
 */
public class Dreptunghi {
    private double lungime;
    private double latime;

    public Dreptunghi(double lungime, double latime) {
        this.lungime = lungime;
        this.latime = latime;
    }
    public double perimetruDreptunghi() {
        return 2 * (lungime + latime);
    }
    public double arieDreptunghi() {
        return lungime * latime;
    }

}
