/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.urgenciashospitalarias.Clases;

import java.util.Date;


public class Evento {
    private Date fecha;
    private String descripcion;
    private String tipo;

    public Evento(Date fecha, String descripcion, String tipo) {
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.tipo = tipo;
    }

    public Date getFecha() {
        return fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return "Evento{" + "fecha=" + fecha + ", descripcion=" + descripcion + ", tipo=" + tipo + '}';
    }
    
    
    
}

