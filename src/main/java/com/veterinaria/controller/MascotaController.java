package com.veterinaria.controller;

import com.veterinaria.dao.MascotaDAO;
import com.veterinaria.model.Mascota;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/mascotas")
public class MascotaController extends HttpServlet {
    private MascotaDAO mascotaDAO;

    // Inicializamos el DAO cuando el servlet se crea
    @Override
    public void init() {
        mascotaDAO = new MascotaDAO();
    }

    // Manejar las peticiones GET (consultas)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            action = "listar";
        }

        switch (action) {
            case "nuevo":
                mostrarFormulario(request, response);
                break;
            case "editar":
                mostrarFormularioEdicion(request, response);
                break;
            case "eliminar":
                eliminarMascota(request, response);
                break;
            default:
                listarMascotas(request, response);
        }
    }

    // Manejar las peticiones POST (envíos de formularios)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("insertar".equals(action)) {
            insertarMascota(request, response);
        } else if ("actualizar".equals(action)) {
            actualizarMascota(request, response);
        }
    }

    // Método para listar todas las mascotas
    private void listarMascotas(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Mascota> mascotas = mascotaDAO.obtenerTodasLasMascotas();
        request.setAttribute("mascotas", mascotas);
        request.getRequestDispatcher("/lista-mascotas.jsp").forward(request, response);
    }

    // Método para mostrar formulario de nueva mascota
    private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/formulario-mascota.jsp").forward(request, response);
    }

    // Método para mostrar formulario de edición
    private void mostrarFormularioEdicion(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Mascota mascota = mascotaDAO.obtenerMascotaPorId(id);
        request.setAttribute("mascota", mascota);
        request.getRequestDispatcher("/formulario-mascota.jsp").forward(request, response);
    }

    // Método para insertar una nueva mascota
    private void insertarMascota(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Mascota mascota = new Mascota();
        mascota.setNombre(request.getParameter("nombre"));
        mascota.setEspecie(request.getParameter("especie"));
        mascota.setRaza(request.getParameter("raza"));
        mascota.setEdad(Integer.parseInt(request.getParameter("edad")));
        mascota.setDuenio(request.getParameter("duenio"));
        mascota.setTelefono(request.getParameter("telefono"));

        mascotaDAO.insertarMascota(mascota);
        response.sendRedirect("mascotas");
    }

    // Método para actualizar una mascota existente
    private void actualizarMascota(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Mascota mascota = new Mascota();
        mascota.setId(Integer.parseInt(request.getParameter("id")));
        mascota.setNombre(request.getParameter("nombre"));
        mascota.setEspecie(request.getParameter("especie"));
        mascota.setRaza(request.getParameter("raza"));
        mascota.setEdad(Integer.parseInt(request.getParameter("edad")));
        mascota.setDuenio(request.getParameter("duenio"));
        mascota.setTelefono(request.getParameter("telefono"));

        mascotaDAO.actualizarMascota(mascota);
        response.sendRedirect("mascotas");
    }

    // Método para eliminar una mascota
    private void eliminarMascota(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        mascotaDAO.eliminarMascota(id);
        response.sendRedirect("mascotas");
    }
}