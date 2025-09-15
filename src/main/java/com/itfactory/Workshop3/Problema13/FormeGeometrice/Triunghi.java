package com.itfactory.Workshop3.Problema13.FormeGeometrice;

/*
Se va crea o clasa Triunghi impreuna cu 3 proprietati, si anume laturile acestuia.
(Pentru fiecare latura definiti un field in clasa)
Constructorul va fi ales la alegere (Daca o sa implementati constructor cu parametri, nu va fie nevoie de setters si getters)
Sa se creeze o metoda in clasa Triunghi care returneaza perimetrul triunghiului calculat.
 */
public class Triunghi {
    private double latura1;
    private double latura2;
    private double latura3;

    public Triunghi(double latura1, double latura2, double latura3) {
        this.latura1 = latura1;
        this.latura2 = latura2;
        this.latura3 = latura3;
    }

    public double perimetruTriunghi(){
        return latura1 + latura2 + latura3;
    }
}
