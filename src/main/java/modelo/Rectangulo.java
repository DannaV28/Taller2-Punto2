/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Danna
 */

public class Rectangulo {
    private Punto vertice1;  
    private Punto vertice2;  
    
    public Rectangulo(double x1, double y1, double x2, double y2) {
        this.vertice1 = new Punto(x1, y1);
        this.vertice2 = new Punto(x2, y2);
    }
    
    
    public Punto getVertice1() { return vertice1; }
    public Punto getVertice2() { return vertice2; }
    
    
    public void setVertice1(double x, double y) {
        vertice1.setX(x);
        vertice1.setY(y);
    }
    
    public void setVertice2(double x, double y) {
        vertice2.setX(x);
        vertice2.setY(y);
    }
    
  
    public double calcularArea() {
        double ancho = Math.abs(vertice2.getX() - vertice1.getX());
        double alto = Math.abs(vertice2.getY() - vertice1.getY());
        return ancho * alto;
    }
    
    
    public void cambiarEscala(double escala) {
        double x2 = vertice1.getX() + (vertice2.getX() - vertice1.getX()) * escala;
        double y2 = vertice1.getY() + (vertice2.getY() - vertice1.getY()) * escala;
        vertice2.setX(x2);
        vertice2.setY(y2);
    }
    

    public void cambiarEscala(double escalaX, double escalaY) {
        if (escalaX > 0) {
            if (escalaY > 0) {
                double x2 = vertice1.getX() + (vertice2.getX() - vertice1.getX()) * escalaX;
                double y2 = vertice1.getY() + (vertice2.getY() - vertice1.getY()) * escalaY;
                vertice2.setX(x2);
                vertice2.setY(y2);
            }
        }
    }
    

    public boolean puntoAdentro(double x, double y) {
        double minX = Math.min(vertice1.getX(), vertice2.getX());
        double maxX = Math.max(vertice1.getX(), vertice2.getX());
        double minY = Math.min(vertice1.getY(), vertice2.getY());
        double maxY = Math.max(vertice1.getY(), vertice2.getY());
        
        return (x >= minX && x <= maxX) && (y >= minY && y <= maxY);
    }
    

    public void mover(double unidades) {
        vertice1.setX(vertice1.getX() + unidades);
        vertice2.setX(vertice2.getX() + unidades);
    }
    

    public void moverVertical(double unidades) {
        vertice1.setY(vertice1.getY() + unidades);
        vertice2.setY(vertice2.getY() + unidades);
    }
    
    @Override
    public String toString() {
        return "Rectangulo [Vertice 1: " + vertice1 + ", Vertice 2: " + vertice2 + 
               ", Area: " + calcularArea() + "]";
    }
}
