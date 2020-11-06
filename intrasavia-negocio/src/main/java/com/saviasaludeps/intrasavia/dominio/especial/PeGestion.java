/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.especial;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;

/**
 *
 * @author Jaime Andres Olarte
 */
public class PeGestion extends Auditoria implements Serializable {
    
    public static final int LLAMADA_TELEFONICA = 1;
    public static final int CORREO_ELECTRONICO = 2;
    public static final int NOTIFICACION_OFICIO = 3;
    public static final int GESTION_CITA = 4;
    
    private Integer id;
    private int tipo;
    private String descripcion;    
    private PeAfiliadosPrograma peAfiliadosProgramasId;
    private Usuario usuariosId;

    public PeGestion() {
    }

    public PeGestion(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public PeAfiliadosPrograma getPeAfiliadosProgramasId() {
        return peAfiliadosProgramasId;
    }

    public void setPeAfiliadosProgramasId(PeAfiliadosPrograma peAfiliadosProgramasId) {
        this.peAfiliadosProgramasId = peAfiliadosProgramasId;
    }

    public Usuario getUsuariosId() {
        return usuariosId;
    }

    public void setUsuariosId(Usuario usuariosId) {
        this.usuariosId = usuariosId;
    }
    
    @Override
    public String toString() {
        return "PeAdjunto{" + "id=" + id + ", Tipo=" + tipo + ", Descripción=" + descripcion + ", PeAfiliadosPrograma=" + peAfiliadosProgramasId +
                ", Usuarios=" + usuariosId +'}';
    }
}
