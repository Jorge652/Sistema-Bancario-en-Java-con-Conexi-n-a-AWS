/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ec.edu.monster.controlador;

import ec.edu.monster.modelo.EurekabankService;
import javax.ws.rs.ClientErrorException;
import javax.ws.rs.core.Response;

/**
 *
 * @author ckan1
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
