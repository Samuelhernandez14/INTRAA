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
public class CtMipresEvaluacionMedicamento extends Auditoria{

    private Integer id;
    private String numPrescripcion;
    private String consecutivoOrden;
    private String analisis;
    private String conceptoEvaluacion;
    private String codGrupo;
    private String codServicio;
    private String grupoTerapeutico;
    private Integer numOrden;
    private Integer cantidadAutorizar;
    private String nombreUsuario;
    private Date fecEvaluacion;
    private String codEvaluacion;
    private String causaNoEntrega;
    private Boolean requiereCantidadDiferida;
    private Integer canAutorizada1;
    private Integer canAutorizada2;
    private Integer canAutorizada3;
    private Integer canAutorizada4;
    private Integer canAutorizada5;
    private Integer canAutorizada6;
    private Integer canAutorizada7;
    private Integer canAutorizada8;
    private Integer canAutorizada9;
    private Integer canAutorizada10;
    private Integer canAutorizada11;
    private Integer canAutorizada12;
    private String numPrescripcionAsociada;
    private String consecutivoOrdenAsociada;
    private CtMipresPrescripcionObj idMipresPrescripcion;
    private MaGrupoServicio grupoServicio;
    private MaServicio servicio;
    private MaUsuarioSistema usuarioSistema;

    public CtMipresEvaluacionMedicamento() {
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

    public String getGrupoTerapeutico() {
        return grupoTerapeutico;
    }

    public void setGrupoTerapeutico(String grupoTerapeutico) {
        this.grupoTerapeutico = grupoTerapeutico;
    }

    public Integer getNumOrden() {
        return numOrden;
    }

    public void setNumOrden(Integer numOrden) {
        this.numOrden = numOrden;
    }

    public Integer getCantidadAutorizar() {
        return cantidadAutorizar;
    }

    public void setCantidadAutorizar(Integer cantidadAutorizar) {
        this.cantidadAutorizar = cantidadAutorizar;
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

    public Boolean getRequiereCantidadDiferida() {
        return requiereCantidadDiferida;
    }

    public void setRequiereCantidadDiferida(Boolean requiereCantidadDiferida) {
        this.requiereCantidadDiferida = requiereCantidadDiferida;
    }

    public Integer getCanAutorizada1() {
        return canAutorizada1;
    }

    public void setCanAutorizada1(Integer canAutorizada1) {
        this.canAutorizada1 = canAutorizada1;
    }

    public Integer getCanAutorizada2() {
        return canAutorizada2;
    }

    public void setCanAutorizada2(Integer canAutorizada2) {
        this.canAutorizada2 = canAutorizada2;
    }

    public Integer getCanAutorizada3() {
        return canAutorizada3;
    }

    public void setCanAutorizada3(Integer canAutorizada3) {
        this.canAutorizada3 = canAutorizada3;
    }

    public Integer getCanAutorizada4() {
        return canAutorizada4;
    }

    public void setCanAutorizada4(Integer canAutorizada4) {
        this.canAutorizada4 = canAutorizada4;
    }

    public Integer getCanAutorizada5() {
        return canAutorizada5;
    }

    public void setCanAutorizada5(Integer canAutorizada5) {
        this.canAutorizada5 = canAutorizada5;
    }

    public Integer getCanAutorizada6() {
        return canAutorizada6;
    }

    public void setCanAutorizada6(Integer canAutorizada6) {
        this.canAutorizada6 = canAutorizada6;
    }

    public Integer getCanAutorizada7() {
        return canAutorizada7;
    }

    public void setCanAutorizada7(Integer canAutorizada7) {
        this.canAutorizada7 = canAutorizada7;
    }

    public Integer getCanAutorizada8() {
        return canAutorizada8;
    }

    public void setCanAutorizada8(Integer canAutorizada8) {
        this.canAutorizada8 = canAutorizada8;
    }

    public Integer getCanAutorizada9() {
        return canAutorizada9;
    }

    public void setCanAutorizada9(Integer canAutorizada9) {
        this.canAutorizada9 = canAutorizada9;
    }

    public Integer getCanAutorizada10() {
        return canAutorizada10;
    }

    public void setCanAutorizada10(Integer canAutorizada10) {
        this.canAutorizada10 = canAutorizada10;
    }

    public Integer getCanAutorizada11() {
        return canAutorizada11;
    }

    public void setCanAutorizada11(Integer canAutorizada11) {
        this.canAutorizada11 = canAutorizada11;
    }

    public Integer getCanAutorizada12() {
        return canAutorizada12;
    }

    public void setCanAutorizada12(Integer canAutorizada12) {
        this.canAutorizada12 = canAutorizada12;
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
        return "CtMipresEvaluacionMedicamentos{" + "id=" + id + ", numPrescripcion=" + numPrescripcion + ", consecutivoOrden=" + consecutivoOrden + ", analisis=" + analisis + ", conceptoEvaluacion=" + conceptoEvaluacion + ", codGrupo=" + codGrupo + ", codServicio=" + codServicio + ", grupoTerapeutico=" + grupoTerapeutico + ", numOrden=" + numOrden + ", cantidadAutorizar=" + cantidadAutorizar + ", nombreUsuario=" + nombreUsuario + ", fecEvaluacion=" + fecEvaluacion + ", codEvaluacion=" + codEvaluacion + ", causaNoEntrega=" + causaNoEntrega + ", requiereCantidadDiferida=" + requiereCantidadDiferida + ", canAutorizada1=" + canAutorizada1 + ", canAutorizada2=" + canAutorizada2 + ", canAutorizada3=" + canAutorizada3 + ", canAutorizada4=" + canAutorizada4 + ", canAutorizada5=" + canAutorizada5 + ", canAutorizada6=" + canAutorizada6 + ", canAutorizada7=" + canAutorizada7 + ", canAutorizada8=" + canAutorizada8 + ", canAutorizada9=" + canAutorizada9 + ", canAutorizada10=" + canAutorizada10 + ", canAutorizada11=" + canAutorizada11 + ", canAutorizada12=" + canAutorizada12 + ", numPrescripcionAsociada=" + numPrescripcionAsociada + ", consecutivoOrdenAsociada=" + consecutivoOrdenAsociada + ", idMipresPrescripcion=" + idMipresPrescripcion + ", grupoServicio=" + grupoServicio + ", servicio=" + servicio + ", usuarioSistema=" + usuarioSistema + '}';
    }

}
