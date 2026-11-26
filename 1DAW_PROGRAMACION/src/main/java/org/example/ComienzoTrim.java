package org.example;

import java.util.Locale;
import java.util.Scanner;

public class ComienzoTrim {
    public static void main (String[] Args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Teclea las ubnidades");
        String unidadesTec = sc.next().trim();
        //validar que lo que se ha tecleado es realmente un int
        System.out.println(esDouble(unidadesTec));
        System.out.println("Dame tu DNI que lo valido: ");
        String dniTec = sc.nextLine().trim().toUpperCase();
        validarDni(dniTec);


    }


    //Comprobar naturaleza mediante llamadas a métodos con return.

    public static boolean esInt (String s) {
        try {
            Integer.parseInt(s);
            return true;
        }catch (Exception NumberFormatException){
            System.out.println("El formato introducido no es el correcto");
            return false;
        }
    }

    public static boolean esDouble (String s) {
        int n;
        try {
            return true;
        }catch (Exception NumberFormatException){
            System.out.println("El formato introducido no es el correcto");
            return false;
        }
    }

    private static void comprobarEdu (){
        Scanner sc = new Scanner(System.in);
        String unidadesTec;
        int unidades;
        do {
            do {
                System.out.println("Escribe las unidades que deseas recibir: ");
                unidadesTec = sc.nextLine().trim();
            }while (!esInt(unidadesTec));
            //Una vez hemos comprobado que sea un int, queremos comprobar que sea un numero natural menor que 100.
            unidades = Integer.parseInt(unidadesTec);
        }while (unidades < 0 || unidades > 100);
    }

    private static int comprobacionAkira (){
        Scanner sc = new Scanner(System.in);
        String ejemplaresTec;
        do {
            System.out.println("Ejemplares: ");
            ejemplaresTec = sc.nextLine().trim();
        // En este caso, dentro del while debe de estar antes la comprobación de que es un número antes de comprobar si es positivo o no.
        }while (esInt(ejemplaresTec) && Integer.parseInt(ejemplaresTec) <= 0);
        return Integer.parseInt(ejemplaresTec);
    }

    public static boolean validarDni (String dni) {
        if (dni.isBlank() || !dni.matches("\\d{8} [A-HJ-NP-TV-Z]")) {
            return false;
        }
        return true;
    }

    private static char validarLetra () {
        return 1;
    }



}
