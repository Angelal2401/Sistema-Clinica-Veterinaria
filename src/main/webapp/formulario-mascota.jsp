<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ page import="com.veterinaria.model.Mascota" %>
        <% Mascota mascota=(Mascota) request.getAttribute("mascota"); boolean esEdicion=(mascota !=null &&
            mascota.getId()> 0);
            String titulo = esEdicion ? "Editar Mascota" : "Nueva Mascota";
            String action = esEdicion ? "actualizar" : "insertar";
            %>
            <!DOCTYPE html>
            <html>

            <head>
                <title>Clínica Veterinaria - <%= titulo %>
                </title>
                <style>
                    body {
                        font-family: Arial, sans-serif;
                        margin: 20px;
                    }

                    .form-container {
                        max-width: 500px;
                    }

                    .form-group {
                        margin-bottom: 15px;
                    }

                    label {
                        display: block;
                        margin-bottom: 5px;
                    }

                    input[type="text"],
                    input[type="number"] {
                        width: 100%;
                        padding: 8px;
                        border: 1px solid #ddd;
                        border-radius: 4px;
                    }

                    .btn {
                        padding: 10px 15px;
                        border: none;
                        border-radius: 4px;
                        cursor: pointer;
                        text-decoration: none;
                        display: inline-block;
                    }

                    .btn-primary {
                        background-color: #4CAF50;
                        color: white;
                    }

                    .btn-secondary {
                        background-color: #6c757d;
                        color: white;
                    }
                </style>
            </head>

            <body>
                <h1>
                    <%= titulo %>
                </h1>

                <div class="form-container">
                    <form action="mascotas" method="post">
                        <% if (esEdicion) { %>
                            <input type="hidden" name="id" value="<%= mascota.getId() %>">
                            <% } %>
                                <input type="hidden" name="action" value="<%= action %>">

                                <div class="form-group">
                                    <label for="nombre">Nombre:</label>
                                    <input type="text" id="nombre" name="nombre"
                                        value="<%= esEdicion ? mascota.getNombre() : "" %>" required>
                                </div>

                                <div class="form-group">
                                    <label for="especie">Especie:</label>
                                    <input type="text" id="especie" name="especie"
                                        value="<%= esEdicion ? mascota.getEspecie() : "" %>" required>
                                </div>

                                <div class="form-group">
                                    <label for="raza">Raza:</label>
                                    <input type="text" id="raza" name="raza"
                                        value="<%= esEdicion ? mascota.getRaza() : "" %>">
                                </div>

                                <div class="form-group">
                                    <label for="edad">Edad:</label>
                                    <input type="number" id="edad" name="edad" min="0"
                                        value="<%= esEdicion ? mascota.getEdad() : "" %>" required>
                                </div>

                                <div class="form-group">
                                    <label for="duenio">Dueño:</label>
                                    <input type="text" id="duenio" name="duenio"
                                        value="<%= esEdicion ? mascota.getDuenio() : "" %>" required>
                                </div>

                                <div class="form-group">
                                    <label for="telefono">Teléfono:</label>
                                    <input type="text" id="telefono" name="telefono"
                                        value="<%= esEdicion ? mascota.getTelefono() : "" %>" required>
                                </div>

                                <div class="form-group">
                                    <button type="submit" class="btn btn-primary">
                                        <%= esEdicion ? "Actualizar" : "Guardar" %>
                                    </button>
                                    <a href="mascotas" class="btn btn-secondary">Cancelar</a>
                                </div>
                    </form>
                </div>
            </body>

            </html>