/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uao.proyectorectangulo;

/**
 *
 * @author Danna
 */

import modelo.Punto;
import modelo.Rectangulo;
import modelo.Superficie;
import modelo.Validador;

public class Taller2Punto2 {
    public static void main(String[] args) {
        
        Validador validador = new Validador();
        
       
        Superficie superficie = new Superficie("Superficie Principal");
        
        
        Rectangulo rect1 = new Rectangulo(0, 0, 10, 5);
        Rectangulo rect2 = new Rectangulo(5, 5, 15, 10);
        
    
        superficie.agregarRectangulo(rect1);
        superficie.agregarRectangulo(rect2);
        
       
        System.out.println(superficie.mostrarRectangulos());
        
       
        System.out.println("\nArea del rectangulo 1: " + rect1.calcularArea());
        System.out.println("Area del rectangulo 2: " + rect2.calcularArea());
        
        
        rect1.cambiarEscala(1.5);
        System.out.println("\nDespues de cambiar escala: " + rect1);
        
       
        rect2.cambiarEscala(2.0, 1.5);
        System.out.println("Despues de cambiar escala por coordenadas: " + rect2);
        
    
        System.out.println("\nPunto (7, 3) dentro de rect1? " + rect1.puntoAdentro(7, 3));
        System.out.println("Punto (20, 20) dentro de rect2? " + rect2.puntoAdentro(20, 20));
        
        
        rect1.mover(5);
        System.out.println("\nDespues de mover 5 unidades a la derecha: " + rect1);
        
      
        rect2.moverVertical(3);
        System.out.println("Despues de mover 3 unidades hacia arriba: " + rect2);
        
       
        rect1.mover(-3);
        System.out.println("Despues de mover 3 unidades a la izquierda: " + rect1);
        
      
        System.out.println("\n--- Validaciones ---");
        System.out.println("Coordenadas validas (10, 5)? " + validador.validarCoordenadas(10, 5));
        System.out.println("Rectangulo valido? " + validador.validarRectangulo(0, 0, 10, 5));
        System.out.println("Escala valida (1.5)? " + validador.validarEscala(1.5));
    }
}