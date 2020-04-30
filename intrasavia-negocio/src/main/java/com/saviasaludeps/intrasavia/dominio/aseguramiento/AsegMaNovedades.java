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
 * @author jyperez
 */
public class AsegMaNovedades extends Auditoria {

    private Integer id;
    private String codigoNovedad;
    private String descripcionNovedad;
    private Integer regimen;
    private boolean activo;
    private String codigoNovedadPadre;
    private Boolean reporteNormativo;
    private String usuarioCrea;
    private Date fechaHoraCrea;
    private String terminalCrea;
    private String usuarioModifica;
    private Date fechaHoraModifica;
    private String terminalMofica;
    private List<AsegRegistroNovedades> asegRegistroNovedadesList;

    public AsegMaNovedades() {
    }

    public AsegMaNovedades(Integer id) {
        this.id = id;
    }

    public AsegMaNovedades(Integer id, String codigoNovedad, String descripcionNovedad, Integer regimen, boolean activo, String usuarioCrea, Date fechaHoraCrea, String terminalCrea) {
        this.id = id;
        this.codigoNovedad = codigoNovedad;
        this.descripcionNovedad = descripcionNovedad;
        this.regimen = regimen;
        this.activo = activo;
        this.usuarioCrea = usuarioCrea;
        this.fechaHoraCrea = fechaHoraCrea;
        this.terminalCrea = terminalCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigoNovedad() {
        return codigoNovedad;
    }

    public void setCodigoNovedad(String codigoNovedad) {
        this.codigoNovedad = codigoNovedad;
    }

    public String getDescripcionNovedad() {
        return descripcionNovedad;
    }

    public void setDescripcionNovedad(String descripcionNovedad) {
        this.descripcionNovedad = descripcionNovedad;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public String getTerminalCrea() {
        return terminalCrea;
    }

    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
    }

    public String getTerminalMofica() {
        return terminalMofica;
    }

    public void setTerminalMofica(String terminalMofica) {
        this.terminalMofica = terminalMofica;
    }

    public List<AsegRegistroNovedades> getAsegRegistroNovedadesList() {
        return asegRegistroNovedadesList;
    }

    public void setAsegRegistroNovedadesList(List<AsegRegistroNovedades> asegRegistroNovedadesList) {
        this.asegRegistroNovedadesList = asegRegistroNovedadesList;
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
        if (!(object instanceof AsegMaNovedades)) {
            return false;
        }
        AsegMaNovedades other = (AsegMaNovedades) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.AsegMaNovedades[ id=" + id + " ]";
    }

    /**
     * @return the activo
     */
    public boolean isActivo() {
        return activo;
    }

    /**
     * @return the codigoNovedadPadre
     */
    public String getCodigoNovedadPadre() {
        return codigoNovedadPadre;
    }

    /**
     * @param codigoNovedadPadre the codigoNovedadPadre to set
     */
    public void setCodigoNovedadPadre(String codigoNovedadPadre) {
        this.codigoNovedadPadre = codigoNovedadPadre;
    }

    /**
     * @return the reporteNormativo
     */
    public Boolean getReporteNormativo() {
        return reporteNormativo;
    }

    /**
     * @param reporteNormativo the reporteNormativo to set
     */
    public void setReporteNormativo(Boolean reporteNormativo) {
        this.reporteNormativo = reporteNormativo;
    }

    /**
     * @param regimen the regimen to set
     */
    public void setRegimen(Integer regimen) {
        this.regimen = regimen;
    }
    
        public Integer getRegimen() {
        return getRegimen();
    }
    
}
