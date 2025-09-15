/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.duocuc.gestioninventariomvn.modelo.Inventario;
import com.duocuc.gestioninventariomvn.modelo.Producto;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author franciscagoeppinger
 */
public class ProductoInventarioIntegrationTest {

    private Inventario inventario;
    private Producto producto1;
    private Producto producto2;

    public ProductoInventarioIntegrationTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    @BeforeEach
    public void setUp() {
        inventario = new Inventario();
        producto1 = new Producto("P001", "Laptop", "Laptop Gaming", 1500.0, 10);
        producto2 = new Producto("P002", "Mouse", "Mouse inalámbrico", 25.0, 50);
    }

    @Test
    public void testAgregarProductoYVerificarEstadoInventario() {
        // Documentar: "Producto agregado correctamente - Inventario incrementa en 1"
        int cantidadInicial = inventario.listarProductos().size();

        boolean agregado = inventario.agregarProducto(producto1);

        assertTrue(agregado);
        assertEquals(cantidadInicial + 1, inventario.listarProductos().size());
        assertNotNull(inventario.buscarPorCodigo("P001"));
    }

    @Test
    public void testBuscarProductoExistenteYNoExistente() {
        // Documentar: "Búsqueda retorna producto correcto - Producto inexistente retorna null"
        inventario.agregarProducto(producto1);

        Producto encontrado = inventario.buscarPorCodigo("P001");
        assertNotNull(encontrado);
        assertEquals("Laptop", encontrado.getNombre());
        assertEquals(1500.0, encontrado.getPrecio());

        Producto noEncontrado = inventario.buscarPorCodigo("P999");
        assertNull(noEncontrado);
    }

    @Test
    public void testEliminarProductoYVerificarEstadoInventario() {
        // Documentar: "Producto eliminado - Inventario decrece en 1 - Código ya no existe"
        inventario.agregarProducto(producto1);
        inventario.agregarProducto(producto2);
        int cantidadInicial = inventario.listarProductos().size();

        boolean eliminado = inventario.eliminarProducto("P001");

        assertTrue(eliminado);
        assertEquals(cantidadInicial - 1, inventario.listarProductos().size());
        assertNull(inventario.buscarPorCodigo("P001"));
        assertNotNull(inventario.buscarPorCodigo("P002"));
    }

    @Test
    public void testFlujoCompletoAgregarBuscarActualizarEliminar() {
        // Documentar: "Flujo completo funciona correctamente - Estado consistente en cada paso"

        // 1. Agregar producto
        assertTrue(inventario.agregarProducto(producto1));
        assertEquals(1, inventario.listarProductos().size());

        // 2. Buscar producto
        Producto encontrado = inventario.buscarPorCodigo("P001");
        assertNotNull(encontrado);
        assertEquals("Laptop", encontrado.getNombre());

        // 3. Actualizar precio del producto
        encontrado.actualizarPrecio(1600.0);
        assertEquals(1600.0, inventario.buscarPorCodigo("P001").getPrecio());

        // 4. Eliminar producto
        assertTrue(inventario.eliminarProducto("P001"));
        assertEquals(0, inventario.listarProductos().size());
        assertNull(inventario.buscarPorCodigo("P001"));
    }

    @Test
    public void testManejoErroresProductoNuloCodigoDuplicado() {
        // Documentar: "Sistema maneja correctamente casos de error - Estado no se corrompe"

        // Agregar producto nulo
        boolean agregadoNulo = inventario.agregarProducto(null);
        assertFalse(agregadoNulo);
        assertEquals(0, inventario.listarProductos().size());

        // Agregar producto válido
        assertTrue(inventario.agregarProducto(producto1));
        assertEquals(1, inventario.listarProductos().size());

        // Intentar agregar producto con código duplicado
        Producto productoDuplicado = new Producto("P001", "Tablet", "Tablet Android", 300.0, 5);
        boolean agregadoDuplicado = inventario.agregarProducto(productoDuplicado);
        assertFalse(agregadoDuplicado);
        assertEquals(1, inventario.listarProductos().size());

        // Verificar que el producto original no fue modificado
        Producto original = inventario.buscarPorCodigo("P001");
        assertEquals("Laptop", original.getNombre());
        assertEquals(1500.0, original.getPrecio());

        // Eliminar producto con código inexistente
        boolean eliminadoInexistente = inventario.eliminarProducto("P999");
        assertFalse(eliminadoInexistente);
        assertEquals(1, inventario.listarProductos().size());
    }

    @Test
    public void testConsistenciaEstadoInventarioDespuesOperacionesMultiples() {
        // Agregar múltiples productos
        inventario.agregarProducto(producto1);
        inventario.agregarProducto(producto2);

        List<Producto> productos = inventario.listarProductos();
        assertEquals(2, productos.size());

        // Verificar que ambos productos están presentes
        assertTrue(productos.stream().anyMatch(p -> p.getCodigo().equals("P001")));
        assertTrue(productos.stream().anyMatch(p -> p.getCodigo().equals("P002")));

        // Eliminar uno y verificar estado
        inventario.eliminarProducto("P001");
        productos = inventario.listarProductos();
        assertEquals(1, productos.size());
        assertEquals("P002", productos.get(0).getCodigo());
    }
}
