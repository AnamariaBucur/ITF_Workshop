package com.itfactory.Workshop2.Problema12.electronice;

import com.itfactory.Workshop2.Problema12.componente.MemorieSSD;
import com.itfactory.Workshop2.Problema12.componente.Ram;

public class Laptop {
    private String marca;
    private String culoare;
    private double dimensiuneEcran;
    private Ram memorieRAM;
    private MemorieSSD memorieSSD;

    public Laptop () {}
    public Laptop (String marca, String culoare, double dimensiuneEcran, Ram memorieRAM, MemorieSSD memorieSSD) {
        this.marca = marca;
        this.culoare = culoare;
        this.dimensiuneEcran = dimensiuneEcran;
        this.memorieRAM = memorieRAM;
        this.memorieSSD = memorieSSD;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca (String marca){
        this.marca = marca;
    }
    public String getCuloare () {
        return culoare;
    }
    public void setCuloare (String culoare) {
        this.culoare = culoare;
    }
    public double getDimensiuneEcran () {
        return dimensiuneEcran;
    }
    public void setDimensiuneEcran (double dimensiuneEcran) {
        this.dimensiuneEcran = dimensiuneEcran;
    }
    public Ram getMemorieRAM () {
        return memorieRAM;
    }
    public void setMemorieRAM (Ram memorieRAM) {
        this.memorieRAM = memorieRAM;
    }
    public MemorieSSD getMemorieSSD () {
        return memorieSSD;
    }
    public void setMemorieSSD (MemorieSSD memorieSSD) {
        this.memorieSSD = memorieSSD;
    }
}
