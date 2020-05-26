/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author drgiraldo
 */
@Entity
@Table(name = "cm_sincronizaciones", catalog = "intra_savia", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmSincronizaciones.findAll", query = "SELECT c FROM CmSincronizaciones c")
    , @NamedQuery(name = "CmSincronizaciones.findById", query = "SELECT c FROM CmSincronizaciones c WHERE c.id = :id")
    , @NamedQuery(name = "CmSincronizaciones.findByFechaHoraEnvio", query = "SELECT c FROM CmSincronizaciones c WHERE c.fechaHoraEnvio = :fechaHoraEnvio")
    , @NamedQuery(name = "CmSincronizaciones.findByCodigoRetorno", query = "SELECT c FROM CmSincronizaciones c WHERE c.codigoRetorno = :codigoRetorno")
    , @NamedQuery(name = "CmSincronizaciones.findByCodigoRespuesta", query = "SELECT c FROM CmSincronizaciones c WHERE c.codigoRespuesta = :codigoRespuesta")
    , @NamedQuery(name = "CmSincronizaciones.findByMensajeRespuesta", query = "SELECT c FROM CmSincronizaciones c WHERE c.mensajeRespuesta = :mensajeRespuesta")
    , @NamedQuery(name = "CmSincronizaciones.findByFechaHoraRespuesta", query = "SELECT c FROM CmSincronizaciones c WHERE c.fechaHoraRespuesta = :fechaHoraRespuesta")})
public class CmSincronizaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Column(name = "json_envio")
    private byte[] jsonEnvio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_envio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraEnvio;
    @Lob
    @Column(name = "json_respuesta")
    private byte[] jsonRespuesta;
    @Basic(optional = false)
    @NotNull
    @Column(name = "codigo_retorno")
    private int codigoRetorno;
    @Basic(optional = false)
    @NotNull
    @Column(name = "codigo_respuesta")
    private int codigoRespuesta;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "mensaje_respuesta")
    private String mensajeRespuesta;
    @Column(name = "fecha_hora_respuesta")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraRespuesta;
    @JoinColumn(name = "cm_glosa_respuestas_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private CmGlosaRespuestas cmGlosaRespuestasId;
    @JoinColumn(name = "cm_radicados_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private CmRadicados cmRadicadosId;

    public CmSincronizaciones() {
    }

    public CmSincronizaciones(Integer id) {
        this.id = id;
    }

    public CmSincronizaciones(Integer id, byte[] jsonEnvio, Date fechaHoraEnvio, int codigoRetorno, int codigoRespuesta, String mensajeRespuesta) {
        this.id = id;
        this.jsonEnvio = jsonEnvio;
        this.fechaHoraEnvio = fechaHoraEnvio;
        this.codigoRetorno = codigoRetorno;
        this.codigoRespuesta = codigoRespuesta;
        this.mensajeRespuesta = mensajeRespuesta;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public byte[] getJsonEnvio() {
        return jsonEnvio;
    }

    public void setJsonEnvio(byte[] jsonEnvio) {
        this.jsonEnvio = jsonEnvio;
    }

    public Date getFechaHoraEnvio() {
        return fechaHoraEnvio;
    }

    public void setFechaHoraEnvio(Date fechaHoraEnvio) {
        this.fechaHoraEnvio = fechaHoraEnvio;
    }

    public byte[] getJsonRespuesta() {
        return jsonRespuesta;
    }

    public void setJsonRespuesta(byte[] jsonRespuesta) {
        this.jsonRespuesta = jsonRespuesta;
    }

    public int getCodigoRetorno() {
        return codigoRetorno;
    }

    public void setCodigoRetorno(int codigoRetorno) {
        this.codigoRetorno = codigoRetorno;
    }

    public int getCodigoRespuesta() {
        return codigoRespuesta;
    }

    public void setCodigoRespuesta(int codigoRespuesta) {
        this.codigoRespuesta = codigoRespuesta;
    }

    public String getMensajeRespuesta() {
        return mensajeRespuesta;
    }

    public void setMensajeRespuesta(String mensajeRespuesta) {
        this.mensajeRespuesta = mensajeRespuesta;
    }

    public Date getFechaHoraRespuesta() {
        return fechaHoraRespuesta;
    }

    public void setFechaHoraRespuesta(Date fechaHoraRespuesta) {
        this.fechaHoraRespuesta = fechaHoraRespuesta;
    }

    public CmGlosaRespuestas getCmGlosaRespuestasId() {
        return cmGlosaRespuestasId;
    }

    public void setCmGlosaRespuestasId(CmGlosaRespuestas cmGlosaRespuestasId) {
        this.cmGlosaRespuestasId = cmGlosaRespuestasId;
    }

    public CmRadicados getCmRadicadosId() {
        return cmRadicadosId;
    }

    public void setCmRadicadosId(CmRadicados cmRadicadosId) {
        this.cmRadicadosId = cmRadicadosId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmSincronizaciones)) {
            return false;
        }
        CmSincronizaciones other = (CmSincronizaciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.CmSincronizaciones[ id=" + id + " ]";
    }
    
}
