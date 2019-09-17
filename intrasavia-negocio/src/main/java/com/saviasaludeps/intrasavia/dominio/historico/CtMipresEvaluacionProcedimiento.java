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
public class CtMipresEvaluacionProcedimiento extends Auditoria {

    private Integer id;
    private String numPrescripcion;
    private String consecutivoOrden;
    private String analisis;
    private String conceptoEvaluacion;
    private String codGrupo;
    private String codServicio;
    private Integer numOrden;
    private Integer cantAutorizar;
    private String nombreUsuario;
    private Date fecEvaluacion;
    private String codEvaluacion;
    private String causaNoEntrega;
    private String numPrescripcionAsociada;
    private String consecutivoOrdenAsociada;
    private CtMipresPrescripcionObj idMipresPrescripcion;
    private MaGrupoServicio grupoServicio;
    private MaServicio servicio;
    private MaUsuarioSistema usuarioSistema;

    public CtMipresEvaluacionProcedimiento() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumPrescripcion() {
        return numPrescripcion;
    }

    public void setNumPrescripcion(String numPrescripcion) {
        this.numPrescripcion = numPrescripcion;
    }

    public String getConsecutivoOrden() {
        return consecutivoOrden;
    }

    public void setConsecutivoOrden(String consecutivoOrden) {
        this.consecutivoOrden = consecutivoOrden;
    }

    public String getAnalisis() {
        return analisis;
    }

    public void setAnalisis(String analisis) {
        this.analisis = analisis;
    }

    public String getConceptoEvaluacion() {
        return conceptoEvaluacion;
    }

    public void setConceptoEvaluacion(String conceptoEvaluacion) {
        this.conceptoEvaluacion = conceptoEvaluacion;
    }

    public String getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(String codGrupo) {
        this.codGrupo = codGrupo;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public Integer getNumOrden() {
        return numOrden;
    }

    public void setNumOrden(Integer numOrden) {
        this.numOrden = numOrden;
    }

    public Integer getCantAutorizar() {
        return cantAutorizar;
    }

    public void setCantAutorizar(Integer cantAutorizar) {
        this.cantAutorizar = cantAutorizar;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public Date getFecEvaluacion() {
        return fecEvaluacion;
    }

    public void setFecEvaluacion(Date fecEvaluacion) {
        this.fecEvaluacion = fecEvaluacion;
    }

    public String getCodEvaluacion() {
        return codEvaluacion;
    }

    public void setCodEvaluacion(String codEvaluacion) {
        this.codEvaluacion = codEvaluacion;
    }

    public String getCausaNoEntrega() {
        return causaNoEntrega;
    }

    public void setCausaNoEntrega(String causaNoEntrega) {
        this.causaNoEntrega = causaNoEntrega;
    }

    public String getNumPrescripcionAsociada() {
        return numPrescripcionAsociada;
    }

    public void setNumPrescripcionAsociada(String numPrescripcionAsociada) {
        this.numPrescripcionAsociada = numPrescripcionAsociada;
    }

    public String getConsecutivoOrdenAsociada() {
        return consecutivoOrdenAsociada;
    }

    public void setConsecutivoOrdenAsociada(String consecutivoOrdenAsociada) {
        this.consecutivoOrdenAsociada = consecutivoOrdenAsociada;
    }

    public CtMipresPrescripcionObj getIdMipresPrescripcion() {
        return idMipresPrescripcion;
    }

    public void setIdMipresPrescripcion(CtMipresPrescripcionObj idMipresPrescripcion) {
        this.idMipresPrescripcion = idMipresPrescripcion;
    }

    public MaGrupoServicio getGrupoServicio() {
        return grupoServicio;
    }

    public void setGrupoServicio(MaGrupoServicio grupoServicio) {
        this.grupoServicio = grupoServicio;
    }

    public MaServicio getServicio() {
        return servicio;
    }

    public void setServicio(MaServicio servicio) {
        this.servicio = servicio;
    }

    public MaUsuarioSistema getUsuarioSistema() {
        return usuarioSistema;
    }

    public void setUsuarioSistema(MaUsuarioSistema usuarioSistema) {
        this.usuarioSistema = usuarioSistema;
    }
    
    @Override
    public String toString() {
        return "CtMipresEvaluacionProcedimientos{" + "id=" + id + ", numPrescripcion=" + numPrescripcion + ", consecutivoOrden=" + consecutivoOrden + ", analisis=" + analisis + ", conceptoEvaluacion=" + conceptoEvaluacion + ", codGrupo=" + codGrupo + ", codServicio=" + codServicio + ", numOrden=" + numOrden + ", cantAutorizar=" + cantAutorizar + ", nombreUsuario=" + nombreUsuario + ", fecEvaluacion=" + fecEvaluacion + ", codEvaluacion=" + codEvaluacion + ", causaNoEntrega=" + causaNoEntrega + ", numPrescripcionAsociada=" + numPrescripcionAsociada + ", consecutivoOrdenAsociada=" + consecutivoOrdenAsociada + ", idMipresPrescripcion=" + idMipresPrescripcion + ", grupoServicio=" + grupoServicio + ", servicio=" + servicio + ", usuarioSistema=" + usuarioSistema + '}';
    }
    
}
