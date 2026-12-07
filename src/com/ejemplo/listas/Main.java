package com.ejemplo.listas;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // =====================================
        // 1. LISTA DE 10 NUMEROS ENTEROS
        // =====================================
        List<Integer> listaEnteros = new ArrayList<>();

        listaEnteros.add(10);
        listaEnteros.add(20);
        listaEnteros.add(30);
        listaEnteros.add(40);
        listaEnteros.add(50);
        listaEnteros.add(60);
        listaEnteros.add(70);
        listaEnteros.add(80);
        listaEnteros.add(90);
        listaEnteros.add(100);


        // =====================================
        // 2. LISTA DE 10 NUMEROS DECIMALES FLOAT
        // =====================================
        List<Float> listaDecimales = new ArrayList<>();

        listaDecimales.add(1.5f);
        listaDecimales.add(2.5f);
        listaDecimales.add(3.5f);
        listaDecimales.add(4.5f);
        listaDecimales.add(5.5f);
        listaDecimales.add(6.5f);
        listaDecimales.add(7.5f);
        listaDecimales.add(8.5f);
        listaDecimales.add(9.5f);
        listaDecimales.add(10.5f);


        // =====================================
        // 3. LISTA DE 10 NUMEROS DOUBLE
        // =====================================

        List<Double> listaDobles = new ArrayList<>();

        listaDobles.add(1.123456);
        listaDobles.add(2.234567);
        listaDobles.add(3.345678);
        listaDobles.add(4.456789);
        listaDobles.add(5.567891);
        listaDobles.add(6.678912);
        listaDobles.add(7.789123);
        listaDobles.add(8.891234);
        listaDobles.add(9.912345);
        listaDobles.add(10.123456);

        // =====================================
        // IMPRESION DE LAS TRES LISTAS
        // =====================================

        System.out.println("==================================");
        System.out.println("       PROGRAMA DE LISTAS JAVA");
        System.out.println("==================================");

        System.out.println("\n1. LISTA DE NUMEROS ENTEROS");
        System.out.println("----------------------------------");
        for (Integer numero : listaEnteros)
        {
            System.out.println(numero);
        }

        System.out.println("\n2. LISTA DE NUMEROS DECIMALES (FLOAT)");
        System.out.println("----------------------------------");
        for (Float numero : listaDecimales)
        {
            System.out.println(numero);
        }

        System.out.println("\n3. LISTA DE NUMEROS DOBLES (DOUBLE)");
        System.out.println("----------------------------------");
        for (Double numero : listaDobles)
        {
            System.out.println(numero);
        }

        System.out.println("\n==================================");
        System.out.println("       FIN DEL PROGRAMA");
        System.out.println("==================================");    
    }
}