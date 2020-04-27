/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author jyperez
 */
public class AsegRegistroNovedades extends Auditoria {

    private Integer id;
    private String idAfiliado;
    private Date fechaNovedad;
    private String valorAnterior;
    private String valorNuevo;
    private Date fechaMarcacion;
    private String maeEstadoNovedad;
    private String observacion;
    private Integer sincronizado;
    private String usuarioCrea;
    private Date fechaHoraCrea;
    private String terminalCrea;
    private String usuarioModifica;
    private Date fechaHoraModifica;
    private String terminalModifica;
    private AsegRadicadoNovedades radicadoNovedadesId;
    private AsegMaNovedades asegMaNovedadesId;
    private AsegReporteNovedades asegReporteNovedadesId;

    public AsegRegistroNovedades() {
    }

    public AsegRegistroNovedades(Integer id) {
        this.id = id;
    }

    public AsegRegistroNovedades(Integer id, String idAfiliado, Date fechaNovedad, String maeEstadoNovedad, String usuarioCrea) {
        this.id = id;
        this.idAfiliado = idAfiliado;
        this.fechaNovedad = fechaNovedad;
        this.maeEstadoNovedad = maeEstadoNovedad;
        this.usuarioCrea = usuarioCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(String idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public Date getFechaNovedad() {
        return fechaNovedad;
    }

    public void setFechaNovedad(Date fechaNovedad) {
        this.fechaNovedad = fechaNovedad;
    }

    public String getValorAnterior() {
        return valorAnterior;
    }

    public void setValorAnterior(String valorAnterior) {
        this.valorAnterior = valorAnterior;
    }

    public String getValorNuevo() {
        return valorNuevo;
    }

    public void setValorNuevo(String valorNuevo) {
        this.valorNuevo = valorNuevo;
    }

    public Date getFechaMarcacion() {
        return fechaMarcacion;
    }

    public void setFechaMarcacion(Date fechaMarcacion) {
        this.fechaMarcacion = fechaMarcacion;
    }

    public String getMaeEstadoNovedad() {
        return maeEstadoNovedad;
    }

    public void setMaeEstadoNovedad(String maeEstadoNovedad) {
        this.maeEstadoNovedad = maeEstadoNovedad;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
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
    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    @Override
    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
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
    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    @Override
    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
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
    public String getTerminalModifica() {
        return terminalModifica;
    }

    @Override
    public void setTerminalModifica(String terminalModifica) {
        this.terminalModifica = terminalModifica;
    }

    public AsegRadicadoNovedades getRadicadoNovedadesId() {
        return radicadoNovedadesId;
    }

    public void setRadicadoNovedadesId(AsegRadicadoNovedades radicadoNovedadesId) {
        this.radicadoNovedadesId = radicadoNovedadesId;
    }

    public AsegMaNovedades getAsegMaNovedadesId() {
        return asegMaNovedadesId;
    }

    public void setAsegMaNovedadesId(AsegMaNovedades asegMaNovedadesId) {
        this.asegMaNovedadesId = asegMaNovedadesId;
    }

    public AsegReporteNovedades getAsegReporteNovedadesId() {
        return asegReporteNovedadesId;
    }

    public void setAsegReporteNovedadesId(AsegReporteNovedades asegReporteNovedadesId) {
        this.asegReporteNovedadesId = asegReporteNovedadesId;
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
        if (!(object instanceof AsegRegistroNovedades)) {
            return false;
        }
        AsegRegistroNovedades other = (AsegRegistroNovedades) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades[ id=" + id + " ]";
    }

    /**
     * @return the sincronizado
     */
    public Integer getSincronizado() {
        return sincronizado;
    }

    /**
     * @param sincronizado the sincronizado to set
     */
    public void setSincronizado(Integer sincronizado) {
        this.sincronizado = sincronizado;
    }
    
}
