/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class AfAfiliadoAnexo implements Serializable {

    private Integer id;
    private String contratoAfil;
    private String rutAnexo;
    private String nomAnexo;
    private Date fecAnexo;
    private String obsAnexo;
    private AfAfiliado afiliado;
    private MaTipoAnexo tipoAnexo;
    private MaUsuarioSistema usuarioSistema;

    public AfAfiliadoAnexo() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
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

    public AfAfiliado getAfiliado() {
        return afiliado;
    }

    public void setAfiliado(AfAfiliado afiliado) {
        this.afiliado = afiliado;
    }

    public MaTipoAnexo getTipoAnexo() {
        return tipoAnexo;
    }

    public void setTipoAnexo(MaTipoAnexo tipoAnexo) {
        this.tipoAnexo = tipoAnexo;
    }

    public MaUsuarioSistema getUsuarioSistema() {
        return usuarioSistema;
    }

    public void setUsuarioSistema(MaUsuarioSistema usuarioSistema) {
        this.usuarioSistema = usuarioSistema;
    }

    @Override
    public String toString() {
        return "AfAfiliadoAnexo{" + "id=" + id + ", contratoAfil=" + contratoAfil + ", rutAnexo=" + rutAnexo + ", nomAnexo=" + nomAnexo + ", fecAnexo=" + fecAnexo + ", obsAnexo=" + obsAnexo + ", afiliado=" + afiliado + ", tipoAnexo=" + tipoAnexo + ", usuarioSistema=" + usuarioSistema + '}';
    }
    
}
