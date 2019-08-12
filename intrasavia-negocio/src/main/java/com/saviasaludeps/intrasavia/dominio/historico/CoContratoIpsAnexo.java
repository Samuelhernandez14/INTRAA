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
public class CoContratoIpsAnexo extends Auditoria{

    private Integer id;
    private String numContrato;
    private String rutAnexo;
    private String nomAnexo;
    private Date fecAnexo;
    private String obsAnexo;
    private CoContratoIps contratoIps;
    private MaTipoAnexo tipoAnexo;
    private MaUsuarioSistema usuarioSistema;

    public CoContratoIpsAnexo() {
    }

    public CoContratoIpsAnexo(Integer id) {
        this.id = id;
    }

    public CoContratoIpsAnexo(Integer id, String numContrato, String rutAnexo, String nomAnexo, Date fecAnexo, String obsAnexo, CoContratoIps contratoIps, MaTipoAnexo tipoAnexo, MaUsuarioSistema usuarioSistema) {
        this.id = id;
        this.numContrato = numContrato;
        this.rutAnexo = rutAnexo;
        this.nomAnexo = nomAnexo;
        this.fecAnexo = fecAnexo;
        this.obsAnexo = obsAnexo;
        this.contratoIps = contratoIps;
        this.tipoAnexo = tipoAnexo;
        this.usuarioSistema = usuarioSistema;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(String numContrato) {
        this.numContrato = numContrato;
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

    public CoContratoIps getContratoIps() {
        return contratoIps;
    }

    public void setContratoIps(CoContratoIps contratoIps) {
        this.contratoIps = contratoIps;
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
        return "CoContratoIpsAnexo{" + "id=" + id + ", numContrato=" + numContrato + ", rutAnexo=" + rutAnexo + ", nomAnexo=" + nomAnexo + ", fecAnexo=" + fecAnexo + ", obsAnexo=" + obsAnexo + ", contratoIps=" + contratoIps + ", tipoAnexo=" + tipoAnexo + ", usuarioSistema=" + usuarioSistema + '}';
    }
    
}
