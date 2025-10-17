/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Danna
 */
public class Validador {
    
    public boolean validarCoordenadas(double x, double y) {
        return (x >= 0 && y >= 0);
    }
    
    public boolean validarRectangulo(double x1, double y1, double x2, double y2) {
        if (x1 == x2 || y1 == y2) {
            return false;
        }
        return true;
    }
    
    public boolean validarEscala(double escala) {
        return (escala > 0);
    }
    
    public String obtenerMensajeError(String tipo) {
        if (tipo.equals("coordenadas")) {
            return "Las coordenadas no pueden ser negativas";
        } else if (tipo.equals("rectangulo")) {
            return "Los vertices no pueden ser iguales";
        } else if (tipo.equals("escala")) {
            return "La escala debe ser mayor a 0";
        }
        return "Error desconocido";
    }
}