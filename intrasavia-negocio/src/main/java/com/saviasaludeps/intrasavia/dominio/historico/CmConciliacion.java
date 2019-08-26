/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class CmConciliacion extends Auditoria{

    private Integer id;
    private long numConciliacion;
    private Integer idIps;
    private String nitIps;
    private String razonSocial;
    private String nomSede;
    private Date fecCorte;
    private Date fecProceso;
    private String representanteIps;
    private String representanteEps;
    private String municipioConciliacion;
    private String nomUsuarioConcilia;
    private String observacionConciliacion;
    private Date fecInicioVigencia;
    private Date fecFinVigencia;
    private String estConciliacion;
    private Date fecAnulacion;
    private String nomUsuarioAnula;
    private String motivoAnulacion;
    private String obsAnulacion;
    private List<CmConciliacionDetalle> cmConciliacionesDetallesList;

    public CmConciliacion() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public long getNumConciliacion() {
        return numConciliacion;
    }

    public void setNumConciliacion(long numConciliacion) {
        this.numConciliacion = numConciliacion;
    }

    public Integer getIdIps() {
        return idIps;
    }

    public void setIdIps(Integer idIps) {
        this.idIps = idIps;
    }

    public String getNitIps() {
        return nitIps;
    }

    public void setNitIps(String nitIps) {
        this.nitIps = nitIps;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getNomSede() {
        return nomSede;
    }

    public void setNomSede(String nomSede) {
        this.nomSede = nomSede;
    }

    public Date getFecCorte() {
        return fecCorte;
    }

    public void setFecCorte(Date fecCorte) {
        this.fecCorte = fecCorte;
    }

    public Date getFecProceso() {
        return fecProceso;
    }

    public void setFecProceso(Date fecProceso) {
        this.fecProceso = fecProceso;
    }

    public String getRepresentanteIps() {
        return representanteIps;
    }

    public void setRepresentanteIps(String representanteIps) {
        this.representanteIps = representanteIps;
    }

    public String getRepresentanteEps() {
        return representanteEps;
    }

    public void setRepresentanteEps(String representanteEps) {
        this.representanteEps = representanteEps;
    }

    public String getMunicipioConciliacion() {
        return municipioConciliacion;
    }

    public void setMunicipioConciliacion(String municipioConciliacion) {
        this.municipioConciliacion = municipioConciliacion;
    }

    public String getNomUsuarioConcilia() {
        return nomUsuarioConcilia;
    }

    public void setNomUsuarioConcilia(String nomUsuarioConcilia) {
        this.nomUsuarioConcilia = nomUsuarioConcilia;
    }

    public String getObservacionConciliacion() {
        return observacionConciliacion;
    }

    public void setObservacionConciliacion(String observacionConciliacion) {
        this.observacionConciliacion = observacionConciliacion;
    }

    public Date getFecInicioVigencia() {
        return fecInicioVigencia;
    }

    public void setFecInicioVigencia(Date fecInicioVigencia) {
        this.fecInicioVigencia = fecInicioVigencia;
    }

    public Date getFecFinVigencia() {
        return fecFinVigencia;
    }

    public void setFecFinVigencia(Date fecFinVigencia) {
        this.fecFinVigencia = fecFinVigencia;
    }

    public String getEstConciliacion() {
        return estConciliacion;
    }

    public void setEstConciliacion(String estConciliacion) {
        this.estConciliacion = estConciliacion;
    }

    public Date getFecAnulacion() {
        return fecAnulacion;
    }

    public void setFecAnulacion(Date fecAnulacion) {
        this.fecAnulacion = fecAnulacion;
    }

    public String getNomUsuarioAnula() {
        return nomUsuarioAnula;
    }

    public void setNomUsuarioAnula(String nomUsuarioAnula) {
        this.nomUsuarioAnula = nomUsuarioAnula;
    }

    public String getMotivoAnulacion() {
        return motivoAnulacion;
    }

    public void setMotivoAnulacion(String motivoAnulacion) {
        this.motivoAnulacion = motivoAnulacion;
    }

    public String getObsAnulacion() {
        return obsAnulacion;
    }

    public void setObsAnulacion(String obsAnulacion) {
        this.obsAnulacion = obsAnulacion;
    }

    public List<CmConciliacionDetalle> getCmConciliacionesDetallesList() {
        return cmConciliacionesDetallesList;
    }

    public void setCmConciliacionesDetallesList(List<CmConciliacionDetalle> cmConciliacionesDetallesList) {
        this.cmConciliacionesDetallesList = cmConciliacionesDetallesList;
    }

    @Override
    public String toString() {
        return "CmConciliacion{" + "id=" + id + ", numConciliacion=" + numConciliacion + ", idIps=" + idIps + ", nitIps=" + nitIps + ", razonSocial=" + razonSocial + ", nomSede=" + nomSede + ", fecCorte=" + fecCorte + ", fecProceso=" + fecProceso + ", representanteIps=" + representanteIps + ", representanteEps=" + representanteEps + ", municipioConciliacion=" + municipioConciliacion + ", nomUsuarioConcilia=" + nomUsuarioConcilia + ", observacionConciliacion=" + observacionConciliacion + ", fecInicioVigencia=" + fecInicioVigencia + ", fecFinVigencia=" + fecFinVigencia + ", estConciliacion=" + estConciliacion + ", fecAnulacion=" + fecAnulacion + ", nomUsuarioAnula=" + nomUsuarioAnula + ", motivoAnulacion=" + motivoAnulacion + ", obsAnulacion=" + obsAnulacion + ", cmConciliacionesDetallesList=" + cmConciliacionesDetallesList + '}';
    }
      
}
