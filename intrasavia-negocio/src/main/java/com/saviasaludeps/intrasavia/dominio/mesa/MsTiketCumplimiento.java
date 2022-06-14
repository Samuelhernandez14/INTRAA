/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.mesa;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author sgiraldov
 */
public class MsTiketCumplimiento extends Auditoria {
    
    private Integer id;
    private Date fechaHoraInicio;
    private Date fechaHoraFin;
    private Date fechaHoraFinReal;
    private boolean sustituido;
    private int maeGrupoId;
    private String maeGrupoCodigo;
    private String maeGrupoValor;
    private int maeSubGrupoId;
    private String maeSubGrupoCodigo;
    private String maeSubGrupoValor;
    private Integer maePrioridadId;
    private String maePrioridadCodigo;
    private String maePrioridadValor;
    private MsAns msAnsId;
    private MsTiket msTiketId;

    public MsTiketCumplimiento() {
    }

    public MsTiketCumplimiento(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(Date fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public Date getFechaHoraFin() {
        return fechaHoraFin;
    }

    public void setFechaHoraFin(Date fechaHoraFin) {
        this.fechaHoraFin = fechaHoraFin;
    }

    public Date getFechaHoraFinReal() {
        return fechaHoraFinReal;
    }

    public void setFechaHoraFinReal(Date fechaHoraFinReal) {
        this.fechaHoraFinReal = fechaHoraFinReal;
    }

    public boolean isSustituido() {
        return sustituido;
    }

    public void setSustituido(boolean sustituido) {
        this.sustituido = sustituido;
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

    public Integer getMaePrioridadId() {
        return maePrioridadId;
    }

    public void setMaePrioridadId(Integer maePrioridadId) {
        this.maePrioridadId = maePrioridadId;
    }

    public String getMaePrioridadCodigo() {
        return maePrioridadCodigo;
    }

    public void setMaePrioridadCodigo(String maePrioridadCodigo) {
        this.maePrioridadCodigo = maePrioridadCodigo;
    }

    public String getMaePrioridadValor() {
        return maePrioridadValor;
    }

    public void setMaePrioridadValor(String maePrioridadValor) {
        this.maePrioridadValor = maePrioridadValor;
    }

    public MsAns getMsAnsId() {
        return msAnsId;
    }

    public void setMsAnsId(MsAns msAnsId) {
        this.msAnsId = msAnsId;
    }

    public MsTiket getMsTiketId() {
        return msTiketId;
    }

    public void setMsTiketId(MsTiket msTiketId) {
        this.msTiketId = msTiketId;
    }

    @Override
    public String toString() {
        return "MsTiketCumplimiento{" + "id=" + id + ", fechaHoraInicio=" + fechaHoraInicio + ", fechaHoraFin=" + fechaHoraFin + ", fechaHoraFinReal=" + fechaHoraFinReal + ", sustituido=" + sustituido + ", maeGrupoId=" + maeGrupoId + ", maeGrupoCodigo=" + maeGrupoCodigo + ", maeGrupoValor=" + maeGrupoValor + ", maeSubGrupoId=" + maeSubGrupoId + ", maeSubGrupoCodigo=" + maeSubGrupoCodigo + ", maeSubGrupoValor=" + maeSubGrupoValor + ", maePrioridadId=" + maePrioridadId + ", maePrioridadCodigo=" + maePrioridadCodigo + ", maePrioridadValor=" + maePrioridadValor + ", msAnsId=" + msAnsId + ", msTiketId=" + msTiketId + '}';
    }
    
}
