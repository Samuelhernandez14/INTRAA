/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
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
 * @author sgiraldov
 */
@Entity
@Table(name = "afe_bdua_r4_reportados_savia")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findAll", query = "SELECT a FROM AfeBduaR4ReportadosSavia a"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findByIdBduaR4ReportadoSavia", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.idBduaR4ReportadoSavia = :idBduaR4ReportadoSavia"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findBySerialBdua", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.serialBdua = :serialBdua"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findByCodEpsDestino", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.codEpsDestino = :codEpsDestino"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findByTipoIdentificacionEpsDestino", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.tipoIdentificacionEpsDestino = :tipoIdentificacionEpsDestino"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findByIdentificacionEpsDestino", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.identificacionEpsDestino = :identificacionEpsDestino"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findByConsecutivoAprobacion", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.consecutivoAprobacion = :consecutivoAprobacion"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findByAprobacionNegacionTaa", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.aprobacionNegacionTaa = :aprobacionNegacionTaa"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findByCausalAprobacionNegacionTaa", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.causalAprobacionNegacionTaa = :causalAprobacionNegacionTaa"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findByFechaAprobacionNegacionTaa", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.fechaAprobacionNegacionTaa = :fechaAprobacionNegacionTaa"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findByMotivoAprobacionNegacionTaa", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.motivoAprobacionNegacionTaa = :motivoAprobacionNegacionTaa"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findByDepartamento", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.departamento = :departamento"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findByMunicipio", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.municipio = :municipio"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findByContratoAfil", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findByMesReporte", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.mesReporte = :mesReporte"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findByProcesoReporte", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.procesoReporte = :procesoReporte"),
    @NamedQuery(name = "AfeBduaR4ReportadosSavia.findByOrdenAnualidad", query = "SELECT a FROM AfeBduaR4ReportadosSavia a WHERE a.ordenAnualidad = :ordenAnualidad")})
public class AfeBduaR4ReportadosSavia implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_bdua_r4_reportado_savia")
    private Integer idBduaR4ReportadoSavia;
    @Size(max = 30)
    @Column(name = "serial_bdua")
    private String serialBdua;
    @Size(max = 12)
    @Column(name = "cod_eps_destino")
    private String codEpsDestino;
    @Size(max = 10)
    @Column(name = "tipo_identificacion_eps_destino")
    private String tipoIdentificacionEpsDestino;
    @Size(max = 50)
    @Column(name = "identificacion_eps_destino")
    private String identificacionEpsDestino;
    @Size(max = 12)
    @Column(name = "consecutivo_aprobacion")
    private String consecutivoAprobacion;
    @Size(max = 12)
    @Column(name = "aprobacion_negacion_taa")
    private String aprobacionNegacionTaa;
    @Size(max = 12)
    @Column(name = "causal_aprobacion_negacion_taa")
    private String causalAprobacionNegacionTaa;
    @Column(name = "fecha_aprobacion_negacion_taa")
    @Temporal(TemporalType.DATE)
    private Date fechaAprobacionNegacionTaa;
    @Size(max = 12)
    @Column(name = "motivo_aprobacion_negacion_taa")
    private String motivoAprobacionNegacionTaa;
    @Size(max = 4)
    @Column(name = "departamento")
    private String departamento;
    @Size(max = 6)
    @Column(name = "municipio")
    private String municipio;
    @Size(max = 50)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 50)
    @Column(name = "mes_reporte")
    private String mesReporte;
    @Size(max = 50)
    @Column(name = "proceso_reporte")
    private String procesoReporte;
    @Size(max = 50)
    @Column(name = "orden_anualidad")
    private String ordenAnualidad;

    public AfeBduaR4ReportadosSavia() {
    }

    public AfeBduaR4ReportadosSavia(Integer idBduaR4ReportadoSavia) {
        this.idBduaR4ReportadoSavia = idBduaR4ReportadoSavia;
    }

    public Integer getIdBduaR4ReportadoSavia() {
        return idBduaR4ReportadoSavia;
    }

    public void setIdBduaR4ReportadoSavia(Integer idBduaR4ReportadoSavia) {
        this.idBduaR4ReportadoSavia = idBduaR4ReportadoSavia;
    }

    public String getSerialBdua() {
        return serialBdua;
    }

    public void setSerialBdua(String serialBdua) {
        this.serialBdua = serialBdua;
    }

    public String getCodEpsDestino() {
        return codEpsDestino;
    }

    public void setCodEpsDestino(String codEpsDestino) {
        this.codEpsDestino = codEpsDestino;
    }

    public String getTipoIdentificacionEpsDestino() {
        return tipoIdentificacionEpsDestino;
    }

    public void setTipoIdentificacionEpsDestino(String tipoIdentificacionEpsDestino) {
        this.tipoIdentificacionEpsDestino = tipoIdentificacionEpsDestino;
    }

    public String getIdentificacionEpsDestino() {
        return identificacionEpsDestino;
    }

    public void setIdentificacionEpsDestino(String identificacionEpsDestino) {
        this.identificacionEpsDestino = identificacionEpsDestino;
    }

    public String getConsecutivoAprobacion() {
        return consecutivoAprobacion;
    }

    public void setConsecutivoAprobacion(String consecutivoAprobacion) {
        this.consecutivoAprobacion = consecutivoAprobacion;
    }

    public String getAprobacionNegacionTaa() {
        return aprobacionNegacionTaa;
    }

    public void setAprobacionNegacionTaa(String aprobacionNegacionTaa) {
        this.aprobacionNegacionTaa = aprobacionNegacionTaa;
    }

    public String getCausalAprobacionNegacionTaa() {
        return causalAprobacionNegacionTaa;
    }

    public void setCausalAprobacionNegacionTaa(String causalAprobacionNegacionTaa) {
        this.causalAprobacionNegacionTaa = causalAprobacionNegacionTaa;
    }

    public Date getFechaAprobacionNegacionTaa() {
        return fechaAprobacionNegacionTaa;
    }

    public void setFechaAprobacionNegacionTaa(Date fechaAprobacionNegacionTaa) {
        this.fechaAprobacionNegacionTaa = fechaAprobacionNegacionTaa;
    }

    public String getMotivoAprobacionNegacionTaa() {
        return motivoAprobacionNegacionTaa;
    }

    public void setMotivoAprobacionNegacionTaa(String motivoAprobacionNegacionTaa) {
        this.motivoAprobacionNegacionTaa = motivoAprobacionNegacionTaa;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getMesReporte() {
        return mesReporte;
    }

    public void setMesReporte(String mesReporte) {
        this.mesReporte = mesReporte;
    }

    public String getProcesoReporte() {
        return procesoReporte;
    }

    public void setProcesoReporte(String procesoReporte) {
        this.procesoReporte = procesoReporte;
    }

    public String getOrdenAnualidad() {
        return ordenAnualidad;
    }

    public void setOrdenAnualidad(String ordenAnualidad) {
        this.ordenAnualidad = ordenAnualidad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idBduaR4ReportadoSavia != null ? idBduaR4ReportadoSavia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfeBduaR4ReportadosSavia)) {
            return false;
        }
        AfeBduaR4ReportadosSavia other = (AfeBduaR4ReportadosSavia) object;
        if ((this.idBduaR4ReportadoSavia == null && other.idBduaR4ReportadoSavia != null) || (this.idBduaR4ReportadoSavia != null && !this.idBduaR4ReportadoSavia.equals(other.idBduaR4ReportadoSavia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfeBduaR4ReportadosSavia[ idBduaR4ReportadoSavia=" + idBduaR4ReportadoSavia + " ]";
    }
    
}
