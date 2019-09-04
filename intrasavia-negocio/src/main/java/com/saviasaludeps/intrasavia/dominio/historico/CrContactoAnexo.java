/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class CrContactoAnexo extends Auditoria{

    private Integer id;
    private long numContacto;
    private String nomUsuario;
    private String tipoAnexo;
    private String rutAnexo;
    private String nomAnexo;
    private Date fecAnexo;
    private String obsAnexo;
    private CrContacto contacto;
    private MaTipoAnexo maTipoAnexo;
    private MaUsuarioSistema usuarioSistema;

    public CrContactoAnexo() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    
    public long getNumContacto() {
        return numContacto;
    }

    public void setNumContacto(long numContacto) {
        this.numContacto = numContacto;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public String getTipoAnexo() {
        return tipoAnexo;
    }

    public void setTipoAnexo(String tipoAnexo) {
        this.tipoAnexo = tipoAnexo;
    }

    public String getRutAnexo() {
        return rutAnexo;
    }

    public void setRutAnexo(String rutAnexo) {
        this.rutAnexo = rutAnexo;
    }

    public String getNomAnexo() {
        return nomAnexo;
    }

    public void setNomAnexo(String nomAnexo) {
        this.nomAnexo = nomAnexo;
    }

    public Date getFecAnexo() {
        return fecAnexo;
    }

    public void setFecAnexo(Date fecAnexo) {
        this.fecAnexo = fecAnexo;
    }

    public String getObsAnexo() {
        return obsAnexo;
    }

    public void setObsAnexo(String obsAnexo) {
        this.obsAnexo = obsAnexo;
    }

    public CrContacto getContacto() {
        return contacto;
    }

    public void setContacto(CrContacto contacto) {
        this.contacto = contacto;
    }

    public MaTipoAnexo getMaTipoAnexo() {
        return maTipoAnexo;
    }

    public void setMaTipoAnexo(MaTipoAnexo maTipoAnexo) {
        this.maTipoAnexo = maTipoAnexo;
    }

    public MaUsuarioSistema getUsuarioSistema() {
        return usuarioSistema;
    }

    public void setUsuarioSistema(MaUsuarioSistema usuarioSistema) {
        this.usuarioSistema = usuarioSistema;
    }

    @Override
    public String toString() {
        return "CrContactoAnexo{" + "id=" + id + ", numContacto=" + numContacto + ", nomUsuario=" + nomUsuario + ", tipoAnexo=" + tipoAnexo + ", rutAnexo=" + rutAnexo + ", nomAnexo=" + nomAnexo + ", fecAnexo=" + fecAnexo + ", obsAnexo=" + obsAnexo + ", contacto=" + contacto + ", maTipoAnexo=" + maTipoAnexo + ", usuarioSistema=" + usuarioSistema + '}';
    }

}
