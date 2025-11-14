/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ec.edu.monster.controlador;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import ec.edu.monster.modelo.EurekabankService;
import javax.ws.rs.core.Response;

/**
 *
 * @author ckan1
 */
public class DepositoControlador {
    private EurekabankService eurekabankService; 

    public DepositoControlador() {
        this.eurekabankService = new EurekabankService(); 
    }

    public String registrarDeposito(String cuenta, double importe) {
        try {
            Response response = eurekabankService.registrarDeposito(cuenta, importe);
            if (response.getStatus() == 200) {
                String jsonResponse = response.readEntity(String.class);
                JsonObject jsonObject = JsonParser.parseString(jsonResponse).getAsJsonObject();
                String mensaje = jsonObject.get("mensaje").getAsString();
                return mensaje;
            } else {
                // Procesar JSON de error
                String errorResponse = response.readEntity(String.class);
                JsonObject jsonObject = JsonParser.parseString(errorResponse).getAsJsonObject();
                String errorMensaje = jsonObject.get("error").getAsString();
                return "Error al registrar el depósito: " + errorMensaje;
            }
        } catch (Exception e) {
            // Manejo de excepciones inesperadas
            return "Error inesperado: " + e.getMessage();
        }
    }
    
    public String registrarTransferencia(String cuentaOrigen, String cuentaDestino, double importe) {
        try {
            Response response = eurekabankService.registrarTransferencia(cuentaOrigen, cuentaDestino, importe);
            if (response.getStatus() == 200) {
                String jsonResponse = response.readEntity(String.class);
                JsonObject jsonObject = JsonParser.parseString(jsonResponse).getAsJsonObject();
                String mensaje = jsonObject.get("mensaje").getAsString();
                return mensaje;
            } else {
                // Procesar JSON de error
                String errorResponse = response.readEntity(String.class);
                JsonObject jsonObject = JsonParser.parseString(errorResponse).getAsJsonObject();
                String errorMensaje = jsonObject.get("error").getAsString();
                return "Error al registrar el depósito: " + errorMensaje;
            }
        } catch (Exception e) {
            // Manejo de excepciones inesperadas
            return "Error inesperado: " + e.getMessage();
        }
    }
    
    public String registrarRetiro(String cuenta, double importe) {
        try {
            Response response = eurekabankService.registrarRetiro(cuenta, importe);
            if (response.getStatus() == 200) {
                String jsonResponse = response.readEntity(String.class);
                JsonObject jsonObject = JsonParser.parseString(jsonResponse).getAsJsonObject();
                String mensaje = jsonObject.get("mensaje").getAsString();
                return mensaje;
            } else {
                // Procesar JSON de error
                String errorResponse = response.readEntity(String.class);
                JsonObject jsonObject = JsonParser.parseString(errorResponse).getAsJsonObject();
                String errorMensaje = jsonObject.get("error").getAsString();
                return "Error al registrar el depósito: " + errorMensaje;
            }
        } catch (Exception e) {
            // Manejo de excepciones inesperadas
            return "Error inesperado: " + e.getMessage();
        }
    }
}
