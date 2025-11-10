/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.urgenciashospitalarias;
import com.mycompany.urgenciashospitalarias.Clases.Atencion;
import com.mycompany.urgenciashospitalarias.Clases.Insumo;
import com.mycompany.urgenciashospitalarias.Clases.Paciente;
import com.mycompany.urgenciashospitalarias.Clases.Seguro;
import com.mycompany.urgenciashospitalarias.Enumeraciones.EstadoAtencion;

public class UrgenciasHospitalarias {

    public static void main(String[] args) {
        try {
            Paciente p1 = new Paciente("Paulo Pérez", "1102567890", "Penicilina");
            Seguro s1 = new Seguro("SaludPlus", 0.70,false);
            s1.setUsado(true);
            System.out.println(s1);
            
            Atencion a1 = new Atencion(1, p1, s1);
           
            a1.cambiarEstado(EstadoAtencion.EN_TRIAJE);
            a1.cambiarEstado(EstadoAtencion.EN_ATENCION);
            a1.aplicarCobertura();
            a1.cambiarEstado(EstadoAtencion.LISTA_PARA_ALTA);
            a1.cambiarEstado(EstadoAtencion.ALTA_EMITIDA);

            Insumo gasas = new Insumo("Gasas", 10, 3, "unidades");
            a1.agregarInsumo(gasas);
            a1.usarInsumo(gasas, 8);

            a1.mostrarHistorial();

        } catch (Exception e) {
            System.out.println("️Error: " + e.getMessage());
        }
    }
}
