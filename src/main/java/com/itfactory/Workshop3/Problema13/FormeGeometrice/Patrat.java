package com.itfactory.Workshop3.Problema13.FormeGeometrice;

/*
Se va crea o clasa Patrat impreuna cu o proprietate care este dimensiunea unei laturi.
Se cere sa se creeze doua metode in clasa, una care calculeaza perimetrul unui patrat, iar unul care calculeaza aria unui patrat.
(Perimetrul este suma laturilor unui patrat iar aria este latura la patrat. Atentie: Patratul are toate laturile egale).
 */
public class Patrat {
    private double latura;
    public Patrat(double latura) {
        this.latura = latura;
    }
    public double perimetruPatrat(){
        return latura * 4;
    }
    public double ariePatrat() {
        return latura * latura;
    }

}
