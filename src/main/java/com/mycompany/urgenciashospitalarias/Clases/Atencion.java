/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.urgenciashospitalarias.Clases;

import com.mycompany.urgenciashospitalarias.Enumeraciones.EstadoAtencion;
import com.mycompany.urgenciashospitalarias.Enumeraciones.Prioridad;
import java.util.Date;
import java.util.List;

public class Atencion {
    private int id;
    private Paciente paciente;
    private EstadoAtencion estado;
    private Prioridad prioridad;
    private Seguro seguro;
    private List<Evento> eventos;
    private List<Insumo> insumos;

    public Atencion(int id, Paciente paciente, Seguro seguro) {
        this.id = id;
        this.paciente = paciente;
        this.seguro = seguro;
    }

    public void cambiarEstado(EstadoAtencion nuevo) {
    if (nuevo == EstadoAtencion.ALTA_EMITIDA && estado != EstadoAtencion.LISTA_PARA_ALTA) {
        System.out.println("No se puede emitir alta sin pasar por ListaParaAlta.");
        return; 
    }

    if (nuevo == EstadoAtencion.CANCELADA &&
       !(estado == EstadoAtencion.REGISTRADA || estado == EstadoAtencion.EN_TRIAJE)) {
        System.out.println(" Solo se puede cancelar desde Registrada o EnTriaje.");
        return;
    }
    this.estado = nuevo;
        eventos.add(new Evento(new Date(),"Cambio de estado a " + nuevo, "Estado"));
    }

    public void agregarInsumo(Insumo insumo) {
        insumos.add(insumo);
        eventos.add(new Evento(new Date(),"Agregado insumo " + insumo.getNombre(), "Insumo"));
    }

    public void usarInsumo(Insumo insumo, int cantidad) {
        insumo.usar(cantidad);
        eventos.add(new Evento(new Date(),"Usado insumo " + insumo.getNombre() + " " + cantidad + "", "Insumo"));
    }

    public void aplicarCobertura(){
        seguro.aplicarCobertura();
        eventos.add(new Evento(new Date(),"Cobertura aplicada" + seguro.getNombre() + "", "Seguro"));
    }

    public void cancelar(String motivo){
        if (!(estado == EstadoAtencion.REGISTRADA || estado == EstadoAtencion.EN_TRIAJE)) {
            System.out.println("No se puede cancelar en estado");
            return;
        }
        this.estado = EstadoAtencion.CANCELADA;
        eventos.add(new Evento(new Date(),"Atención cancelada - Motivo: " + motivo, "Cancelación"));
    }

    public void mostrarHistorial() {
        System.out.println("Historial de Atención " + id);
        for (Evento e : eventos) {
            System.out.println(e);
        }
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public EstadoAtencion getEstado() {
        return estado;
    }
    

}
