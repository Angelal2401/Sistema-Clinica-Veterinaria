package com.veterinaria.model;

public class Mascota {
    // Atributos (variables que guardan los datos de la mascota)
    private int id;
    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private String duenio;
    private String telefono;

    // Constructor vacío (necesario para JDBC)
    public Mascota() {
    }

    // Constructor con parámetros
    public Mascota(String nombre, String especie, String raza, int edad, String duenio, String telefono) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.duenio = duenio;
        this.telefono = telefono;
    }

    // Métodos GETTER y SETTER (para acceder a los atributos)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDuenio() {
        return duenio;
    }

    public void setDuenio(String duenio) {
        this.duenio = duenio;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}