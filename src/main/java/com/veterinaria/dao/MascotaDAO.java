package com.veterinaria.dao;

import com.veterinaria.model.Mascota;
import com.veterinaria.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAO {

    public void insertarMascota(Mascota mascota) {
        String sql = "INSERT INTO mascotas (nombre, especie, raza, edad, duenio, telefono) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, mascota.getNombre());
            statement.setString(2, mascota.getEspecie());
            statement.setString(3, mascota.getRaza());
            statement.setInt(4, mascota.getEdad());
            statement.setString(5, mascota.getDuenio());
            statement.setString(6, mascota.getTelefono());

            statement.executeUpdate();
            System.out.println("Mascota insertada correctamente");

        } catch (SQLException e) {
            System.out.println("Error al insertar mascota");
            e.printStackTrace();
        }
    }

    public List<Mascota> obtenerTodasLasMascotas() {
        List<Mascota> mascotas = new ArrayList<>();
        String sql = "SELECT * FROM mascotas";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {

            System.out.println("DEBUG: Conexion obtenida - " + (connection != null));

            while (resultSet.next()) {
                Mascota mascota = new Mascota();
                mascota.setId(resultSet.getInt("id"));
                mascota.setNombre(resultSet.getString("nombre"));
                mascota.setEspecie(resultSet.getString("especie"));
                mascota.setRaza(resultSet.getString("raza"));
                mascota.setEdad(resultSet.getInt("edad"));
                mascota.setDuenio(resultSet.getString("duenio"));
                mascota.setTelefono(resultSet.getString("telefono"));

                mascotas.add(mascota);
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener mascotas");
            e.printStackTrace();
        }

        return mascotas;
    }

    public void actualizarMascota(Mascota mascota) {
        String sql = "UPDATE mascotas SET nombre=?, especie=?, raza=?, edad=?, duenio=?, telefono=? WHERE id=?";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, mascota.getNombre());
            statement.setString(2, mascota.getEspecie());
            statement.setString(3, mascota.getRaza());
            statement.setInt(4, mascota.getEdad());
            statement.setString(5, mascota.getDuenio());
            statement.setString(6, mascota.getTelefono());
            statement.setInt(7, mascota.getId());

            statement.executeUpdate();
            System.out.println("Mascota actualizada correctamente");

        } catch (SQLException e) {
            System.out.println("Error al actualizar mascota");
            e.printStackTrace();
        }
    }

    public void eliminarMascota(int id) {
        String sql = "DELETE FROM mascotas WHERE id=?";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            statement.executeUpdate();
            System.out.println("Mascota eliminada correctamente");

        } catch (SQLException e) {
            System.out.println("Error al eliminar mascota");
            e.printStackTrace();
        }
    }

    public Mascota obtenerMascotaPorId(int id) {
        Mascota mascota = null;
        String sql = "SELECT * FROM mascotas WHERE id=?";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                mascota = new Mascota();
                mascota.setId(resultSet.getInt("id"));
                mascota.setNombre(resultSet.getString("nombre"));
                mascota.setEspecie(resultSet.getString("especie"));
                mascota.setRaza(resultSet.getString("raza"));
                mascota.setEdad(resultSet.getInt("edad"));
                mascota.setDuenio(resultSet.getString("duenio"));
                mascota.setTelefono(resultSet.getString("telefono"));
            }

            resultSet.close();

        } catch (SQLException e) {
            System.out.println("Error al obtener mascota por ID");
            e.printStackTrace();
        }

        return mascota;
    }
}