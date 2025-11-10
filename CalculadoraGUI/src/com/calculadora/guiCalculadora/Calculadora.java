/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.calculadora.guiCalculadora;

/**
 *
 * @author Merly
 */
public class Calculadora {
    
    public double sumar (Double valor1, Double valor2){
        return valor1+valor2;
    }
    
    public double restar (double valor1, double valor2){
        return valor1-valor2;
    }
    
    public double multiplicar (double valor1, double valor2){
        return valor1*valor2;
    }
    
    public double dividir (double valor1, double valor2){ 
        if (valor2==0){
            do{
            System.out.println("No se puede dividir entre 0, intente de nuevo");
            }while (valor2==0);
        }
        return valor1/valor2;
    }
    
    public double convertirAFahrenheit(double valor1){
        return (valor1*9/5)+32;
    }
    
     public double convertirACelsius(double valor1){
        return (valor1-32)*5/9;
    }
    
 
}
