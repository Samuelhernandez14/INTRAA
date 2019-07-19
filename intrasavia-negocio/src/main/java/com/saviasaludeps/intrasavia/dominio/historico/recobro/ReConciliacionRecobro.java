/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico.recobro;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author Fabian Coronel
 */
public class ReConciliacionRecobro implements Serializable{

    private static final long serialVersionUID = 1L;
    private Integer id;
    private long numConciliacion;
    private String tipoRecobro;
    private String nitIps;
    private String razonSocial;
    private Date fecCorte;
    private Date fecProceso;
    private Date fecReunion;
    private Date horReunion;
    private String representanteIps;
    private String representanteEps;
    private String municipioConciliacion;
    private String nomUsuario;
    private String observacion;
    private List<ReConciliacionRecobroDetalle> listaReConciliacionRecobrosDetalles;

    public ReConciliacionRecobro() {
    }

    public ReConciliacionRecobro(Integer id) {
        this.id = id;
    }

    public ReConciliacionRecobro(Integer id, long numConciliacion, String tipoRecobro, String nitIps, String razonSocial, Date fecCorte, Date fecProceso, Date fecReunion, Date horReunion, String nomUsuario) {
        this.id = id;
        this.numConciliacion = numConciliacion;
        this.tipoRecobro = tipoRecobro;
        this.nitIps = nitIps;
        this.razonSocial = razonSocial;
        this.fecCorte = fecCorte;
        this.fecProceso = fecProceso;
        this.fecReunion = fecReunion;
        this.horReunion = horReunion;
        this.nomUsuario = nomUsuario;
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

    public String getTipoRecobro() {
        return tipoRecobro;
    }

    public void setTipoRecobro(String tipoRecobro) {
        this.tipoRecobro = tipoRecobro;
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

    public Date getFecReunion() {
        return fecReunion;
    }

    public void setFecReunion(Date fecReunion) {
        this.fecReunion = fecReunion;
    }

    public Date getHorReunion() {
        return horReunion;
    }

    public void setHorReunion(Date horReunion) {
        this.horReunion = horReunion;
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

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public List<ReConciliacionRecobroDetalle> getListaReConciliacionRecobrosDetalles() {
        return listaReConciliacionRecobrosDetalles;
    }

    public void setListaReConciliacionRecobrosDetalles(List<ReConciliacionRecobroDetalle> listaReConciliacionRecobrosDetalles) {
        this.listaReConciliacionRecobrosDetalles = listaReConciliacionRecobrosDetalles;
    }

    @Override
    public String toString() {
        return "ReConciliacionRecobro{" + "id=" + id + ", numConciliacion=" + numConciliacion + ", tipoRecobro=" + tipoRecobro + ", nitIps=" + nitIps + ", razonSocial=" + razonSocial + ", fecCorte=" + fecCorte + ", fecProceso=" + fecProceso + ", fecReunion=" + fecReunion + ", horReunion=" + horReunion + ", representanteIps=" + representanteIps + ", representanteEps=" + representanteEps + ", municipioConciliacion=" + municipioConciliacion + ", nomUsuario=" + nomUsuario + ", observacion=" + observacion + ", listaReConciliacionRecobrosDetalles=" + listaReConciliacionRecobrosDetalles + '}';
    }
    
}
