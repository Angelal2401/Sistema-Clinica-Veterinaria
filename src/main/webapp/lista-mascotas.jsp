<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ page import="java.util.List" %>
        <%@ page import="com.veterinaria.model.Mascota" %>
            <!DOCTYPE html>
            <html>

            <head>
                <title>Clínica Veterinaria - Lista de Mascotas</title>
                <style>
                    body {
                        font-family: Arial, sans-serif;
                        margin: 20px;
                    }

                    table {
                        width: 100%;
                        border-collapse: collapse;
                        margin-top: 20px;
                    }

                    th,
                    td {
                        border: 1px solid #ddd;
                        padding: 8px;
                        text-align: left;
                    }

                    th {
                        background-color: #f2f2f2;
                    }

                    .btn {
                        padding: 5px 10px;
                        text-decoration: none;
                        border: none;
                        cursor: pointer;
                    }

                    .btn-primary {
                        background-color: #4CAF50;
                        color: white;
                    }

                    .btn-edit {
                        background-color: #2196F3;
                        color: white;
                    }

                    .btn-delete {
                        background-color: #f44336;
                        color: white;
                    }
                </style>
            </head>

            <body>
                <h1>Lista de Mascotas</h1>

                <a href="mascotas?action=nuevo" class="btn btn-primary">Nueva Mascota</a>

                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Nombre</th>
                            <th>Especie</th>
                            <th>Raza</th>
                            <th>Edad</th>
                            <th>Dueño</th>
                            <th>Teléfono</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% List<Mascota> mascotas = (List<Mascota>) request.getAttribute("mascotas");
                                if (mascotas != null && !mascotas.isEmpty()) {
                                for (Mascota mascota : mascotas) {
                                %>
                                <tr>
                                    <td>
                                        <%= mascota.getId() %>
                                    </td>
                                    <td>
                                        <%= mascota.getNombre() %>
                                    </td>
                                    <td>
                                        <%= mascota.getEspecie() %>
                                    </td>
                                    <td>
                                        <%= mascota.getRaza() %>
                                    </td>
                                    <td>
                                        <%= mascota.getEdad() %>
                                    </td>
                                    <td>
                                        <%= mascota.getDuenio() %>
                                    </td>
                                    <td>
                                        <%= mascota.getTelefono() %>
                                    </td>
                                    <td>
                                        <a href="mascotas?action=editar&id=<%= mascota.getId() %>"
                                            class="btn btn-edit">Editar</a>
                                        <a href="mascotas?action=eliminar&id=<%= mascota.getId() %>"
                                            class="btn btn-delete"
                                            onclick="return confirm('¿Está seguro de eliminar esta mascota?')">Eliminar</a>
                                    </td>
                                </tr>
                                <% } } else { %>
                                    <tr>
                                        <td colspan="8" style="text-align: center;">No hay mascotas registradas</td>
                                    </tr>
                                    <% } %>
                    </tbody>
                </table>
            </body>

            </html>