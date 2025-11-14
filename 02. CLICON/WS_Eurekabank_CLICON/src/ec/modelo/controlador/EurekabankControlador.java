/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.modelo.controlador;
import javax.ws.rs.ClientErrorException;
import javax.ws.rs.core.Response;
import ec.edu.monster.modelo.EurekabankService;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/**
 *
 * @author Jimena
 */
public class EurekabankControlador {
    private EurekabankService eurekabankService; 

    public EurekabankControlador() {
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
                return "Error al registrar la transferencia: " + errorMensaje;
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
                return "Error al registrar el retiro: " + errorMensaje;
            }
        } catch (Exception e) {
            // Manejo de excepciones inesperadas
            return "Error inesperado: " + e.getMessage();
        }
    }
}
