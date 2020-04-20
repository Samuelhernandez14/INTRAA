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
public class AsegRadicadoNovedades extends Auditoria {

    private Integer id;
    private int afiliadosId;
    private Boolean soporteNovedad;
    private String historicoAfiliado;
    private String usuarioCrea;
    private Date fechaHoraCrea;
    private String terminalCrea;
    private String usuarioModifica;
    private Date fechaHoraModifica;
    private String terminalModifica;
    private List<AsegAdjuntos> asegAdjuntosList;
    private AsegAfiliados asegAfiliadosId;
    private List<AsegRegistroNovedades> asegRegistroNovedadesList;

    public AsegRadicadoNovedades() {
    }

    public AsegRadicadoNovedades(Integer id) {
        this.id = id;
    }

    public AsegRadicadoNovedades(Integer id, int afiliadosId) {
        this.id = id;
        this.afiliadosId = afiliadosId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getAfiliadosId() {
        return afiliadosId;
    }

    public void setAfiliadosId(int afiliadosId) {
        this.afiliadosId = afiliadosId;
    }

    public Boolean getSoporteNovedad() {
        return soporteNovedad;
    }

    public void setSoporteNovedad(Boolean soporteNovedad) {
        this.soporteNovedad = soporteNovedad;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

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

    public List<AsegAdjuntos> getAsegAdjuntosList() {
        return asegAdjuntosList;
    }

    public void setAsegAdjuntosList(List<AsegAdjuntos> asegAdjuntosList) {
        this.asegAdjuntosList = asegAdjuntosList;
    }

    public AsegAfiliados getAsegAfiliadosId() {
        return asegAfiliadosId;
    }

    public void setAsegAfiliadosId(AsegAfiliados asegAfiliadosId) {
        this.asegAfiliadosId = asegAfiliadosId;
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
        if (!(object instanceof AsegRadicadoNovedades)) {
            return false;
        }
        AsegRadicadoNovedades other = (AsegRadicadoNovedades) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.AsegRadicadoNovedades[ id=" + id + " ]";
    }

    /**
     * @return the historicoAfiliado
     */
    public String getHistoricoAfiliado() {
        return historicoAfiliado;
    }

    /**
     * @param historicoAfiliado the historicoAfiliado to set
     */
    public void setHistoricoAfiliado(String historicoAfiliado) {
        this.historicoAfiliado = historicoAfiliado;
    }
    
}
