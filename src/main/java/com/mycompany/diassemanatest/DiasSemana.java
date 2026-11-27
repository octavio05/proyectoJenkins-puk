/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.diassemanatest;

import java.text.Normalizer;

/**
 *
 * @author tarde
 */
public class DiasSemana {

    public static boolean dia_laboral(String dia) {

        String diaNormalizado = Normaliza(dia);
        
        switch(diaNormalizado) {
            case "lunes":
            case "martes":
            case "miercoles":
            case "jueves":
            case "viernes":
                return true;
            case "sabado":
            case "domingo":
                return false;
            default:
                return false;
        }

    }

    private static String Normaliza(String cadena) {
    
        String cadenaNormalizada = cadena.toLowerCase();
        cadenaNormalizada = Normalizer.normalize(cadenaNormalizada, Normalizer.Form.NFD);
        return cadenaNormalizada.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");        
        
    }
    
    public static void main(String[] args) {
        if (dia_laboral("Lunes"))
            System.out.println("Día laboral");
        else
            System.out.println("No día laboral");
    }
}
