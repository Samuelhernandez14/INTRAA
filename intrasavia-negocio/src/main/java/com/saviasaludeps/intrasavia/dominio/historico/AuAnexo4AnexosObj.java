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
public class AuAnexo4AnexosObj extends Auditoria{

    private Integer id;
    private String numAutorizacion;
    private String rutAnexo;
    private String nomAnexo;
    private Date fecAnexo;
    private String obsAnexo;
    private AuAnexo4Obj anexo4;
    private MaTiposAnexosObj tipoAnexo;
    private MaUsuarioSistema usuarioSistema;

    public AuAnexo4AnexosObj() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumAutorizacion() {
        return numAutorizacion;
    }

    public void setNumAutorizacion(String numAutorizacion) {
        this.numAutorizacion = numAutorizacion;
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

    public AuAnexo4Obj getAnexo4() {
        return anexo4;
    }

    public void setAnexo4(AuAnexo4Obj anexo4) {
        this.anexo4 = anexo4;
    }

    public MaTiposAnexosObj getTipoAnexo() {
        return tipoAnexo;
    }

    public void setTipoAnexo(MaTiposAnexosObj tipoAnexo) {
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
        return "AuAnexo4Anexos{" + "id=" + id + ", numAutorizacion=" + numAutorizacion + ", rutAnexo=" + rutAnexo + ", nomAnexo=" + nomAnexo + ", fecAnexo=" + fecAnexo + ", obsAnexo=" + obsAnexo + ", anexo4=" + anexo4 + ", tipoAnexo=" + tipoAnexo + ", usuarioSistema=" + usuarioSistema + '}';
    }

    
    
    
}
