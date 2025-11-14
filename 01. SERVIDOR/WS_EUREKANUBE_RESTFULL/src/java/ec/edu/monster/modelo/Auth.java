/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ec.edu.monster.modelo;

/**
 *
 * @author ckan1
 */
public class Auth {
    private String codigo;
    private String login;
    private String estado;

    // Getters y setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
