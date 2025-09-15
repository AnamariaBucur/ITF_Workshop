package com.itfactory.Workshop2.Problema12;

import com.itfactory.Workshop2.Problema12.componente.MemorieSSD;
import com.itfactory.Workshop2.Problema12.componente.Ram;
import com.itfactory.Workshop2.Problema12.electronice.Laptop;

public class Main {
    public static void main(String[] args) {
        //laptop creat cu setteri
        Laptop laptop = new Laptop();
        laptop.setMarca("Asus");
        laptop.setCuloare("Negru");
        laptop.setDimensiuneEcran(15.6);

        Ram memorieRam = new Ram();
        memorieRam.setTipMemorie("DDR3");
        memorieRam.setUnitateMasura("GB");
        memorieRam.setCapacitateMemorie(16);

        MemorieSSD memorieSSD = new MemorieSSD(500, "GB");

        laptop.setMemorieRAM(memorieRam);
        laptop.setMemorieSSD(memorieSSD);

        //laptop creat cu constructor cu parametrii
        Laptop altLaptop = new Laptop("Lenovo", "gri", 17.5, memorieRam, memorieSSD );

        //Detalii laptop:
        //Marca: Asus
        //Culoare: Negru
        //Dimensiune Ecran: 15.6
        System.out.println("Detalii Laptop:");
        System.out.println("Marca: " + laptop.getMarca());
        System.out.println("Culoare: " + laptop.getCuloare());
        System.out.println("Dimensiune Ecran: " + laptop.getDimensiuneEcran());

        //Memorie RAM:
        //Tip memorie RAM: DDR3
        //Unitate de Masura Memorie RAM: GB
        //Capacitate memorie RAM: 16
        System.out.println("Memorie RAM: ");
        System.out.println("Tip memorie RAM: " + laptop.getMemorieRAM().getTipMemorie());
        System.out.println("Unitate de Masura Memorie RAM: " + laptop.getMemorieRAM().getUnitateMasura());
        System.out.println("Capacitate memorie RAM: " + laptop.getMemorieRAM().getCapacitateMemorie());

        //Spatiu de stocare SSD:
        //Capacitate stocare SSD: 256
        //Unitate de masura stocare SSD: GB
        System.out.println("Spatiu de stocare SSD:");
        System.out.println("Capacitate de stocare SSD: " + laptop.getMemorieSSD().getCapacitateStocare());
        System.out.println("Uniate de masura de stocare SSD: " + laptop.getMemorieSSD().getUnitateMasura());
    }
}
