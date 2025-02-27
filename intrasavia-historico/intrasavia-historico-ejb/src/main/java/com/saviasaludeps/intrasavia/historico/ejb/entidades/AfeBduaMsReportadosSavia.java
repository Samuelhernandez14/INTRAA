/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "afe_bdua_ms_reportados_savia")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findAll", query = "SELECT a FROM AfeBduaMsReportadosSavia a"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByIdBduaMsReportadoSavia", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.idBduaMsReportadoSavia = :idBduaMsReportadoSavia"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findById", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.id = :id"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByEntidad", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.entidad = :entidad"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByTipoIdentificacionNuevo", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.tipoIdentificacionNuevo = :tipoIdentificacionNuevo"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByIdentificacionNuevo", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.identificacionNuevo = :identificacionNuevo"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByPrimerApellidoNuevo", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.primerApellidoNuevo = :primerApellidoNuevo"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findBySegundoApellidoNuevo", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.segundoApellidoNuevo = :segundoApellidoNuevo"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByPrimerNombreNuevo", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.primerNombreNuevo = :primerNombreNuevo"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findBySegundoNombreNuevo", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.segundoNombreNuevo = :segundoNombreNuevo"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByFecNacimientoNuevo", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.fecNacimientoNuevo = :fecNacimientoNuevo"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findBySexoNuevo", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.sexoNuevo = :sexoNuevo"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByDepartamento", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.departamento = :departamento"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByMunicipio", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.municipio = :municipio"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByCodZona", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.codZona = :codZona"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByFecAfiliacionEntidad", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.fecAfiliacionEntidad = :fecAfiliacionEntidad"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByGrupoPoblacional", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.grupoPoblacional = :grupoPoblacional"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByNivelSisben", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.nivelSisben = :nivelSisben"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByTipoTraslado", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.tipoTraslado = :tipoTraslado"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByContratoAfil", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByOrigenReporte", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.origenReporte = :origenReporte"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findBySerialBdua", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.serialBdua = :serialBdua"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByMesReporte", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.mesReporte = :mesReporte"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByProcesoReporte", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.procesoReporte = :procesoReporte"),
    @NamedQuery(name = "AfeBduaMsReportadosSavia.findByOrdenAnualidad", query = "SELECT a FROM AfeBduaMsReportadosSavia a WHERE a.ordenAnualidad = :ordenAnualidad")})
public class AfeBduaMsReportadosSavia implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_bdua_ms_reportado_savia")
    private Integer idBduaMsReportadoSavia;
    @Size(max = 100)
    @Column(name = "id")
    private String id;
    @Size(max = 50)
    @Column(name = "entidad")
    private String entidad;
    @Size(max = 10)
    @Column(name = "tipo_identificacion_nuevo")
    private String tipoIdentificacionNuevo;
    @Size(max = 50)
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
    @Size(max = 50)
    @Column(name = "fec_nacimiento_nuevo")
    private String fecNacimientoNuevo;
    @Size(max = 50)
    @Column(name = "sexo_nuevo")
    private String sexoNuevo;
    @Size(max = 50)
    @Column(name = "departamento")
    private String departamento;
    @Size(max = 50)
    @Column(name = "municipio")
    private String municipio;
    @Size(max = 50)
    @Column(name = "cod_zona")
    private String codZona;
    @Size(max = 50)
    @Column(name = "fec_afiliacion_entidad")
    private String fecAfiliacionEntidad;
    @Size(max = 50)
    @Column(name = "grupo_poblacional")
    private String grupoPoblacional;
    @Size(max = 50)
    @Column(name = "nivel_sisben")
    private String nivelSisben;
    @Size(max = 50)
    @Column(name = "tipo_traslado")
    private String tipoTraslado;
    @Size(max = 50)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 50)
    @Column(name = "origen_reporte")
    private String origenReporte;
    @Size(max = 50)
    @Column(name = "serial_bdua")
    private String serialBdua;
    @Size(max = 50)
    @Column(name = "mes_reporte")
    private String mesReporte;
    @Size(max = 50)
    @Column(name = "proceso_reporte")
    private String procesoReporte;
    @Size(max = 50)
    @Column(name = "orden_anualidad")
    private String ordenAnualidad;

    public AfeBduaMsReportadosSavia() {
    }

    public AfeBduaMsReportadosSavia(Integer idBduaMsReportadoSavia) {
        this.idBduaMsReportadoSavia = idBduaMsReportadoSavia;
    }

    public Integer getIdBduaMsReportadoSavia() {
        return idBduaMsReportadoSavia;
    }

    public void setIdBduaMsReportadoSavia(Integer idBduaMsReportadoSavia) {
        this.idBduaMsReportadoSavia = idBduaMsReportadoSavia;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEntidad() {
        return entidad;
    }

    public void setEntidad(String entidad) {
        this.entidad = entidad;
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

    public String getFecNacimientoNuevo() {
        return fecNacimientoNuevo;
    }

    public void setFecNacimientoNuevo(String fecNacimientoNuevo) {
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

    public String getCodZona() {
        return codZona;
    }

    public void setCodZona(String codZona) {
        this.codZona = codZona;
    }

    public String getFecAfiliacionEntidad() {
        return fecAfiliacionEntidad;
    }

    public void setFecAfiliacionEntidad(String fecAfiliacionEntidad) {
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

    public String getSerialBdua() {
        return serialBdua;
    }

    public void setSerialBdua(String serialBdua) {
        this.serialBdua = serialBdua;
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
        hash += (idBduaMsReportadoSavia != null ? idBduaMsReportadoSavia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfeBduaMsReportadosSavia)) {
            return false;
        }
        AfeBduaMsReportadosSavia other = (AfeBduaMsReportadosSavia) object;
        if ((this.idBduaMsReportadoSavia == null && other.idBduaMsReportadoSavia != null) || (this.idBduaMsReportadoSavia != null && !this.idBduaMsReportadoSavia.equals(other.idBduaMsReportadoSavia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfeBduaMsReportadosSavia[ idBduaMsReportadoSavia=" + idBduaMsReportadoSavia + " ]";
    }
    
}
