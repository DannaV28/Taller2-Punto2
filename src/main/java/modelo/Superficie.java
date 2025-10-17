/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Danna
 */
import java.util.ArrayList;

public class Superficie {
    private String nombre;
    private ArrayList<Rectangulo> rectangulos;
    
    public Superficie(String nombre) {
        this.nombre = nombre;
        this.rectangulos = new ArrayList<>();
    }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    
    public void agregarRectangulo(Rectangulo r) {
        rectangulos.add(r);
    }
    
 
    public void agregarRectangulo(Rectangulo r1, Rectangulo r2) {
        rectangulos.add(r1);
        rectangulos.add(r2);
    }
    
    public ArrayList<Rectangulo> getRectangulos() {
        return rectangulos;
    }
    
    public String mostrarRectangulos() {
        String resultado = "Superficie: " + nombre + "\n";
        for (int i = 0; i < rectangulos.size(); i++) {
            resultado += "Rectangulo " + (i + 1) + ": " + rectangulos.get(i) + "\n";
        }
        return resultado;
    }
    
    @Override
    public String toString() {
        return "Superficie: " + nombre + ", Total de rectangulos: " + rectangulos.size();
    }
}

