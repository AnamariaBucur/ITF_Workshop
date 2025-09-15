package com.itfactory.Workshop2;
/*
Se da urmatorul text:
"Am DecIs Sa ImI faC TeMa AstAzI"
Scrieti un program prin care sa se afiseze textul scris cu litere mici iar apoi sa se afiseze textul scris cu litere mari.
 */
public class Problema8 {
    public static void main(String[] args) {
        String text = "Am DecIs Sa ImI faC TeMa AstAzI";
        String textLitereMici = text.toLowerCase();
        String textLitereMari = text.toUpperCase();
        System.out.println(textLitereMici);
        System.out.println(textLitereMari);
    }
}
