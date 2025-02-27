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
@Table(name = "afe_bdua_r2_reportados_adres")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findAll", query = "SELECT a FROM AfeBduaR2ReportadosAdres a"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByIdBduaR2ReportadoAdres", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.idBduaR2ReportadoAdres = :idBduaR2ReportadoAdres"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findBySerialBdua", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.serialBdua = :serialBdua"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByCodigoEpsDestino", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.codigoEpsDestino = :codigoEpsDestino"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByTipoIdentificacionEpsDestino", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.tipoIdentificacionEpsDestino = :tipoIdentificacionEpsDestino"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByIdentificacionEpsDestino", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.identificacionEpsDestino = :identificacionEpsDestino"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByPrimerApellido", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.primerApellido = :primerApellido"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findBySegundoApellido", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.segundoApellido = :segundoApellido"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByPrimerNombre", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.primerNombre = :primerNombre"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findBySegundoNombre", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.segundoNombre = :segundoNombre"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByFecAfiliacionNuevaEps", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.fecAfiliacionNuevaEps = :fecAfiliacionNuevaEps"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByFecInicioCompensacion", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.fecInicioCompensacion = :fecInicioCompensacion"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByTipoIdentificacionCotizante", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.tipoIdentificacionCotizante = :tipoIdentificacionCotizante"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByIdentificacionCotizante", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.identificacionCotizante = :identificacionCotizante"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByParentesco", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.parentesco = :parentesco"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByDepartamento", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.departamento = :departamento"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByMunicipio", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.municipio = :municipio"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByContratoAfil", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByMesReporte", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.mesReporte = :mesReporte"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByProcesoReporte", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.procesoReporte = :procesoReporte"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByOrdenAnualidad", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.ordenAnualidad = :ordenAnualidad"),
    @NamedQuery(name = "AfeBduaR2ReportadosAdres.findByNombreArchivoBdua", query = "SELECT a FROM AfeBduaR2ReportadosAdres a WHERE a.nombreArchivoBdua = :nombreArchivoBdua")})
public class AfeBduaR2ReportadosAdres implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_bdua_r2_reportado_adres")
    private Integer idBduaR2ReportadoAdres;
    @Size(max = 30)
    @Column(name = "serial_bdua")
    private String serialBdua;
    @Size(max = 12)
    @Column(name = "codigo_eps_destino")
    private String codigoEpsDestino;
    @Size(max = 10)
    @Column(name = "tipo_identificacion_eps_destino")
    private String tipoIdentificacionEpsDestino;
    @Size(max = 50)
    @Column(name = "identificacion_eps_destino")
    private String identificacionEpsDestino;
    @Size(max = 50)
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Size(max = 50)
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Size(max = 50)
    @Column(name = "primer_nombre")
    private String primerNombre;
    @Size(max = 50)
    @Column(name = "segundo_nombre")
    private String segundoNombre;
    @Column(name = "fec_afiliacion_nueva_eps")
    @Temporal(TemporalType.DATE)
    private Date fecAfiliacionNuevaEps;
    @Column(name = "fec_inicio_compensacion")
    @Temporal(TemporalType.DATE)
    private Date fecInicioCompensacion;
    @Size(max = 10)
    @Column(name = "tipo_identificacion_cotizante")
    private String tipoIdentificacionCotizante;
    @Size(max = 30)
    @Column(name = "identificacion_cotizante")
    private String identificacionCotizante;
    @Size(max = 30)
    @Column(name = "parentesco")
    private String parentesco;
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
    @Size(max = 50)
    @Column(name = "nombre_archivo_bdua")
    private String nombreArchivoBdua;

    public AfeBduaR2ReportadosAdres() {
    }

    public AfeBduaR2ReportadosAdres(Integer idBduaR2ReportadoAdres) {
        this.idBduaR2ReportadoAdres = idBduaR2ReportadoAdres;
    }

    public Integer getIdBduaR2ReportadoAdres() {
        return idBduaR2ReportadoAdres;
    }

    public void setIdBduaR2ReportadoAdres(Integer idBduaR2ReportadoAdres) {
        this.idBduaR2ReportadoAdres = idBduaR2ReportadoAdres;
    }

    public String getSerialBdua() {
        return serialBdua;
    }

    public void setSerialBdua(String serialBdua) {
        this.serialBdua = serialBdua;
    }

    public String getCodigoEpsDestino() {
        return codigoEpsDestino;
    }

    public void setCodigoEpsDestino(String codigoEpsDestino) {
        this.codigoEpsDestino = codigoEpsDestino;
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

    public Date getFecAfiliacionNuevaEps() {
        return fecAfiliacionNuevaEps;
    }

    public void setFecAfiliacionNuevaEps(Date fecAfiliacionNuevaEps) {
        this.fecAfiliacionNuevaEps = fecAfiliacionNuevaEps;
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

    public String getNombreArchivoBdua() {
        return nombreArchivoBdua;
    }

    public void setNombreArchivoBdua(String nombreArchivoBdua) {
        this.nombreArchivoBdua = nombreArchivoBdua;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idBduaR2ReportadoAdres != null ? idBduaR2ReportadoAdres.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfeBduaR2ReportadosAdres)) {
            return false;
        }
        AfeBduaR2ReportadosAdres other = (AfeBduaR2ReportadosAdres) object;
        if ((this.idBduaR2ReportadoAdres == null && other.idBduaR2ReportadoAdres != null) || (this.idBduaR2ReportadoAdres != null && !this.idBduaR2ReportadoAdres.equals(other.idBduaR2ReportadoAdres))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfeBduaR2ReportadosAdres[ idBduaR2ReportadoAdres=" + idBduaR2ReportadoAdres + " ]";
    }
    
}
