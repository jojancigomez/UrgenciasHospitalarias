/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.urgenciashospitalarias.Clases;

public class Paciente {
    private String nombre;
    private String cedula;
    private String alergias;

    public Paciente(String nombre, String cedula, String alergias) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.alergias = alergias;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public String getAlergias() {
        return alergias;
    }

    @Override
    public String toString() {
        return "Paciente{" + "nombre=" + nombre + ", cedula=" + cedula + ", alergias=" + alergias + '}';
    }
    
    
}
