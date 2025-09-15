/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.duocuc.gestioninventariomvn.vista;

import com.duocuc.gestioninventariomvn.modelo.Inventario;
import com.duocuc.gestioninventariomvn.modelo.Producto;

import java.util.List;
import java.util.Scanner;

/**
 *
 * @author franciscagoeppinger
 */
public class MenuPrincipal {
    private Inventario i;
    private Scanner s;

    public MenuPrincipal(){
        i=new Inventario();
        s=new Scanner(System.in);
    }

    public void mostrarMenu(){
        int opcion;
        do {
            System.out.println("----- Menú Principal -----");
            System.out.println("1. Agregar Producto");
            System.out.println("2. Eliminar Producto");
            System.out.println("3. Buscar Producto por Código");
            System.out.println("4. Buscar Producto por Nombre");
            System.out.println("5. Listado de Productos");
            System.out.println("6. Actualizar Producto");
            System.out.println("7. Generar Reporte");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opción: ");
            try {
                opcion = s.nextInt();
                s.nextLine();
            } catch (Exception e) {
                System.out.println("Opción inválida. Intente de nuevo.");
                s.nextLine();
                opcion = 0;//vuelve al menu
            }

            switch (opcion) {
                case 1:
                    agregarProducto();
                    break;
                case 2:
                    elimanarProducto();
                    break;
                case 3:
                    buscarPorCodigo();
                    break;
                case 4:
                    buscarPorNombre();
                    break;
                case 5:
                    listarProductos();
                    break;
                case 6:
                    actualizarProducto();
                    break;
                case 7:
                    i.hacerInforme();
                    break;
                case 8:
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion < 1 || opcion > 8);
    }

    private void agregarProducto() {
        System.out.println("Codigo: ");
        String codigo = s.nextLine();
        System.out.println("Nombre: ");
        String nombre = s.nextLine();
        System.out.println("Descripcion: ");
        String descripcion = s.nextLine();
        System.out.println("Precio: ");
        double precio = s.nextDouble();
        System.out.println("Cantidad en Stock: ");
        int cantidadStock = s.nextInt();
        s.nextLine();

        Producto producto = new Producto(codigo, nombre, descripcion, precio, cantidadStock);
        if (i.agregarProducto(producto)) {
            System.out.println("Producto agregado exitosamente.");
        } else {
            System.out.println("Error: no se pudo agregar el producto (" + codigo + ").");
        }
    }

    private void elimanarProducto() {
        System.out.println("Ingrese el código del producto a eliminar: ");
        String codigo = s.nextLine();
        if (i.eliminarProducto(codigo)) {
            System.out.println("Producto eliminado exitosamente.");
        } else {
            System.out.println("Error: no se pudo eliminar el producto (" + codigo + ").");
        }
    }

    private void buscarPorCodigo() {
        System.out.println("Ingrese el código del producto a buscar: ");
        String codigo = s.nextLine();
        Producto p = i.buscarPorCodigo(codigo);
        if (p != null) {
            System.out.println("Producto encontrado: " + p);
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    private void buscarPorNombre() {
        System.out.println("Ingrese el nombre del producto a buscar: ");
        String nombre = s.nextLine();
        var resultados = i.buscarPorNombre(nombre);
        if (!resultados.isEmpty()) {
            System.out.println("Productos encontrados:");
            for (Producto p : resultados) {
                System.out.println(p);
            }
        } else {
            System.out.println("No se encontraron productos con ese nombre.");
        }
    }

    private void listarProductos() {
        List<Producto> productos = i.listarProductos();
        if (productos.isEmpty()) {
            System.out.println("Inventario vacío.");
        } else {
            for (Producto p : productos) {
                System.out.println(p);
            }
        }
    }

    private void actualizarProducto() {
        System.out.println("Ingrese el código del producto a actualizar: ");
        String codigo = s.nextLine();
        System.out.println("Nuevo precio: ");
        double nuevoPrecio = s.nextDouble();
        System.out.println("Nueva cantidad en stock: ");
        int nuevaCantidad = s.nextInt();
        s.nextLine();

        if (i.actualizarProducto(codigo, nuevoPrecio, nuevaCantidad)) {
            System.out.println("Producto actualizado exitosamente.");
        } else {
            System.out.println("Error: no se pudo actualizar el producto (" + codigo + ").");
        }
    }

}
