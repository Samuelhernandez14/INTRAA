/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.mesa;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.List;

/**
 *
 * @author sgiraldov
 */
public class MsTiket extends Auditoria {
    
    private Integer id;
    private Integer maeGrupoId;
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
    private List<MsHistorico> msHistoricoList;
    private Usuario gnUsuarioIdResponsable;
    private Usuario gnUsuarioIdAsignado;
    private MsCategoria msCategoriaId;
    private MsServicio msServicioId;
    private MsSolicitud msSolicitudeId;
    private List<MsGestion> msGestionList;
    private List<MsTiketCumplimiento> msTiketCumplimientoList;
    private List<MsAdjunto> msAdjuntoList;

    public MsTiket() {
    }

    public MsTiket(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getMaeGrupoId() {
        return maeGrupoId;
    }

    public void setMaeGrupoId(Integer maeGrupoId) {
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

    public List<MsHistorico> getMsHistoricoList() {
        return msHistoricoList;
    }

    public void setMsHistoricoList(List<MsHistorico> msHistoricoList) {
        this.msHistoricoList = msHistoricoList;
    }

    public Usuario getGnUsuarioIdResponsable() {
        return gnUsuarioIdResponsable;
    }

    public void setGnUsuarioIdResponsable(Usuario gnUsuarioIdResponsable) {
        this.gnUsuarioIdResponsable = gnUsuarioIdResponsable;
    }

    public Usuario getGnUsuarioIdAsignado() {
        return gnUsuarioIdAsignado;
    }

    public void setGnUsuarioIdAsignado(Usuario gnUsuarioIdAsignado) {
        this.gnUsuarioIdAsignado = gnUsuarioIdAsignado;
    }

    public MsCategoria getMsCategoriaId() {
        return msCategoriaId;
    }

    public void setMsCategoriaId(MsCategoria msCategoriaId) {
        this.msCategoriaId = msCategoriaId;
    }

    public MsServicio getMsServicioId() {
        return msServicioId;
    }

    public void setMsServicioId(MsServicio msServicioId) {
        this.msServicioId = msServicioId;
    }

    public MsSolicitud getMsSolicitudeId() {
        return msSolicitudeId;
    }

    public void setMsSolicitudeId(MsSolicitud msSolicitudeId) {
        this.msSolicitudeId = msSolicitudeId;
    }

    public List<MsGestion> getMsGestionList() {
        return msGestionList;
    }

    public void setMsGestionList(List<MsGestion> msGestionList) {
        this.msGestionList = msGestionList;
    }

    public List<MsTiketCumplimiento> getMsTiketCumplimientoList() {
        return msTiketCumplimientoList;
    }

    public void setMsTiketCumplimientoList(List<MsTiketCumplimiento> msTiketCumplimientoList) {
        this.msTiketCumplimientoList = msTiketCumplimientoList;
    }

    public List<MsAdjunto> getMsAdjuntoList() {
        return msAdjuntoList;
    }

    public void setMsAdjuntoList(List<MsAdjunto> msAdjuntoList) {
        this.msAdjuntoList = msAdjuntoList;
    }

    @Override
    public String toString() {
        return "MsTiket{" + "id=" + id + ", maeGrupoId=" + maeGrupoId + ", maeGrupoCodigo=" + maeGrupoCodigo + ", maeGrupoValor=" + maeGrupoValor + ", maeSubGrupoId=" + maeSubGrupoId + ", maeSubGrupoCodigo=" + maeSubGrupoCodigo + ", maeSubGrupoValor=" + maeSubGrupoValor + ", maeTipoTiketId=" + maeTipoTiketId + ", maeTipoTiketCodigo=" + maeTipoTiketCodigo + ", maeTipoTiketValor=" + maeTipoTiketValor + ", maePrioridadId=" + maePrioridadId + ", maePrioridadCodigo=" + maePrioridadCodigo + ", maePrioridadValor=" + maePrioridadValor + ", gnUsuarioIdResponsable=" + gnUsuarioIdResponsable + ", gnUsuarioIdAsignado=" + gnUsuarioIdAsignado + ", msCategoriaId=" + msCategoriaId + ", msServicioId=" + msServicioId + ", msSolicitudeId=" + msSolicitudeId + '}';
    }
    
}
