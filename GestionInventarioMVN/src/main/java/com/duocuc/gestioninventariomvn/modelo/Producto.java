/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.duocuc.gestioninventariomvn.modelo;

/**
 *
 * @author franciscagoeppinger
 */
public class Producto {
    private String codigo;
    private String nombre;
    private String descripcion;
    private double precio;
    private int cantidadStock;

    
    public Producto(String codigo, String nombre, String descripcion, double precio, int cantidadStock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.cantidadStock = cantidadStock;
    }

    // GETTERS Y SETTERS
    
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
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

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public void setCantidadStock(int cantidadStock) {
        this.cantidadStock = cantidadStock;
    }


    /**
     * Método para actualizar el precio del producto.
     * 
     * @param nuevoPrecio Nuevo precio a asignar
     */
    public void actualizarPrecio(double nuevoPrecio) {
        this.precio = nuevoPrecio;
    }

    /**
     * Método que devuelve una representación en String del producto.
     * 
     * @return String con la información del producto
     */
    @Override
    public String toString() {
        return "Código: " + codigo + 
               " | Nombre: " + nombre + 
               " | Descripción: " + descripcion + 
               " | Precio: $" + precio + 
               " | Stock: " + cantidadStock;
    }
}
