/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.duocuc.gestioninventariomvn.modelo.Producto;
import com.duocuc.gestioninventariomvn.modelo.Inventario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author franciscagoeppinger
 */
public class ProductoTest {

    private Producto producto;
    private Inventario inventario;
    private Producto producto1;
    private Producto producto2;

    @BeforeEach
    void setUp() {
        producto = new Producto("R001", "Camisa", "Camisa de algodón manga larga", 29.99, 25);
        inventario = new Inventario();
        producto1 = new Producto("R001", "Camisa", "Camisa casual de algodón", 35.0, 20);
        producto2 = new Producto("R002", "Pantalón", "Pantalón jeans azul", 45.0, 15);
    }

    @Test
    void testConstructor() {
        assertEquals("R001", producto.getCodigo());
        assertEquals("Camisa", producto.getNombre());
        assertEquals("Camisa de algodón manga larga", producto.getDescripcion());
        assertEquals(29.99, producto.getPrecio());
        assertEquals(25, producto.getCantidadStock());
    }

    @Test
    void testGettersYSetters() {
        producto.setCodigo("R002");
        assertEquals("R002", producto.getCodigo());

        producto.setNombre("Vestido");
        assertEquals("Vestido", producto.getNombre());

        producto.setDescripcion("Vestido floral de verano");
        assertEquals("Vestido floral de verano", producto.getDescripcion());

        producto.setPrecio(65.99);
        assertEquals(65.99, producto.getPrecio());

        producto.setCantidadStock(12);
        assertEquals(12, producto.getCantidadStock());
    }

    @Test
    void testActualizarPrecio() {
        double nuevoPrecio = 39.99;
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
        String expected = "Código: R001 | Nombre: Camisa | Descripción: Camisa de algodón manga larga | Precio: $29.99 | Stock: 25";
        assertEquals(expected, producto.toString());
    }

    @Test
    void testToStringConValoresModificados() {
        producto.setCodigo("R003");
        producto.setNombre("Chaqueta");
        producto.setDescripcion("Chaqueta de cuero negro");
        producto.setPrecio(89.99);
        producto.setCantidadStock(8);

        String expected = "Código: R003 | Nombre: Chaqueta | Descripción: Chaqueta de cuero negro | Precio: $89.99 | Stock: 8";
        assertEquals(expected, producto.toString());
    }

    @Test
    public void testAgregarProducto_Valido() {
        // Verificar que un producto válido se agrega correctamente
        boolean resultado = inventario.agregarProducto(producto1);

        assertTrue(resultado);
        // Verificar que el inventario ya no está vacío
        assertFalse(inventario.estaVacio());
        // Verificar que el producto se puede buscar
        Producto encontrado = inventario.buscarPorCodigo("R001");
        assertNotNull(encontrado);
    }

    @Test
    public void testAgregarProducto_Duplicado() {
        // Verificar que no se puede agregar un producto con ID duplicado
        inventario.agregarProducto(producto1);
        Producto productoDuplicado = new Producto("R001", "Blusa", "Blusa de seda", 55.0, 10);

        boolean resultado = inventario.agregarProducto(productoDuplicado);

        assertFalse(resultado);
        // Verificar que el producto original no fue reemplazado
        Producto original = inventario.buscarPorCodigo("R001");
        assertEquals("Camisa", original.getNombre());
    }

    @Test
    public void testEliminarProducto_Existente() {
        // Verificar que se puede eliminar un producto existente
        inventario.agregarProducto(producto1);

        boolean resultado = inventario.eliminarProducto("R001");

        assertTrue(resultado);
        assertTrue(inventario.estaVacio());
        assertNull(inventario.buscarPorCodigo("R001"));
    }

    @Test
    public void testEliminarProducto_Inexistente() {
        // Verificar que al eliminar un ID que no existe, retorne false
        inventario.agregarProducto(producto1);

        boolean resultado = inventario.eliminarProducto("R999");

        assertFalse(resultado);
        assertFalse(inventario.estaVacio());
        assertNotNull(inventario.buscarPorCodigo("R001"));
    }

    @Test
    public void testBuscarProductoPorId_Existente() {
        // Verificar que encuentra un producto por su ID
        inventario.agregarProducto(producto1);
        inventario.agregarProducto(producto2);

        Producto encontrado = inventario.buscarPorCodigo("R001");

        assertNotNull(encontrado);
        assertEquals("R001", encontrado.getCodigo());
        assertEquals("Camisa", encontrado.getNombre());
        assertEquals("Camisa casual de algodón", encontrado.getDescripcion());
        assertEquals(35.0, encontrado.getPrecio());
        assertEquals(20, encontrado.getCantidadStock());
    }

    @Test
    public void testBuscarProductoPorId_NoExistente() {
        // Verificar que retorna null cuando el producto no existe
        inventario.agregarProducto(producto1);

        Producto encontrado = inventario.buscarPorCodigo("R999");

        assertNull(encontrado);
    }

    @Test
    public void testBuscarProductoPorNombre_Existente() {
        // Verificar que encuentra productos por nombre
        inventario.agregarProducto(producto1);
        inventario.agregarProducto(producto2);

        List<Producto> resultados = inventario.buscarPorNombre("Camisa");

        assertNotNull(resultados);
        assertFalse(resultados.isEmpty());
        assertTrue(resultados.stream().anyMatch(p -> p.getCodigo().equals("R001")));
    }

    @Test
    public void testBuscarProductoPorNombre_NoExistente() {
        // Verificar comportamiento cuando no encuentra productos por nombre
        inventario.agregarProducto(producto1);

        List<Producto> resultados = inventario.buscarPorNombre("Zapatos");

        assertNotNull(resultados);
        assertTrue(resultados.isEmpty());
    }

    @Test
    public void testBuscarProductoPorNombre_ParametroNulo() {
        // Verificar comportamiento con parámetro nulo
        inventario.agregarProducto(producto1);

        List<Producto> resultados = inventario.buscarPorNombre(null);

        assertNotNull(resultados);
        assertTrue(resultados.isEmpty());
    }
}