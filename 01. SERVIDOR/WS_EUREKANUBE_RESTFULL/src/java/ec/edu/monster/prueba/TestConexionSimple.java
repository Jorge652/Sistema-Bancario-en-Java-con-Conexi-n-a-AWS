/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ec.edu.monster.prueba;

/**
 *
 * @author User
 */

import ec.edu.monster.db.AccesoDB;
import java.sql.Connection;

public class TestConexionSimple {
    
    public static void main(String[] args) {
        try {
            System.out.println("Probando conexión a AWS RDS...");
            Connection cn = AccesoDB.getConnection();
            System.out.println("¡Conexión exitosa!");
            cn.close(); // Cerrar la conexión
        } catch (Exception e) {
            System.err.println("Error al conectar: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
