/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ec.edu.monster.ws;

import ec.edu.monster.modelo.Auth;
import ec.edu.monster.modelo.Movimiento;
import ec.edu.monster.servicio.EurekaService;
import java.util.List;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PUT;
import javax.ws.rs.PathParam;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * REST Web Service
 *
 * @author ckan1
 */
@Path("eureka")
public class EurekaResource {

    @Context
    private UriInfo context;

    /**
     * Creates a new instance of GenericResource
     */
    public EurekaResource() {
    }

    @GET
    @Path("/movimientos/{cuenta}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMovimientos(@PathParam("cuenta") String cuenta) {
        List<Movimiento> lista;
        try {
            EurekaService service = new EurekaService();
            lista = service.leerMovimientos(cuenta);
            if (lista.isEmpty()) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\":\"No se encontraron movimientos para esta cuenta: " + cuenta + "\"}")
                        .build();
            }

            // Convierte los movimientos a JSON
            String movimientosJSON = service.convertirMovimientosAJSON(lista);

            return Response.ok(movimientosJSON).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        }
    }

    @POST
    @Path("/deposito")
    @Produces(MediaType.APPLICATION_JSON)
    public Response registrarDeposito(
        @QueryParam("cuenta") String cuenta, 
        @QueryParam("importe") double importe
    ) {
        try {
            EurekaService service = new EurekaService();
            String codEmp = "0002";
            int resultado;
            resultado = service.registrarDeposito(cuenta, importe, codEmp);

            String jsonRespuesta = "{\"estado\":1,\"mensaje\":\"Depósito registrado exitosamente\"}";
            if (resultado == -1){
                jsonRespuesta = "{\"estado\":-1,\"mensaje\":\"La cuenta no existe o no esta activada.\"}";
            }
            return Response.ok(jsonRespuesta).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"Ocurrió un error inesperado. Inténtelo más tarde.\"}")
                    .build();
        }
    }
    
    @POST
    @Path("/retiro")
    @Produces(MediaType.APPLICATION_JSON)
    public Response registrarRetiro(
        @QueryParam("cuenta") String cuenta, 
        @QueryParam("importe") double importe
    ) {
        try {
            EurekaService service = new EurekaService();
            String codEmp = "0002";
            System.out.println("Cuenta: " + cuenta + ", Importe: " + importe);

            int resultado;
            resultado = service.registrarRetiro(cuenta, importe, codEmp);
            System.out.println(resultado);

            String jsonRespuesta = "{\"estado\":1,\"mensaje\":\"Retiro registrado exitosamente\"}";
            if (resultado == -1){
                jsonRespuesta = "{\"estado\":-1,\"mensaje\":\"La cuenta no existe o no esta activada.\"}";
            } else if (resultado == -2){
                jsonRespuesta = "{\"estado\":-2,\"mensaje\":\"La cuenta no tiene fondos para el retiro.\"}";
            }
            return Response.ok(jsonRespuesta).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"Ocurrió un error inesperado. Inténtelo más tarde.\"}")
                    .build();
        }
    }
    
    @POST
    @Path("/transferencia")
    @Produces(MediaType.APPLICATION_JSON)
    public Response registrarTransferencia(
        @QueryParam("cuentaOrigen") String cuentaOrigen,
        @QueryParam("cuentaDestino") String cuentaDestino,
        @QueryParam("importe") double importe
    ) {
        try {
            EurekaService service = new EurekaService();
            String codEmp = "0002";
            int resultado;
            resultado = service.registrarTransferencia(cuentaOrigen, cuentaDestino, importe, codEmp);
            String jsonRespuesta = "{\"estado\":1,\"mensaje\":\"Depósito registrado exitosamente\"}";
            if (resultado == -1){
                jsonRespuesta = "{\"estado\":-1,\"mensaje\":\"La cuenta de origen no existe o no esta activada.\"}";
            } else if (resultado == -2){
                jsonRespuesta = "{\"estado\":-2,\"mensaje\":\"La cuenta de origen no tiene fondos para la transferencia.\"}";
            } else if (resultado == -3){
                jsonRespuesta = "{\"estado\":-3,\"mensaje\":\"La cuenta de destino no existe o no esta activada.\"}";
            }
            
            return Response.ok(jsonRespuesta).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"Ocurrió un error inesperado. Inténtelo más tarde.\"}")
                    .build();
        }
    }

    
    @POST
    @Path("/login")
    //@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(
        @QueryParam("usuario") String login, 
        @QueryParam("password") String password
    ) {
        try {
            EurekaService service = new EurekaService();
            Auth usuario = service.validarUsuario(login, password);

            if (usuario != null) {
                String jsonRespuesta = "{\"codigo\":\"" + usuario.getCodigo() + 
                                        "\",\"usuario\":\"" + usuario.getLogin() + 
                                        "\",\"estado\":\"" + usuario.getEstado() + "\"}";
                return Response.ok(jsonRespuesta).build();
            } else {
                return Response.status(Response.Status.UNAUTHORIZED)
                        .entity("{\"error\":\"Credenciales inválidas\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        }
    }
}
