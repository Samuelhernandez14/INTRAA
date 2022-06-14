/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.mesa;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author sgiraldov
 */
public class MsUsuarioSubgrupo extends Auditoria {
    
    private Integer id;
    private int maeGrupoId;
    private String maeGrupoCodigo;
    private String maeGrupoValor;
    private int maeSubGrupoId;
    private String maeSubGrupoCodigo;
    private String maeSubGrupoValor;
    private boolean activo;
    private String usuarioElimina;
    private String terminalElimina;
    private Date fechaHoraElimina;
    private Usuario gnUsuarioId;

    public MsUsuarioSubgrupo() {
    }

    public MsUsuarioSubgrupo(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getMaeGrupoId() {
        return maeGrupoId;
    }

    public void setMaeGrupoId(int maeGrupoId) {
        this.maeGrupoId = maeGrupoId;
    }

    public String getMaeGrupoCodigo() {
        return maeGrupoCodigo;
    }

    public void setMaeGrupoCodigo(String maeGrupoCodigo) {
        this.maeGrupoCodigo = maeGrupoCodigo;
    }

    public String getMaeGrupoValor() {
        return maeGrupoValor;
    }

    public void setMaeGrupoValor(String maeGrupoValor) {
        this.maeGrupoValor = maeGrupoValor;
    }

    public int getMaeSubGrupoId() {
        return maeSubGrupoId;
    }

    public void setMaeSubGrupoId(int maeSubGrupoId) {
        this.maeSubGrupoId = maeSubGrupoId;
    }

    public String getMaeSubGrupoCodigo() {
        return maeSubGrupoCodigo;
    }

    public void setMaeSubGrupoCodigo(String maeSubGrupoCodigo) {
        this.maeSubGrupoCodigo = maeSubGrupoCodigo;
    }

    public String getMaeSubGrupoValor() {
        return maeSubGrupoValor;
    }

    public void setMaeSubGrupoValor(String maeSubGrupoValor) {
        this.maeSubGrupoValor = maeSubGrupoValor;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String getUsuarioElimina() {
        return usuarioElimina;
    }

    public void setUsuarioElimina(String usuarioElimina) {
        this.usuarioElimina = usuarioElimina;
    }

    public String getTerminalElimina() {
        return terminalElimina;
    }

    public void setTerminalElimina(String terminalElimina) {
        this.terminalElimina = terminalElimina;
    }

    public Date getFechaHoraElimina() {
        return fechaHoraElimina;
    }

    public void setFechaHoraElimina(Date fechaHoraElimina) {
        this.fechaHoraElimina = fechaHoraElimina;
    }

    public Usuario getGnUsuarioId() {
        return gnUsuarioId;
    }

    public void setGnUsuarioId(Usuario gnUsuarioId) {
        this.gnUsuarioId = gnUsuarioId;
    }

    @Override
    public String toString() {
        return "MsUsuarioSubgrupo{" + "id=" + id + ", maeGrupoId=" + maeGrupoId + ", maeGrupoCodigo=" + maeGrupoCodigo + ", maeGrupoValor=" + maeGrupoValor + ", maeSubGrupoId=" + maeSubGrupoId + ", maeSubGrupoCodigo=" + maeSubGrupoCodigo + ", maeSubGrupoValor=" + maeSubGrupoValor + ", activo=" + activo + ", usuarioElimina=" + usuarioElimina + ", terminalElimina=" + terminalElimina + ", fechaHoraElimina=" + fechaHoraElimina + ", gnUsuarioId=" + gnUsuarioId + '}';
    }
    
}
