package com.itfactory.Workshop1;

import java.util.Scanner;

/*
Scrieți un program în care, folosind o bucla (stabiliti voi care) o sa cititi de
la tastatură numere întregi până la intalnirea unui număr divizibil cu 7.
 */
public class Problema6 {
    public static void main(String[] args) {

    //do while pt a nu repeta linii de cod
        Scanner scanner = new Scanner(System.in);
        int numar;
        do{
            System.out.println("Introduceti un numar");
            numar = scanner.nextInt();
        }while(numar%7!=0);

    //sau
        Scanner scanner2 = new Scanner(System.in);
        while(true){
            System.out.println("Introduceti un numar");
            int x = scanner2.nextInt();
            if(x%7==0){
                System.out.println("Gata");
                break;
            }
        }
//    //sau (better)
        Scanner scanner3 = new Scanner(System.in);
        System.out.println("Introduceti un numar");
        boolean flag = true;
        while(flag) {
            int x = scanner3.nextInt();
            System.out.println("Introduceti un numar");
            if (x % 7 == 0) {
                System.out.println("Gata");
                flag = false;
            }
        }
    }
}
