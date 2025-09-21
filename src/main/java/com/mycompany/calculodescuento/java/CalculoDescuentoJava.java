/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculodescuento.java;

/**
 *
 * @author ALEX
 */
public class CalculoDescuentoJava {

public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * (porcentajeDescuento / 100);
    }
    
   public static double calcularDescuento(double montoTotal) {
        return calcularDescuento(montoTotal, 10.0);
    }
    
    public static void main(String[] args) {
        double compra1 = 50.2;
        double descuento1 = calcularDescuento(compra1);
        double totalPagar1 = compra1 - descuento1;
        
        System.out.println("COMPRA 1 (10% descuento)");
        System.out.println("Monto total: $" + compra1);
        System.out.println("Descuento: $" + descuento1);
        System.out.println("Total a pagar : $" + totalPagar1);
        System.out.println();
        
        double compra2 = 82.5;
        double porcentajeDescuento2 = 15.0;
        double descuento2 = calcularDescuento(compra2, porcentajeDescuento2);
        double totalPagar2 = compra2 - descuento2;
        
        System.out.println("COMPRA 2 (" + porcentajeDescuento2 + "% descuento)");
        System.out.println("Monto total: $" + compra2);
        System.out.println("Descuento: $" + descuento2);
        System.out.println("Total a pagar: $" + totalPagar2);
        System.out.println();
        
        double compra3 = 25.0;
        double porcentajeDescuento3 = 20.0;
        double descuento3 = calcularDescuento(compra3, porcentajeDescuento3);
        double totalPagar3 = compra3 - descuento3;
        
        System.out.println("COMPRA 3 (" + porcentajeDescuento3 + "% descuento)");
        System.out.println("Monto total: $" + compra3);
        System.out.println("Descuento: $" + descuento3);
        System.out.println("Total a pagar: $" + totalPagar3);
    }
}