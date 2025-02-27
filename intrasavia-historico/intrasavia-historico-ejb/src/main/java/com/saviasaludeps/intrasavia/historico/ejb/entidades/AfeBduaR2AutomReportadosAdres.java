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
@Table(name = "afe_bdua_r2_autom_reportados_adres")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findAll", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByIdBduaR2AutomReportadoAdres", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.idBduaR2AutomReportadoAdres = :idBduaR2AutomReportadoAdres"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findBySerialBdua", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.serialBdua = :serialBdua"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByCosepsDestino", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.cosepsDestino = :cosepsDestino"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByTipoIdentificacionEpsDestino", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.tipoIdentificacionEpsDestino = :tipoIdentificacionEpsDestino"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByIdentificacionEpsDestino", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.identificacionEpsDestino = :identificacionEpsDestino"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByPrimerApellido", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.primerApellido = :primerApellido"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findBySegundoApellido", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.segundoApellido = :segundoApellido"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByPrimerNombre", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.primerNombre = :primerNombre"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findBySegundoNombre", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.segundoNombre = :segundoNombre"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByFecAfiliacion", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.fecAfiliacion = :fecAfiliacion"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByFecInicioCompensacion", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.fecInicioCompensacion = :fecInicioCompensacion"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByTipoIdentificacionCotizante", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.tipoIdentificacionCotizante = :tipoIdentificacionCotizante"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByIdentificacionCotizante", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.identificacionCotizante = :identificacionCotizante"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByParentesco", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.parentesco = :parentesco"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByDepartamento", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.departamento = :departamento"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByMunicipio", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.municipio = :municipio"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByContratoAfil", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByMesReporte", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.mesReporte = :mesReporte"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByProcesoReporte", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.procesoReporte = :procesoReporte"),
    @NamedQuery(name = "AfeBduaR2AutomReportadosAdres.findByOrdenAnualidad", query = "SELECT a FROM AfeBduaR2AutomReportadosAdres a WHERE a.ordenAnualidad = :ordenAnualidad")})
public class AfeBduaR2AutomReportadosAdres implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_bdua_r2_autom_reportado_adres")
    private Integer idBduaR2AutomReportadoAdres;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 15)
    @Column(name = "serial_bdua")
    private String serialBdua;
    @Size(max = 6)
    @Column(name = "cos_eps_Destino")
    private String cosepsDestino;
    @Size(max = 15)
    @Column(name = "tipo_identificacion_eps_destino")
    private String tipoIdentificacionEpsDestino;
    @Size(max = 15)
    @Column(name = "identificacion_eps_destino")
    private String identificacionEpsDestino;
    @Size(max = 25)
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Size(max = 25)
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Size(max = 25)
    @Column(name = "primer_nombre")
    private String primerNombre;
    @Size(max = 25)
    @Column(name = "segundo_nombre")
    private String segundoNombre;
    @Column(name = "fec_afiliacion")
    @Temporal(TemporalType.DATE)
    private Date fecAfiliacion;
    @Column(name = "fec_inicio_compensacion")
    @Temporal(TemporalType.DATE)
    private Date fecInicioCompensacion;
    @Size(max = 15)
    @Column(name = "tipo_identificacion_cotizante")
    private String tipoIdentificacionCotizante;
    @Size(max = 15)
    @Column(name = "identificacion_cotizante")
    private String identificacionCotizante;
    @Size(max = 10)
    @Column(name = "parentesco")
    private String parentesco;
    @Size(max = 10)
    @Column(name = "departamento")
    private String departamento;
    @Size(max = 3)
    @Column(name = "municipio")
    private String municipio;
    @Size(max = 30)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 15)
    @Column(name = "mes_reporte")
    private String mesReporte;
    @Size(max = 12)
    @Column(name = "proceso_reporte")
    private String procesoReporte;
    @Size(max = 10)
    @Column(name = "orden_anualidad")
    private String ordenAnualidad;

    public AfeBduaR2AutomReportadosAdres() {
    }

    public AfeBduaR2AutomReportadosAdres(Integer idBduaR2AutomReportadoAdres) {
        this.idBduaR2AutomReportadoAdres = idBduaR2AutomReportadoAdres;
    }

    public AfeBduaR2AutomReportadosAdres(Integer idBduaR2AutomReportadoAdres, String serialBdua) {
        this.idBduaR2AutomReportadoAdres = idBduaR2AutomReportadoAdres;
        this.serialBdua = serialBdua;
    }

    public Integer getIdBduaR2AutomReportadoAdres() {
        return idBduaR2AutomReportadoAdres;
    }

    public void setIdBduaR2AutomReportadoAdres(Integer idBduaR2AutomReportadoAdres) {
        this.idBduaR2AutomReportadoAdres = idBduaR2AutomReportadoAdres;
    }

    public String getSerialBdua() {
        return serialBdua;
    }

    public void setSerialBdua(String serialBdua) {
        this.serialBdua = serialBdua;
    }

    public String getCosepsDestino() {
        return cosepsDestino;
    }

    public void setCosepsDestino(String cosepsDestino) {
        this.cosepsDestino = cosepsDestino;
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

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public Date getFecAfiliacion() {
        return fecAfiliacion;
    }

    public void setFecAfiliacion(Date fecAfiliacion) {
        this.fecAfiliacion = fecAfiliacion;
    }

    public Date getFecInicioCompensacion() {
        return fecInicioCompensacion;
    }

    public void setFecInicioCompensacion(Date fecInicioCompensacion) {
        this.fecInicioCompensacion = fecInicioCompensacion;
    }

    public String getTipoIdentificacionCotizante() {
        return tipoIdentificacionCotizante;
    }

    public void setTipoIdentificacionCotizante(String tipoIdentificacionCotizante) {
        this.tipoIdentificacionCotizante = tipoIdentificacionCotizante;
    }

    public String getIdentificacionCotizante() {
        return identificacionCotizante;
    }

    public void setIdentificacionCotizante(String identificacionCotizante) {
        this.identificacionCotizante = identificacionCotizante;
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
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
        hash += (idBduaR2AutomReportadoAdres != null ? idBduaR2AutomReportadoAdres.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfeBduaR2AutomReportadosAdres)) {
            return false;
        }
        AfeBduaR2AutomReportadosAdres other = (AfeBduaR2AutomReportadosAdres) object;
        if ((this.idBduaR2AutomReportadoAdres == null && other.idBduaR2AutomReportadoAdres != null) || (this.idBduaR2AutomReportadoAdres != null && !this.idBduaR2AutomReportadoAdres.equals(other.idBduaR2AutomReportadoAdres))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfeBduaR2AutomReportadosAdres[ idBduaR2AutomReportadoAdres=" + idBduaR2AutomReportadoAdres + " ]";
    }
    
}
