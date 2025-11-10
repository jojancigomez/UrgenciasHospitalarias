/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.urgenciashospitalarias.Clases;

public class Insumo {
    private String nombre;
    private int stock;
    private int minimoOperativo;
    private String unidadMedida;

    public Insumo(String nombre, int stock, int minimoOperativo, String unidadMedida) {
        this.nombre = nombre;
        this.stock = stock;
        this.minimoOperativo = minimoOperativo;
        this.unidadMedida = unidadMedida;
    }
    public void usar(int cantidad) {
        if (stock - cantidad < 0) {
            System.out.println("Error stock insuficiente para el insumo"+ nombre);
        }
        stock -= cantidad;

        if (stock < minimoOperativo) {
            System.out.println("️ Alerta stock bajo de " + nombre + " actual " + stock);
        }
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public int getMinimoOperativo() {
        return minimoOperativo;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    @Override
    public String toString() {
        return "Insumo{" + "nombre=" + nombre + ", stock=" + stock + ", minimoOperativo=" + minimoOperativo + ", unidadMedida=" + unidadMedida + '}';
    }
    
    
    
}
