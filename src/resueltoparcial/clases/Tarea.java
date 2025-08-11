/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package resueltoparcial.clases;

/**
 *
 * @author rusok
 */
public class Tarea implements Completable{
    private int numero;
    private String nombre;
    private String descripcion;
    private boolean completado;

    public Tarea() {
        completado = false;
    }

    public Tarea(int numero, String nombre, String descripcion, boolean completado) {
        this.numero = numero;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.completado = completado;
    }

    public Tarea(int numero, String nombre, String descripcion) {
        this.numero = numero;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }
    
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public void marcarComoCompletada() {
        completado = true;
    }

    @Override
    public String toString() {
        return "Tarea{" + "numero=" + numero + ", nombre=" + nombre + ", descripcion=" + descripcion + ", completado=" + completado + '}';
    }
    
}
