<%-- 
    Document   : menu
    Created on : 12-ene-2025, 15:29:56
    Author     : ckan1
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>EUREKABANK - Menú Principal</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
    <div class="background">
        <div class="menu-container">
            <h1>EUREKABANK</h1>
            <form action="AccionServlet" method="POST">
                <button type="submit" name="accion" value="consulta">Consulta</button>
                <button type="submit" name="accion" value="deposito">Depósito</button>
                <button type="submit" name="accion" value="retiro">Retiro</button>
                <button type="submit" name="accion" value="transferencia">Transferencia</button>
                <button type="submit" name="accion" value="salir" style="background-color: red;">Salir</button>
            </form>
        </div>
    </div>
</body>
</html>
