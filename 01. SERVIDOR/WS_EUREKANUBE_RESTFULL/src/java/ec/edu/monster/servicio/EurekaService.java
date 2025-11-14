/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ec.edu.monster.servicio;

import ec.edu.monster.db.AccesoDB;
import ec.edu.monster.modelo.Auth;
import ec.edu.monster.modelo.Movimiento;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/**
 *
 * @author ckan1
 */
public class EurekaService {
    public Auth validarUsuario(String login, String password) {
    Connection cn = null;
    Auth usuario = null;
    
    try {
        // Encriptar la contraseña ingresada
        String passwordEncriptada = encriptarSHA256(password);
        
        cn = AccesoDB.getConnection();
        String sql = "SELECT chr_usucodigo, vch_usulogin, vch_usuestado " +
                     "FROM auth " +
                     "WHERE vch_usulogin = ? AND vch_usupassword = ? AND vch_usuestado = 'ACTIVO'";
        
        PreparedStatement pstm = cn.prepareStatement(sql);
        pstm.setString(1, login);
        pstm.setString(2, passwordEncriptada);
        
        ResultSet rs = pstm.executeQuery();
        
        if (rs.next()) {
            usuario = new Auth();
            usuario.setCodigo(rs.getString("chr_usucodigo"));
            usuario.setLogin(rs.getString("vch_usulogin"));
            usuario.setEstado(rs.getString("vch_usuestado"));
        }
        
        rs.close();
        pstm.close();
        
    } catch (SQLException e) {
        throw new RuntimeException("Error en el proceso de login: " + e.getMessage());
    } finally {
        try {
            if (cn != null) cn.close();
        } catch (Exception e) {
            // Manejo silencioso del error de cierre de conexión
        }
    }
    
    return usuario;
}

    // Método de encriptación SHA-256
    private String encriptarSHA256(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes(StandardCharsets.UTF_8));

            // Convertir el hash a representación hexadecimal
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }

            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException("Error de encriptación", e);
        }
    }
    
    public String convertirMovimientosAJSON(List<Movimiento> lista) {
        Gson gson = new GsonBuilder()
            .setDateFormat("yyyy-MM-dd") // Optional: format for dates
            .create();
        return gson.toJson(lista);
    }
    
    public List<Movimiento> leerMovimientos(String cuenta){
        Connection cn = null;
        List<Movimiento> lista = new ArrayList<Movimiento>();
        String sql = "SELECT \n"
                + " m.chr_cuencodigo cuenta, \n"
                + " m.int_movinumero nromov, \n"
                + " m.dtt_movifecha fecha, \n"
                + " t.vch_tipodescripcion tipo, \n"
                + " t.vch_tipoaccion accion, \n"
                + " m.dec_moviimporte importe \n"
                + "FROM tipomovimiento t INNER JOIN movimiento m \n"
                + "ON t.chr_tipocodigo = m.chr_tipocodigo \n"
                + "WHERE m.chr_cuencodigo = ? ORDER BY nromov";
        try{
            cn = AccesoDB.getConnection();
            System.out.println("Conexión establecida: " + (cn != null));

            PreparedStatement pstm = cn.prepareStatement(sql);
            pstm.setString(1, cuenta);
            ResultSet rs = pstm.executeQuery();
            while (rs.next()){
                Movimiento rec = new Movimiento();
                rec.setCuenta(rs.getString("cuenta"));
                rec.setNromov(rs.getInt("nromov"));
                rec.setFecha(rs.getDate("fecha"));
                rec.setTipo(rs.getString("tipo"));
                rec.setAccion(rs.getString("accion"));
                rec.setImporte(rs.getDouble("importe"));
                lista.add(rec);
            }
            rs.close();
        } catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        } finally{
            try {
                cn.close();
            } catch (Exception e){
            }
        }
        return lista;
    }
    
    public int registrarDeposito(String cuenta, double importe, String codEmp){
        Connection cn = null;
        try {
            //obtener la conexion
            cn = AccesoDB.getConnection();
            //habilitar la transaccion
            cn.setAutoCommit(false);
            //paso 1: leer datos de la cuenta
            String sql = "select dec_cuensaldo, int_cuencontmov "
                    + "from cuenta "
                    + "where chr_cuencodigo = ? and vch_cuenestado = 'ACTIVO'"
                    + "for update ";
            PreparedStatement pstm = cn.prepareStatement(sql);
            pstm.setString(1, cuenta);
            ResultSet rs = pstm.executeQuery();
            if (!rs.next()){
                return -1;//"ERROR, cuenta no existe, o no esta activa"
            }
            double saldo = rs.getDouble("dec_cuensaldo");
            int cont = rs.getInt("int_cuencontmov");
            rs.close();
            pstm.close();
            //paso 2: actualizar la cuenta
            saldo += importe;cont++;
            sql = "update cuenta "
                    + "set dec_cuensaldo = ?, "
                    + "int_cuencontmov = ? "
                    + "where chr_cuencodigo = ? and vch_cuenestado = 'ACTIVO'";
            pstm = cn.prepareStatement(sql);
            pstm.setDouble(1, saldo);
            pstm.setInt(2, cont);
            pstm.setString(3, cuenta);
            pstm.executeUpdate();
            pstm.close();
            //paso 3: Registrar movimientos
            sql = "insert into movimiento(chr_cuencodigo,"
                    + "int_movinumero,dtt_movifecha,chr_emplcodigo,chr_tipocodigo,"
                    + "dec_moviimporte) values(?,?,SYSDATE(),?,'003',?)";
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, cuenta);
            pstm.setInt(2, cont);
            pstm.setString(3, codEmp);
            pstm.setDouble(4, importe);
            pstm.executeUpdate();
            //Confirmar transaccion
            cn.commit();
            return 1;
        } catch (SQLException e){
            try {
                cn.rollback();
            }catch (Exception el){    
            }
            throw new RuntimeException(e.getMessage());
        } catch (Exception e){
            try {
                cn.rollback();
            } catch (Exception el){
            }
            throw new RuntimeException("ERROR, en el proceso registrar deposito, intentelo mas tarde.");
            } finally {
                try {
                    cn.close();
            } 
            catch (Exception e) {}
        }
    }
    
    public int registrarRetiro(String cuenta, double importe, String codEmp){
        Connection cn = null;
        try {
            //obtener la conexion
            cn = AccesoDB.getConnection();
            //habilitar la transaccion
            cn.setAutoCommit(false);
            //paso 1: leer datos de la cuenta
            String sql = "select dec_cuensaldo, int_cuencontmov "
                    + "from cuenta "
                    + "where chr_cuencodigo = ? and vch_cuenestado = 'ACTIVO'"
                    + "for update ";
            PreparedStatement pstm = cn.prepareStatement(sql);
            pstm.setString(1, cuenta);
            ResultSet rs = pstm.executeQuery();
            if (!rs.next()){
                return -1;//"ERROR, cuenta no existe, o no esta activa");
            }
            double saldo = rs.getDouble("dec_cuensaldo");
            int cont = rs.getInt("int_cuencontmov");
            rs.close();
            pstm.close();
            
            if (saldo < importe) {
                return -2;//"ERROR, saldo insuficiente para realizar el retiro.");
            }
            //paso 2: actualizar la cuenta
            saldo -= importe;cont++;
            sql = "update cuenta "
                    + "set dec_cuensaldo = ?, "
                    + "int_cuencontmov = ? "
                    + "where chr_cuencodigo = ? and vch_cuenestado = 'ACTIVO'";
            pstm = cn.prepareStatement(sql);
            pstm.setDouble(1, saldo);
            pstm.setInt(2, cont);
            pstm.setString(3, cuenta);
            pstm.executeUpdate();
            pstm.close();
            //paso 3: Registrar movimientos
            sql = "insert into movimiento(chr_cuencodigo,"
                    + "int_movinumero,dtt_movifecha,chr_emplcodigo,chr_tipocodigo,"
                    + "dec_moviimporte) values(?,?,SYSDATE(),?,'004',?)";
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, cuenta);
            pstm.setInt(2, cont);
            pstm.setString(3, codEmp);
            pstm.setDouble(4, importe);
            pstm.executeUpdate();
            //Confirmar transaccion
            cn.commit();
            System.out.println("llega aqui");
            return 1;
        } catch (SQLException e){
            try {
                cn.rollback();
            }catch (Exception el){    
            }
            throw new RuntimeException(e.getMessage());
        } catch (Exception e){
            try {
                cn.rollback();
            } catch (Exception el){
            }
            throw new RuntimeException("ERROR, en el proceso registrar deposito, intentelo mas tarde.");
            } finally {
                try {
                    cn.close();
            } 
            catch (Exception e) {}
        }
    }
    
    public int registrarTransferencia(String cuentaOrigen, String cuentaDestino, double importe, String codEmp) {
        Connection cn = null;
        try {
            // Obtener la conexión
            cn = AccesoDB.getConnection();
            // Habilitar la transacción
            cn.setAutoCommit(false);

            // Paso 1: Leer datos de la cuenta origen
            String sql = "select dec_cuensaldo, int_cuencontmov "
                       + "from cuenta "
                       + "where chr_cuencodigo = ? and vch_cuenestado = 'ACTIVO' "
                       + "for update";
            PreparedStatement pstm = cn.prepareStatement(sql);
            pstm.setString(1, cuentaOrigen);
            ResultSet rs = pstm.executeQuery();
            if (!rs.next()) {
                return -1;//throw new SQLException("ERROR, la cuenta de origen no existe o no está activa.");
            }
            double saldoOrigen = rs.getDouble("dec_cuensaldo");
            int contOrigen = rs.getInt("int_cuencontmov");
            rs.close();
            pstm.close();

            // Validar saldo suficiente en la cuenta origen
            if (saldoOrigen < importe) {
                return -2;//throw new SQLException("ERROR, saldo insuficiente en la cuenta de origen para realizar la transferencia.");
            }

            // Paso 2: Leer datos de la cuenta destino
            sql = "select dec_cuensaldo, int_cuencontmov "
                + "from cuenta "
                + "where chr_cuencodigo = ? and vch_cuenestado = 'ACTIVO' "
                + "for update";
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, cuentaDestino);
            rs = pstm.executeQuery();
            if (!rs.next()) {
                return -3;//("ERROR, la cuenta de destino no existe o no está activa.");
            }
            double saldoDestino = rs.getDouble("dec_cuensaldo");
            int contDestino = rs.getInt("int_cuencontmov");
            rs.close();
            pstm.close();

            // Paso 3: Actualizar la cuenta origen (retiro)
            saldoOrigen -= importe;
            contOrigen++;
            sql = "update cuenta "
                + "set dec_cuensaldo = ?, "
                + "int_cuencontmov = ? "
                + "where chr_cuencodigo = ? and vch_cuenestado = 'ACTIVO'";
            pstm = cn.prepareStatement(sql);
            pstm.setDouble(1, saldoOrigen);
            pstm.setInt(2, contOrigen);
            pstm.setString(3, cuentaOrigen);
            pstm.executeUpdate();
            pstm.close();

            // Paso 4: Actualizar la cuenta destino (depósito)
            saldoDestino += importe;
            contDestino++;
            sql = "update cuenta "
                + "set dec_cuensaldo = ?, "
                + "int_cuencontmov = ? "
                + "where chr_cuencodigo = ? and vch_cuenestado = 'ACTIVO'";
            pstm = cn.prepareStatement(sql);
            pstm.setDouble(1, saldoDestino);
            pstm.setInt(2, contDestino);
            pstm.setString(3, cuentaDestino);
            pstm.executeUpdate();
            pstm.close();

            // Paso 5: Registrar movimientos en la cuenta origen (retiro)
            sql = "insert into movimiento(chr_cuencodigo, int_movinumero, dtt_movifecha, chr_emplcodigo, chr_tipocodigo, dec_moviimporte) "
                + "values(?,?,SYSDATE(),?,'009',?)";
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, cuentaOrigen);
            pstm.setInt(2, contOrigen);
            pstm.setString(3, codEmp);
            pstm.setDouble(4, importe); // Monto negativo para indicar retiro
            pstm.executeUpdate();
            pstm.close();

            // Paso 6: Registrar movimientos en la cuenta destino (depósito)
            sql = "insert into movimiento(chr_cuencodigo, int_movinumero, dtt_movifecha, chr_emplcodigo, chr_tipocodigo, dec_moviimporte) "
                + "values(?,?,SYSDATE(),?,'008',?)";
            pstm = cn.prepareStatement(sql);
            pstm.setString(1, cuentaDestino);
            pstm.setInt(2, contDestino);
            pstm.setString(3, codEmp);
            pstm.setDouble(4, importe);
            pstm.executeUpdate();

            // Confirmar la transacción
            cn.commit();
            return 1;
        } catch (SQLException e) {
            try {
                if (cn != null) cn.rollback();
            } catch (Exception el) {
            }
            throw new RuntimeException(e.getMessage());
        } catch (Exception e) {
            try {
                if (cn != null) cn.rollback();
            } catch (Exception el) {
            }
            throw new RuntimeException("ERROR, en el proceso registrar transferencia, inténtelo más tarde.");
        } finally {
            try {
                if (cn != null) cn.close();
            } catch (Exception e) {
            }
        }
    }
}
