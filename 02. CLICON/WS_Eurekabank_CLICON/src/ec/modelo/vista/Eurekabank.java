/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.modelo.vista;

import ec.edu.monster.modelo.Movimiento;
import ec.modelo.controlador.EurekabankControlador;
import ec.modelo.controlador.LoginControlador;
import ec.modelo.controlador.MovimientosControlador;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Jimena
 */
public class Eurekabank {
    public void menuApp(){
        boolean loggedIn = false;
        Scanner scanner = new Scanner(System.in);
        LoginControlador loginControlador = new LoginControlador();
        EurekabankControlador deposito = new EurekabankControlador();
        MovimientosControlador movimiento = new MovimientosControlador();
        while(true){
            System.out.println("----- Menú Principal -----");
            System.out.println("1. Iniciar Sesión");
            System.out.println("2. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer
            
            if (opcion == 1) {
                System.out.print("Ingrese usuario: ");
                String usuario = scanner.nextLine();
                System.out.print("Ingrese contraseña: ");
                String contrasena = scanner.nextLine();

                loggedIn = loginControlador.login(usuario, contrasena);
                if(loggedIn){
                   System.out.println("Inicio de Sesión exitoso");
                   while(true){
                    System.out.println("----- Eurekabank -----");
                    System.out.println("1. Consulta");
                    System.out.println("2. Depósito");
                    System.out.println("3. Transferencia");
                    System.out.println("4. Retiro");
                    System.out.println("5. Salir");
                    System.out.print("Seleccione una opción: ");
                    int conversionOpcion = scanner.nextInt();
                    scanner.nextLine();

                    switch (conversionOpcion) {
                        case 1:                           
                            System.out.print("Ingrese la Cuenta: ");
                            String cuenta1 = scanner.nextLine();
                            try {
                                // Intentar obtener los movimientos
                                List<Movimiento> listMov = movimiento.obtenerMovimientos(cuenta1);

                                // Imprimir los movimientos
                                for (Movimiento r : listMov) {
                                    System.out.println(r.getCuenta() + " - " + r.getNromov() + " - " + r.getFecha() + 
                                                       " - " + r.getTipo() + " - " + r.getAccion() + " - " + r.getImporte());
                                }
                            } catch (RuntimeException e) {
                                // Manejar la excepción y mostrar el mensaje de error
                                System.out.println(e.getMessage());
                            }
                                                
                            break;
                        case 2:
                            System.out.print("Ingrese la Cuenta: ");
                            String cuenta = scanner.nextLine();
                            System.out.print("Ingrese importe: ");
                            Double importe = scanner.nextDouble();
                            scanner.nextLine(); // Limpia el buffer
                            String resultado = deposito.registrarDeposito(cuenta,importe);
                            System.out.println(resultado);
                            break;
                        case 3:
                            System.out.print("Ingrese la Cuenta de Origen: ");
                            String cuentaO = scanner.nextLine();
                            System.out.print("Ingrese la Cuenta de Destino: ");
                            String cuentaD = scanner.nextLine();
                            System.out.print("Ingrese importe: ");
                            Double importe2 = scanner.nextDouble();
                            scanner.nextLine(); // Limpia el buffer
                            if (cuentaO.equals(cuentaD)){
                                System.out.println("El número de cuenta no puede ser igual");
                                break;
                            }
                            String resultado2 = deposito.registrarTransferencia(cuentaO,cuentaD,importe2);
                            System.out.println(resultado2);
                            break;
                        case 4:
                            System.out.print("Ingrese la Cuenta: ");
                            String cuenta3 = scanner.nextLine();
                            System.out.print("Ingrese importe: ");
                            Double importe3 = scanner.nextDouble();
                            scanner.nextLine(); // Limpia el buffer
                            String resultado3 = deposito.registrarRetiro(cuenta3,importe3);
                            System.out.println(resultado3);
                            break;
                        case 5:
                            System.out.println("Adios!.");
                            scanner.close(); // Cierra el scanner al final
                            return; // Termina el programa
                        default:
                            System.out.println("Opción no válida.");
                            break;
                    }
                }
                }else{
                   System.out.println("Login Fallido");
                }
                 
            }else if (opcion == 2) {
                System.out.println("Saliendo...");
                break;
            } else {
                System.out.println("Opción no válida.");
            }

        }
    }
}
