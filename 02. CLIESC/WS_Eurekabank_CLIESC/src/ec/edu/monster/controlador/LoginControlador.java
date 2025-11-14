/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.monster.controlador;

import ec.edu.monster.modelo.EurekabankService;
import javax.ws.rs.ClientErrorException;
import javax.ws.rs.core.Response;

/**
 *
 * @author Jimena
 */
public class LoginControlador {
    private EurekabankService eurekabankService;

    public LoginControlador() {
        this.eurekabankService = new EurekabankService();
    }

    public boolean login(String usuario, String password) {
        try {
            // Llamar al método login del servicio
            Response response = this.eurekabankService.login(usuario, password);
            // Verificar la respuesta del servicio
            if (response.getStatus() == 200) {
                return true;
            } else {
                return false;
            }
        } catch (ClientErrorException e) {
            // Manejar los errores de cliente
            System.out.println("Error de cliente: " + e.getMessage());
        } catch (Exception e) {
            // Manejar otros tipos de errores
            System.out.println("Error inesperado: " + e.getMessage());
        }
        return false;
    }

    
}
