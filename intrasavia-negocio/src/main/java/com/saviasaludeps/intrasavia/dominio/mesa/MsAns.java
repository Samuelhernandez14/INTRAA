/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.mesa;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestro;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;
import java.util.List;

/**
 *
 * @author sgiraldov
 */
public class MsAns extends Auditoria {
    
    private Integer id;
    private int maeGrupoId;
    private String maeGrupoCodigo;
    private String maeGrupoValor;
    private int maeSubGrupoId;
    private String maeSubGrupoCodigo;
    private String maeSubGrupoValor;
    private int maeTipoTiketId;
    private String maeTipoTiketCodigo;
    private String maeTipoTiketValor;
    private int maePrioridadId;
    private String maePrioridadCodigo;
    private String maePrioridadValor;
    private boolean activo;
    private int horas;
    private int minutos;
    private String usuarioElimina;
    private String terminalElimina;
    private Date fechaHoraElimina;
    private List<MsTiketCumplimiento> msTiketCumplimientoList;
    
    //Variables
    private GnMaestro maeGrupo;
    private GnMaestro maeSubGrupo;
    private GnMaestro maeTipoTiket;
    private GnMaestro maePrioridad;

    public MsAns() {
    }

    public MsAns(Integer id) {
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

    public int getMaeTipoTiketId() {
        return maeTipoTiketId;
    }

    public void setMaeTipoTiketId(int maeTipoTiketId) {
        this.maeTipoTiketId = maeTipoTiketId;
    }

    public String getMaeTipoTiketCodigo() {
        return maeTipoTiketCodigo;
    }

    public void setMaeTipoTiketCodigo(String maeTipoTiketCodigo) {
        this.maeTipoTiketCodigo = maeTipoTiketCodigo;
    }

    public String getMaeTipoTiketValor() {
        return maeTipoTiketValor;
    }

    public void setMaeTipoTiketValor(String maeTipoTiketValor) {
        this.maeTipoTiketValor = maeTipoTiketValor;
    }

    public int getMaePrioridadId() {
        return maePrioridadId;
    }

    public void setMaePrioridadId(int maePrioridadId) {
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

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public int getMinutos() {
        return minutos;
    }

    public void setMinutos(int minutos) {
        this.minutos = minutos;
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

    public List<MsTiketCumplimiento> getMsTiketCumplimientoList() {
        return msTiketCumplimientoList;
    }

    public void setMsTiketCumplimientoList(List<MsTiketCumplimiento> msTiketCumplimientoList) {
        this.msTiketCumplimientoList = msTiketCumplimientoList;
    }

    public GnMaestro getMaeGrupo() {
        return maeGrupo;
    }

    public void setMaeGrupo(GnMaestro maeGrupo) {
        this.maeGrupo = maeGrupo;
    }

    public GnMaestro getMaeSubGrupo() {
        return maeSubGrupo;
    }

    public void setMaeSubGrupo(GnMaestro maeSubGrupo) {
        this.maeSubGrupo = maeSubGrupo;
    }

    public GnMaestro getMaeTipoTiket() {
        return maeTipoTiket;
    }

    public void setMaeTipoTiket(GnMaestro maeTipoTiket) {
        this.maeTipoTiket = maeTipoTiket;
    }

    public GnMaestro getMaePrioridad() {
        return maePrioridad;
    }

    public void setMaePrioridad(GnMaestro maePrioridad) {
        this.maePrioridad = maePrioridad;
    }
    
    //Metodos
    private String getStrActivo() {
        if (isActivo()) {
            return "Si";
        } else {
            return "No";
        }
    }

    @Override
    public String toString() {
        return "MsAns{" + "id=" + id + ", maeGrupoId=" + maeGrupoId + ", maeGrupoCodigo=" + maeGrupoCodigo + ", maeGrupoValor=" + maeGrupoValor + ", maeSubGrupoId=" + maeSubGrupoId + ", maeSubGrupoCodigo=" + maeSubGrupoCodigo + ", maeSubGrupoValor=" + maeSubGrupoValor + ", maeTipoTiketId=" + maeTipoTiketId + ", maeTipoTiketCodigo=" + maeTipoTiketCodigo + ", maeTipoTiketValor=" + maeTipoTiketValor + ", maePrioridadId=" + maePrioridadId + ", maePrioridadCodigo=" + maePrioridadCodigo + ", maePrioridadValor=" + maePrioridadValor + ", activo=" + activo + ", horas=" + horas + ", minutos=" + minutos + ", usuarioElimina=" + usuarioElimina + ", terminalElimina=" + terminalElimina + ", fechaHoraElimina=" + fechaHoraElimina + '}';
    }
    
    
    
}
