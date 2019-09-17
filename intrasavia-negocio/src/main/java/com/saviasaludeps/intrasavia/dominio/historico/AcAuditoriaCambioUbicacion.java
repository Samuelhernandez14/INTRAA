/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class AcAuditoriaCambioUbicacion extends Auditoria {

    private Integer id;
    private BigInteger consecutivoCambioUbicacion;
    private long numAuditoria;
    private String ubicacionAnterior;
    private String camaAnterior;
    private String ubicacionNueva;
    private String camaNueva;
    private Date fecCambioUbicacion;
    private String usuarioRealizaCambioUbicacion;
    private Date fecProcesoUbicacion;
    private AcAuditoria auditoria;
    private MaUsuarioSistema AsuarioSistema;

    public AcAuditoriaCambioUbicacion() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigInteger getConsecutivoCambioUbicacion() {
        return consecutivoCambioUbicacion;
    }

    public void setConsecutivoCambioUbicacion(BigInteger consecutivoCambioUbicacion) {
        this.consecutivoCambioUbicacion = consecutivoCambioUbicacion;
    }

    public long getNumAuditoria() {
        return numAuditoria;
    }

    public void setNumAuditoria(long numAuditoria) {
        this.numAuditoria = numAuditoria;
    }

    public String getUbicacionAnterior() {
        return ubicacionAnterior;
    }

    public void setUbicacionAnterior(String ubicacionAnterior) {
        this.ubicacionAnterior = ubicacionAnterior;
    }

    public String getCamaAnterior() {
        return camaAnterior;
    }

    public void setCamaAnterior(String camaAnterior) {
        this.camaAnterior = camaAnterior;
    }

    public String getUbicacionNueva() {
        return ubicacionNueva;
    }

    public void setUbicacionNueva(String ubicacionNueva) {
        this.ubicacionNueva = ubicacionNueva;
    }

    public String getCamaNueva() {
        return camaNueva;
    }

    public void setCamaNueva(String camaNueva) {
        this.camaNueva = camaNueva;
    }

    public Date getFecCambioUbicacion() {
        return fecCambioUbicacion;
    }

    public void setFecCambioUbicacion(Date fecCambioUbicacion) {
        this.fecCambioUbicacion = fecCambioUbicacion;
    }

    public String getUsuarioRealizaCambioUbicacion() {
        return usuarioRealizaCambioUbicacion;
    }

    public void setUsuarioRealizaCambioUbicacion(String usuarioRealizaCambioUbicacion) {
        this.usuarioRealizaCambioUbicacion = usuarioRealizaCambioUbicacion;
    }

    public Date getFecProcesoUbicacion() {
        return fecProcesoUbicacion;
    }

    public void setFecProcesoUbicacion(Date fecProcesoUbicacion) {
        this.fecProcesoUbicacion = fecProcesoUbicacion;
    }

    public AcAuditoria getAuditoria() {
        return auditoria;
    }

    public void setAuditoria(AcAuditoria auditoria) {
        this.auditoria = auditoria;
    }

    public MaUsuarioSistema getAsuarioSistema() {
        return AsuarioSistema;
    }

    public void setAsuarioSistema(MaUsuarioSistema AsuarioSistema) {
        this.AsuarioSistema = AsuarioSistema;
    }

    @Override
    public String toString() {
        return "AcAuditoriasCambiosUbicaciones{" + "id=" + id + ", consecutivoCambioUbicacion=" + consecutivoCambioUbicacion + ", numAuditoria=" + numAuditoria + ", ubicacionAnterior=" + ubicacionAnterior + ", camaAnterior=" + camaAnterior + ", ubicacionNueva=" + ubicacionNueva + ", camaNueva=" + camaNueva + ", fecCambioUbicacion=" + fecCambioUbicacion + ", usuarioRealizaCambioUbicacion=" + usuarioRealizaCambioUbicacion + ", fecProcesoUbicacion=" + fecProcesoUbicacion + ", auditoria=" + auditoria + ", AsuarioSistema=" + AsuarioSistema + '}';
    }

    
}
