/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;
import java.util.List;

/**
 *
 * @author rpalacios
 */
public class Ubicaciones extends Auditoria {

    private Boolean cobertura;
    private List<AsegPortabilidad> asegPortabilidadList;
    private List<AsegAfiliados> asegAfiliadosList;
    private List<AsegAfiliados> asegAfiliadosList1;

    private Integer id;
    private String nombre;
    private int tipo;
    private String descripcion;
    private String prefijo;
    private String indicativo;
    private String codigoPostal;
    private String gpsCoordenadas;
    private Integer gpsProfundidad;
    private String usuarioCrea;
    private String terminalCrea;
    private Date fechaHoraCrea;
    private String usuarioModifica;
    private String terminalModifica;
    private Date fechaHoraModifica;


    public Ubicaciones() {
    }

    public Ubicaciones(Integer id) {
        this.id = id;
    }

    public Ubicaciones(Integer id, String nombre, int tipo, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrea = terminalCrea;
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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

    public String getPrefijo() {
        return prefijo;
    }

    public void setPrefijo(String prefijo) {
        this.prefijo = prefijo;
    }

    public String getIndicativo() {
        return indicativo;
    }

    public void setIndicativo(String indicativo) {
        this.indicativo = indicativo;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getGpsCoordenadas() {
        return gpsCoordenadas;
    }

    public void setGpsCoordenadas(String gpsCoordenadas) {
        this.gpsCoordenadas = gpsCoordenadas;
    }

    public Integer getGpsProfundidad() {
        return gpsProfundidad;
    }

    public void setGpsProfundidad(Integer gpsProfundidad) {
        this.gpsProfundidad = gpsProfundidad;
    }

    @Override
    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    @Override
    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    @Override
    public String getTerminalCrea() {
        return terminalCrea;
    }

    @Override
    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    @Override
    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    @Override
    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    @Override
    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    @Override
    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    @Override
    public String getTerminalModifica() {
        return terminalModifica;
    }

    @Override
    public void setTerminalModifica(String terminalModifica) {
        this.terminalModifica = terminalModifica;
    }

    @Override
    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    @Override
    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Ubicaciones)) {
            return false;
        }
        Ubicaciones other = (Ubicaciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.Ubicaciones[ id=" + id + " ]";
    }

    public Boolean getCobertura() {
        return cobertura;
    }

    public void setCobertura(Boolean cobertura) {
        this.cobertura = cobertura;
    }

    public List<AsegPortabilidad> getAsegPortabilidadList() {
        return asegPortabilidadList;
    }

    public void setAsegPortabilidadList(List<AsegPortabilidad> asegPortabilidadList) {
        this.asegPortabilidadList = asegPortabilidadList;
    }

    public List<AsegAfiliados> getAsegAfiliadosList() {
        return asegAfiliadosList;
    }

    public void setAsegAfiliadosList(List<AsegAfiliados> asegAfiliadosList) {
        this.asegAfiliadosList = asegAfiliadosList;
    }

    public List<AsegAfiliados> getAsegAfiliadosList1() {
        return asegAfiliadosList1;
    }

    public void setAsegAfiliadosList1(List<AsegAfiliados> asegAfiliadosList1) {
        this.asegAfiliadosList1 = asegAfiliadosList1;
    }
    
}
