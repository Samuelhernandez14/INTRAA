/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.especial;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author Jaime Andres Olarte
 */
public class PePrograma extends Auditoria implements Serializable{
    
    private static final long serialVersionUID = 1L;
    private Integer id;
    private String codigoPrograma;
    private String descripcionPrograma;
    private int tipo;
    private boolean activo;
    private Usuario usuariosId;
    private List<PeUsuariosPrograma> peUsuariosProgramaList;
//    private List<PeAfiliadosPrograma> peAfiliadosProgramasList;
    private List<PeIpsPrograma> peIpsProgramaList;
    
    public static int ALTO_COSTO = 1;
    public static int ENFERMEDADES_HUERFANAS = 2;
    public static int HEMOFILIA = 3;
    public static int RIESCO_CARDIOVASCULAR = 4;

    public PePrograma() {
    }
    
    public PePrograma(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigoPrograma() {
        return codigoPrograma;
    }

    public void setCodigoPrograma(String codigoPrograma) {
        this.codigoPrograma = codigoPrograma;
    }

    public String getDescripcionPrograma() {
        return descripcionPrograma;
    }

    public void setDescripcionPrograma(String descripcionPrograma) {
        this.descripcionPrograma = descripcionPrograma;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }
    
    public String getTipoStr() {
        if (tipo == ALTO_COSTO) {
            return "Alto Costo";
        } else if (tipo == ENFERMEDADES_HUERFANAS) {
            return "Enfermedades huérfanas";
        } else if (tipo == HEMOFILIA) {
            return "Hemofilia";
        }else if (tipo == RIESCO_CARDIOVASCULAR) {
            return "Riesgo Cardio Vascular";
        }
        
        return "";
    }

    public boolean isActivo() {
        return activo;
    }
    
    public String getActivoStr() {
        return (isActivo()) ? "SI" : "NO";
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Usuario getUsuariosId() {
        return usuariosId;
    }

    public void setUsuariosId(Usuario usuariosId) {
        this.usuariosId = usuariosId;
    }

    public List<PeUsuariosPrograma> getPeUsuariosProgramaList() {
        return peUsuariosProgramaList;
    }

    public void setPeUsuariosProgramaList(List<PeUsuariosPrograma> peUsuariosProgramaList) {
        this.peUsuariosProgramaList = peUsuariosProgramaList;
    }

    public List<PeIpsPrograma> getPeIpsProgramaList() {
        return peIpsProgramaList;
    }

    public void setPeIpsProgramasList(List<PeIpsPrograma> peIpsProgramaList) {
        this.peIpsProgramaList = peIpsProgramaList;
    }
    
}
