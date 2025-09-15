/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.duocuc.gestioninventariomvn.modelo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
/**
 *
 * @author franciscagoeppinger
 */
public class Inventario {
    
    private Map<String, Producto> productos;

    public Inventario(){
        productos= new HashMap<>();
    }

    //agrega al inventario un nuevo producto pero no agrega duplicados ni nulos
    public boolean agregarProducto(Producto producto) {
        if (productos.containsKey(producto.getCodigo())) {
            return false; // Producto ya existe
        }
        productos.put(producto.getCodigo(), producto);
        return true;
    }

    //elimina del inventario el producto con el cod
    public boolean eliminarProducto(String codigo) {
        if (!productos.containsKey(codigo)) {
            return false; // Producto no existe
        }
        productos.remove(codigo);
        return true;
    }

    //AQUI VAN LAS BUSQUEDAS

    //X CODIGO
    public Producto buscarPorCodigo(String codigo) {
        return productos.get(codigo);
    }

    //X NOMBRE
    public List <Producto> buscarPorNombre(String nombre) {
        List<Producto> resultados = new ArrayList<>();
        if (nombre == null || nombre.isEmpty()) {
            return resultados; // Retorna lista vacía si el nombre es nulo o vacío
        }
        for (Producto producto : productos.values()) {
            if (producto.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultados.add(producto);
            }
        }
        return resultados;
    }

    //INFORME DE INVENTARIO
    public void hacerInforme(){
        double valorTotal=0;
        System.out.println("INFORME DE INVENTARIO");
        System.out.println("---------------------");
        for (Producto producto : productos.values()) {
            double valorProducto = producto.getPrecio() * producto.getCantidadStock();
            valorTotal += valorProducto;
            System.out.println("Producto: " + producto.getNombre() + ", Código: " + producto.getCodigo() +
                               ", Precio: " + producto.getPrecio() + ", Cantidad en Stock: " + producto.getCantidadStock() +
                               ", Valor Total: " + valorProducto);
        }
    }
    public double getValorTotalInventario() {
        double valorTotal = 0;
        for (Producto producto : productos.values()) {
            valorTotal += producto.getPrecio() * producto.getCantidadStock();
        }
        return valorTotal;
    }

    //ACTUALIZACIONES DE STOCK
    public boolean actualizarProducto(String codigo, double nuevoPrecio, int nuevaCantidad) {
        Producto p = productos.get(codigo);
        if (p == null) {
            return false; // Producto no existe
        }
        p.setPrecio(nuevoPrecio);
        p.setCantidadStock(nuevaCantidad);
        return true;
    }

    public boolean estaVacio(){
        return productos.isEmpty();
    }

    public int cantidadProductos(){
        return productos.size();
    }

    public List<Producto> listarProductos() {
        return new ArrayList<>(productos.values());
    }

}
