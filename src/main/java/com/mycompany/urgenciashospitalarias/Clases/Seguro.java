/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.urgenciashospitalarias.Clases;


public class Seguro {
    private String nombre;
    private double cobertura; 
    private boolean usado;

    public Seguro(String nombre, double cobertura, boolean usado) {
        this.nombre = nombre;
        this.cobertura = cobertura;
        this.usado = usado;
    }
    public void aplicarCobertura() {
    if (usado) {
        System.out.println(" La cobertura ya fue aplicada para esta atención.");
        return; 
    }
    usado = true;
    System.out.println(" Cobertura " + (cobertura * 100) + " aplicada del seguro " + nombre);
}

    public String getNombre() {
        return nombre;
    }

    public double getCobertura() {
        return cobertura;
    }

    public boolean isUsado() {
        return usado;
    }

    public void setUsado(boolean b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
  
}
