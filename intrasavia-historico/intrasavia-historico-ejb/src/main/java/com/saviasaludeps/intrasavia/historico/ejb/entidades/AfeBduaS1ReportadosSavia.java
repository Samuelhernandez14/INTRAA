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
@Table(name = "afe_bdua_s1_reportados_savia")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findAll", query = "SELECT a FROM AfeBduaS1ReportadosSavia a"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByIdBduaS1ReportadoSavia", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.idBduaS1ReportadoSavia = :idBduaS1ReportadoSavia"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByEntidad", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.entidad = :entidad"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByTipoIdentificacionActual", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.tipoIdentificacionActual = :tipoIdentificacionActual"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByIdentificacionActual", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.identificacionActual = :identificacionActual"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByPrimerApellidoActual", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.primerApellidoActual = :primerApellidoActual"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findBySegundoApellidoActual", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.segundoApellidoActual = :segundoApellidoActual"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByPrimerNombreActual", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.primerNombreActual = :primerNombreActual"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findBySegundoNombreActual", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.segundoNombreActual = :segundoNombreActual"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByFecNacimientoActual", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.fecNacimientoActual = :fecNacimientoActual"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findBySexoActual", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.sexoActual = :sexoActual"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByTipoIdentificacionNuevo", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.tipoIdentificacionNuevo = :tipoIdentificacionNuevo"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByIdentificacionNuevo", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.identificacionNuevo = :identificacionNuevo"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByPrimerApellidoNuevo", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.primerApellidoNuevo = :primerApellidoNuevo"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findBySegundoApellidoNuevo", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.segundoApellidoNuevo = :segundoApellidoNuevo"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByPrimerNombreNuevo", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.primerNombreNuevo = :primerNombreNuevo"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findBySegundoNombreNuevo", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.segundoNombreNuevo = :segundoNombreNuevo"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByFecNacimientoNuevo", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.fecNacimientoNuevo = :fecNacimientoNuevo"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findBySexoNuevo", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.sexoNuevo = :sexoNuevo"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByDepartamento", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.departamento = :departamento"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByMunicipio", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.municipio = :municipio"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByIdZona", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.idZona = :idZona"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByFecAfiliacionEntidad", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.fecAfiliacionEntidad = :fecAfiliacionEntidad"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByGrupoPoblacional", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.grupoPoblacional = :grupoPoblacional"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByNivelSisben", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.nivelSisben = :nivelSisben"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByTipoTraslado", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.tipoTraslado = :tipoTraslado"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByContratoAfil", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByOrigenReporte", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.origenReporte = :origenReporte"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByMesReporte", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.mesReporte = :mesReporte"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByProcesoReporte", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.procesoReporte = :procesoReporte"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findBySerialBdua", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.serialBdua = :serialBdua"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByOrdenAnualidad", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.ordenAnualidad = :ordenAnualidad"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByCodEpsOrigen", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.codEpsOrigen = :codEpsOrigen"),
    @NamedQuery(name = "AfeBduaS1ReportadosSavia.findByEstado", query = "SELECT a FROM AfeBduaS1ReportadosSavia a WHERE a.estado = :estado")})
public class AfeBduaS1ReportadosSavia implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_bdua_s1_reportado_savia")
    private Integer idBduaS1ReportadoSavia;
    @Size(max = 30)
    @Column(name = "entidad")
    private String entidad;
    @Size(max = 10)
    @Column(name = "tipo_identificacion_actual")
    private String tipoIdentificacionActual;
    @Size(max = 30)
    @Column(name = "identificacion_actual")
    private String identificacionActual;
    @Size(max = 50)
    @Column(name = "primer_apellido_actual")
    private String primerApellidoActual;
    @Size(max = 50)
    @Column(name = "segundo_apellido_actual")
    private String segundoApellidoActual;
    @Size(max = 50)
    @Column(name = "primer_nombre_actual")
    private String primerNombreActual;
    @Size(max = 50)
    @Column(name = "segundo_nombre_actual")
    private String segundoNombreActual;
    @Column(name = "fec_nacimiento_actual")
    @Temporal(TemporalType.DATE)
    private Date fecNacimientoActual;
    @Size(max = 2)
    @Column(name = "sexo_actual")
    private String sexoActual;
    @Size(max = 10)
    @Column(name = "tipo_identificacion_nuevo")
    private String tipoIdentificacionNuevo;
    @Size(max = 30)
    @Column(name = "identificacion_nuevo")
    private String identificacionNuevo;
    @Size(max = 50)
    @Column(name = "primer_apellido_nuevo")
    private String primerApellidoNuevo;
    @Size(max = 50)
    @Column(name = "segundo_apellido_nuevo")
    private String segundoApellidoNuevo;
    @Size(max = 50)
    @Column(name = "primer_nombre_nuevo")
    private String primerNombreNuevo;
    @Size(max = 50)
    @Column(name = "segundo_nombre_nuevo")
    private String segundoNombreNuevo;
    @Column(name = "fec_nacimiento_nuevo")
    @Temporal(TemporalType.DATE)
    private Date fecNacimientoNuevo;
    @Size(max = 2)
    @Column(name = "sexo_nuevo")
    private String sexoNuevo;
    @Size(max = 4)
    @Column(name = "departamento")
    private String departamento;
    @Size(max = 6)
    @Column(name = "municipio")
    private String municipio;
    @Size(max = 6)
    @Column(name = "id_zona")
    private String idZona;
    @Column(name = "fec_afiliacion_entidad")
    @Temporal(TemporalType.DATE)
    private Date fecAfiliacionEntidad;
    @Size(max = 4)
    @Column(name = "grupo_poblacional")
    private String grupoPoblacional;
    @Size(max = 2)
    @Column(name = "nivel_sisben")
    private String nivelSisben;
    @Size(max = 2)
    @Column(name = "tipo_traslado")
    private String tipoTraslado;
    @Size(max = 50)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 150)
    @Column(name = "origen_reporte")
    private String origenReporte;
    @Size(max = 50)
    @Column(name = "mes_reporte")
    private String mesReporte;
    @Size(max = 50)
    @Column(name = "proceso_reporte")
    private String procesoReporte;
    @Size(max = 24)
    @Column(name = "serial_bdua")
    private String serialBdua;
    @Size(max = 20)
    @Column(name = "orden_anualidad")
    private String ordenAnualidad;
    @Size(max = 12)
    @Column(name = "cod_eps_origen")
    private String codEpsOrigen;
    @Size(max = 40)
    @Column(name = "estado")
    private String estado;

    public AfeBduaS1ReportadosSavia() {
    }

    public AfeBduaS1ReportadosSavia(Integer idBduaS1ReportadoSavia) {
        this.idBduaS1ReportadoSavia = idBduaS1ReportadoSavia;
    }

    public Integer getIdBduaS1ReportadoSavia() {
        return idBduaS1ReportadoSavia;
    }

    public void setIdBduaS1ReportadoSavia(Integer idBduaS1ReportadoSavia) {
        this.idBduaS1ReportadoSavia = idBduaS1ReportadoSavia;
    }

    public String getEntidad() {
        return entidad;
    }

    public void setEntidad(String entidad) {
        this.entidad = entidad;
    }

    public String getTipoIdentificacionActual() {
        return tipoIdentificacionActual;
    }

    public void setTipoIdentificacionActual(String tipoIdentificacionActual) {
        this.tipoIdentificacionActual = tipoIdentificacionActual;
    }

    public String getIdentificacionActual() {
        return identificacionActual;
    }

    public void setIdentificacionActual(String identificacionActual) {
        this.identificacionActual = identificacionActual;
    }

    public String getPrimerApellidoActual() {
        return primerApellidoActual;
    }

    public void setPrimerApellidoActual(String primerApellidoActual) {
        this.primerApellidoActual = primerApellidoActual;
    }

    public String getSegundoApellidoActual() {
        return segundoApellidoActual;
    }

    public void setSegundoApellidoActual(String segundoApellidoActual) {
        this.segundoApellidoActual = segundoApellidoActual;
    }

    public String getPrimerNombreActual() {
        return primerNombreActual;
    }

    public void setPrimerNombreActual(String primerNombreActual) {
        this.primerNombreActual = primerNombreActual;
    }

    public String getSegundoNombreActual() {
        return segundoNombreActual;
    }

    public void setSegundoNombreActual(String segundoNombreActual) {
        this.segundoNombreActual = segundoNombreActual;
    }

    public Date getFecNacimientoActual() {
        return fecNacimientoActual;
    }

    public void setFecNacimientoActual(Date fecNacimientoActual) {
        this.fecNacimientoActual = fecNacimientoActual;
    }

    public String getSexoActual() {
        return sexoActual;
    }

    public void setSexoActual(String sexoActual) {
        this.sexoActual = sexoActual;
    }

    public String getTipoIdentificacionNuevo() {
        return tipoIdentificacionNuevo;
    }

    public void setTipoIdentificacionNuevo(String tipoIdentificacionNuevo) {
        this.tipoIdentificacionNuevo = tipoIdentificacionNuevo;
    }

    public String getIdentificacionNuevo() {
        return identificacionNuevo;
    }

    public void setIdentificacionNuevo(String identificacionNuevo) {
        this.identificacionNuevo = identificacionNuevo;
    }

    public String getPrimerApellidoNuevo() {
        return primerApellidoNuevo;
    }

    public void setPrimerApellidoNuevo(String primerApellidoNuevo) {
        this.primerApellidoNuevo = primerApellidoNuevo;
    }

    public String getSegundoApellidoNuevo() {
        return segundoApellidoNuevo;
    }

    public void setSegundoApellidoNuevo(String segundoApellidoNuevo) {
        this.segundoApellidoNuevo = segundoApellidoNuevo;
    }

    public String getPrimerNombreNuevo() {
        return primerNombreNuevo;
    }

    public void setPrimerNombreNuevo(String primerNombreNuevo) {
        this.primerNombreNuevo = primerNombreNuevo;
    }

    public String getSegundoNombreNuevo() {
        return segundoNombreNuevo;
    }

    public void setSegundoNombreNuevo(String segundoNombreNuevo) {
        this.segundoNombreNuevo = segundoNombreNuevo;
    }

    public Date getFecNacimientoNuevo() {
        return fecNacimientoNuevo;
    }

    public void setFecNacimientoNuevo(Date fecNacimientoNuevo) {
        this.fecNacimientoNuevo = fecNacimientoNuevo;
    }

    public String getSexoNuevo() {
        return sexoNuevo;
    }

    public void setSexoNuevo(String sexoNuevo) {
        this.sexoNuevo = sexoNuevo;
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

    public String getIdZona() {
        return idZona;
    }

    public void setIdZona(String idZona) {
        this.idZona = idZona;
    }

    public Date getFecAfiliacionEntidad() {
        return fecAfiliacionEntidad;
    }

    public void setFecAfiliacionEntidad(Date fecAfiliacionEntidad) {
        this.fecAfiliacionEntidad = fecAfiliacionEntidad;
    }

    public String getGrupoPoblacional() {
        return grupoPoblacional;
    }

    public void setGrupoPoblacional(String grupoPoblacional) {
        this.grupoPoblacional = grupoPoblacional;
    }

    public String getNivelSisben() {
        return nivelSisben;
    }

    public void setNivelSisben(String nivelSisben) {
        this.nivelSisben = nivelSisben;
    }

    public String getTipoTraslado() {
        return tipoTraslado;
    }

    public void setTipoTraslado(String tipoTraslado) {
        this.tipoTraslado = tipoTraslado;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getOrigenReporte() {
        return origenReporte;
    }

    public void setOrigenReporte(String origenReporte) {
        this.origenReporte = origenReporte;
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

    public String getSerialBdua() {
        return serialBdua;
    }

    public void setSerialBdua(String serialBdua) {
        this.serialBdua = serialBdua;
    }

    public String getOrdenAnualidad() {
        return ordenAnualidad;
    }

    public void setOrdenAnualidad(String ordenAnualidad) {
        this.ordenAnualidad = ordenAnualidad;
    }

    public String getCodEpsOrigen() {
        return codEpsOrigen;
    }

    public void setCodEpsOrigen(String codEpsOrigen) {
        this.codEpsOrigen = codEpsOrigen;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idBduaS1ReportadoSavia != null ? idBduaS1ReportadoSavia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfeBduaS1ReportadosSavia)) {
            return false;
        }
        AfeBduaS1ReportadosSavia other = (AfeBduaS1ReportadosSavia) object;
        if ((this.idBduaS1ReportadoSavia == null && other.idBduaS1ReportadoSavia != null) || (this.idBduaS1ReportadoSavia != null && !this.idBduaS1ReportadoSavia.equals(other.idBduaS1ReportadoSavia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfeBduaS1ReportadosSavia[ idBduaS1ReportadoSavia=" + idBduaS1ReportadoSavia + " ]";
    }
    
}
