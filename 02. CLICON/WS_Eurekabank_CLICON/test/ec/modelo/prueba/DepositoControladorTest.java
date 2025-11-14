/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ec.modelo.prueba;

import ec.modelo.controlador.EurekabankControlador;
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
public class DepositoControladorTest {
    
    public DepositoControladorTest() {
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
     * Test of registrarDeposito method, of class EurekabankControlador.
     */
    @Test
    public void testRegistrarDeposito() {
        System.out.println("registrarDeposito");
        String cuenta = "00100001";
        double importe = 0.10;
        EurekabankControlador instance = new EurekabankControlador();
        String expResult = "";
        String result = instance.registrarDeposito(cuenta, importe);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
