/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ec.modelo.prueba;

import ec.edu.monster.modelo.Movimiento;
import ec.modelo.controlador.MovimientosControlador;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Jimena
 */
public class MovimientosControladorTest {
    
    public MovimientosControladorTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of obtenerMovimientos method, of class MovimientosControlador.
     */
    @Test
    public void testObtenerMovimientos() {
        System.out.println("obtenerMovimientos");
        String cuenta = "";
        MovimientosControlador instance = new MovimientosControlador();
        List<Movimiento> expResult = null;
        List<Movimiento> result = instance.obtenerMovimientos(cuenta);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
