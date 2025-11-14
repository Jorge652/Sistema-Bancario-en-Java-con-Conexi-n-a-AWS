/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ec.edu.monster.prueba;

import ec.edu.monster.servicio.EurekaService;

/**
 *
 * @author ckan1
 */
public class PruebaTransferencia {
    public static void main(String[] args) {
        try {
            String cuentaOrigen = "00100001";
            String cuentaDestino = "00100002";
            double importe = 100;
            String codEmp = "0001";
            EurekaService service = new EurekaService();
            service.registrarTransferencia(cuentaOrigen, cuentaDestino, importe, codEmp);
            System.out.println("Proceso ok");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
