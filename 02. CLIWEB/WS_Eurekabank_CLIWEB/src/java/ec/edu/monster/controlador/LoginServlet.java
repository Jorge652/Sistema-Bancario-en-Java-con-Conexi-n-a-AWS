/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ec.edu.monster.controlador;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author ckan1
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private LoginControlador eurekabankService;

    @Override
    public void init() {
        this.eurekabankService = new LoginControlador();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String usuario = request.getParameter("usuario");
        String password = request.getParameter("password");

        // Validar credenciales
        boolean isAuthenticated = eurekabankService.login(usuario, password);

        if (isAuthenticated) {
            // Redirigir al menú principal
            response.sendRedirect("menu.jsp");
        } else {
            // Enviar mensaje de error y volver al login
            request.setAttribute("errorMessage", "Usuario o contraseña incorrectos.");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }
    
}
