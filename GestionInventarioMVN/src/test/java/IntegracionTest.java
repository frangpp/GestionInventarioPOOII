/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.duocuc.gestioninventariomvn.modelo.Producto;
import com.duocuc.gestioninventariomvn.modelo.Inventario;
import com.duocuc.gestioninventariomvn.vista.MenuPrincipal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de integración para verificar la comunicación entre MenuPrincipal e Inventario
 * y el flujo completo de la aplicación.
 *
 * @author franciscagoeppinger
 */
public class IntegracionTest {

    private MenuPrincipal menuPrincipal;
    private Inventario inventario;
    private final InputStream originalSystemIn = System.in;
    private final PrintStream originalSystemOut = System.out;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        inventario = new Inventario();
        menuPrincipal = new MenuPrincipal();
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setIn(originalSystemIn);
        System.setOut(originalSystemOut);
    }

    @Test
    public void testFlujoCompleto_AgregarYBuscarProducto() {
        // Simular entrada del usuario: agregar producto y luego buscarlo
        String simulatedInput = "1\n" +      // Opción 1: Agregar producto
                "R001\n" +    // Código
                "Camisa\n" +  // Nombre
                "Camisa de algodón blanca\n" + // Descripción
                "29.99\n" +   // Precio
                "25\n" +      // Stock
                "3\n" +       // Opción 3: Buscar producto
                "R001\n" +    // Código a buscar
                "5\n";        // Opción 5: Salir

        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        // Ejecutar el menú principal
        menuPrincipal.mostrarMenu();

        String output = outputStream.toString();

        // Verificar que el producto se agregó correctamente
        assertTrue(output.contains("Producto agregado exitosamente"));

        // Verificar que el producto se puede buscar
        assertTrue(output.contains("Camisa"));
        assertTrue(output.contains("29.99"));
        assertTrue(output.contains("25"));

        // Verificar que el inventario contiene el producto
        Producto productoEncontrado = inventario.buscarPorCodigo("R001");
        assertNotNull(productoEncontrado);
        assertEquals("Camisa", productoEncontrado.getNombre());
    }

    @Test
    public void testComunicacionMenuInventario_AgregarProducto() {
        // Crear un producto de ropa
        Producto camisa = new Producto("R002", "Blusa", "Blusa de seda elegante", 45.50, 12);

        // Verificar estado inicial del inventario
        assertTrue(inventario.estaVacio());

        // Simular que el menú agrega el producto al inventario
        boolean resultado = inventario.agregarProducto(camisa);

        // Verificar que la comunicación fue exitosa
        assertTrue(resultado);
        assertFalse(inventario.estaVacio());

        // Verificar que el producto está disponible a través del inventario
        Producto productoRecuperado = inventario.buscarPorCodigo("R002");
        assertNotNull(productoRecuperado);
        assertEquals("Blusa", productoRecuperado.getNombre());
        assertEquals(45.50, productoRecuperado.getPrecio());
        assertEquals(12, productoRecuperado.getCantidadStock());
    }

    @Test
    public void testComunicacionMenuInventario_EliminarProducto() {
        // Preparar datos: agregar productos al inventario
        Producto pantalon = new Producto("R003", "Pantalón", "Jeans azul clásico", 65.00, 8);
        Producto chaqueta = new Producto("R004", "Chaqueta", "Chaqueta de cuero", 120.00, 5);

        inventario.agregarProducto(pantalon);
        inventario.agregarProducto(chaqueta);

        // Verificar que ambos productos están en el inventario
        assertNotNull(inventario.buscarPorCodigo("R003"));
        assertNotNull(inventario.buscarPorCodigo("R004"));

        // Simular que el menú elimina un producto
        boolean resultado = inventario.eliminarProducto("R003");

        // Verificar que la eliminación fue exitosa
        assertTrue(resultado);
        assertNull(inventario.buscarPorCodigo("R003"));

        // Verificar que el otro producto sigue disponible
        assertNotNull(inventario.buscarPorCodigo("R004"));
        assertFalse(inventario.estaVacio());
    }

    @Test
    public void testFlujoCompleto_BuscarProductoInexistente() {
        // Simular entrada del usuario: buscar un producto que no existe
        String simulatedInput = "3\n" +       // Opción 3: Buscar producto
                "R999\n" +     // Código inexistente
                "5\n";         // Opción 5: Salir

        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        // Ejecutar el menú principal
        menuPrincipal.mostrarMenu();

        String output = outputStream.toString();

        // Verificar que el sistema maneja correctamente la búsqueda de producto inexistente
        assertTrue(output.contains("Producto no encontrado") ||
                output.contains("No existe") ||
                output.contains("No se encontró"));
    }

    @Test
    public void testComunicacionMenuInventario_ListarProductos() {
        // Agregar varios productos de ropa al inventario
        inventario.agregarProducto(new Producto("R005", "Vestido", "Vestido floral", 55.00, 10));
        inventario.agregarProducto(new Producto("R006", "Falda", "Falda plisada", 35.00, 15));
        inventario.agregarProducto(new Producto("R007", "Suéter", "Suéter de lana", 70.00, 6));

        // Simular entrada del usuario: listar todos los productos
        String simulatedInput = "2\n" +        // Opción 2: Listar productos
                "5\n";          // Opción 5: Salir

        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        // Ejecutar el menú principal
        menuPrincipal.mostrarMenu();

        String output = outputStream.toString();

        // Verificar que todos los productos aparecen en la lista
        assertTrue(output.contains("Vestido"));
        assertTrue(output.contains("Falda"));
        assertTrue(output.contains("Suéter"));
        assertTrue(output.contains("55.0") || output.contains("55.00"));
        assertTrue(output.contains("35.0") || output.contains("35.00"));
        assertTrue(output.contains("70.0") || output.contains("70.00"));
    }

    @Test
    public void testIntegridadDatos_ModificarProducto() {
        // Agregar producto inicial
        Producto zapatillas = new Producto("R008", "Zapatillas", "Zapatillas deportivas", 80.00, 20);
        inventario.agregarProducto(zapatillas);

        // Verificar datos iniciales
        Producto productoOriginal = inventario.buscarPorCodigo("R008");
        assertEquals(80.00, productoOriginal.getPrecio());
        assertEquals(20, productoOriginal.getCantidadStock());

        // Simular modificación de precio a través del menú
        productoOriginal.actualizarPrecio(75.00);
        productoOriginal.setCantidadStock(18);

        // Verificar que los cambios se reflejan correctamente
        Producto productoModificado = inventario.buscarPorCodigo("R008");
        assertEquals(75.00, productoModificado.getPrecio());
        assertEquals(18, productoModificado.getCantidadStock());

        // Verificar que es el mismo objeto (referencia)
        assertSame(productoOriginal, productoModificado);
    }

    @Test
    public void testEstadoConsistente_MultiplesOperaciones() {
        // Realizar múltiples operaciones para verificar consistencia
        assertTrue(inventario.estaVacio());

        // Agregar productos
        inventario.agregarProducto(new Producto("R009", "Camiseta", "Camiseta básica", 15.00, 30));
        inventario.agregarProducto(new Producto("R010", "Shorts", "Shorts de verano", 25.00, 20));

        assertFalse(inventario.estaVacio());

        // Buscar productos
        assertNotNull(inventario.buscarPorCodigo("R009"));
        assertNotNull(inventario.buscarPorCodigo("R010"));

        // Eliminar un producto
        assertTrue(inventario.eliminarProducto("R009"));
        assertNull(inventario.buscarPorCodigo("R009"));
        assertNotNull(inventario.buscarPorCodigo("R010"));

        // El inventario no debe estar vacío
        assertFalse(inventario.estaVacio());

        // Eliminar el último producto
        assertTrue(inventario.eliminarProducto("R010"));
        assertTrue(inventario.estaVacio());
    }
}
