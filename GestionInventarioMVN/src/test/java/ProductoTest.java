/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.duocuc.gestioninventariomvn.modelo.Producto;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


/**
 *
 * @author franciscagoeppinger
 */
public class ProductoTest {

    private Producto producto;

    @BeforeEach
    void setUp() {
        producto = new Producto("P001", "Laptop", "Laptop HP 15 pulgadas", 599.99, 10);
    }

    @Test
    void testConstructor() {
        assertEquals("P001", producto.getCodigo());
        assertEquals("Laptop", producto.getNombre());
        assertEquals("Laptop HP 15 pulgadas", producto.getDescripcion());
        assertEquals(599.99, producto.getPrecio());
        assertEquals(10, producto.getCantidadStock());
    }

    @Test
    void testGettersYSetters() {
        producto.setCodigo("P002");
        assertEquals("P002", producto.getCodigo());

        producto.setNombre("Mouse");
        assertEquals("Mouse", producto.getNombre());

        producto.setDescripcion("Mouse inalámbrico");
        assertEquals("Mouse inalámbrico", producto.getDescripcion());

        producto.setPrecio(29.99);
        assertEquals(29.99, producto.getPrecio());

        producto.setCantidadStock(50);
        assertEquals(50, producto.getCantidadStock());
    }

    @Test
    void testActualizarPrecio() {
        double nuevoPrecio = 699.99;
        producto.actualizarPrecio(nuevoPrecio);
        assertEquals(nuevoPrecio, producto.getPrecio());
    }

    @Test
    void testActualizarPrecioConCero() {
        producto.actualizarPrecio(0.0);
        assertEquals(0.0, producto.getPrecio());
    }

    @Test
    void testToString() {
        String expected = "Código: P001 | Nombre: Laptop | Descripción: Laptop HP 15 pulgadas | Precio: $599.99 | Stock: 10";
        assertEquals(expected, producto.toString());
    }

    @Test
    void testToStringConValoresModificados() {
        producto.setCodigo("P999");
        producto.setNombre("Teclado");
        producto.setDescripcion("Teclado mecánico");
        producto.setPrecio(89.99);
        producto.setCantidadStock(25);

        String expected = "Código: P999 | Nombre: Teclado | Descripción: Teclado mecánico | Precio: $89.99 | Stock: 25";
        assertEquals(expected, producto.toString());
    }
}
