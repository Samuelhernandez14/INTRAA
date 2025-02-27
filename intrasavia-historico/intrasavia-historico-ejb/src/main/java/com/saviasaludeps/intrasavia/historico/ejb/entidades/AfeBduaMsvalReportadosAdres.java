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
@Table(name = "afe_bdua_msval_reportados_adres")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findAll", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByIdBduaMsvalReportadoAdres", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.idBduaMsvalReportadoAdres = :idBduaMsvalReportadoAdres"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findById", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.id = :id"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByEntidad", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.entidad = :entidad"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByTipoIdentificacionNuevo", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.tipoIdentificacionNuevo = :tipoIdentificacionNuevo"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByIdentificacionNuevo", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.identificacionNuevo = :identificacionNuevo"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByPrimerApellidoNuevo", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.primerApellidoNuevo = :primerApellidoNuevo"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findBySegundoApellidoNuevo", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.segundoApellidoNuevo = :segundoApellidoNuevo"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByPrimerNombreNuevo", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.primerNombreNuevo = :primerNombreNuevo"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findBySegundoNombreNuevo", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.segundoNombreNuevo = :segundoNombreNuevo"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByFecNacimientoNuevo", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.fecNacimientoNuevo = :fecNacimientoNuevo"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findBySexoNuevo", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.sexoNuevo = :sexoNuevo"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByDepartamento", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.departamento = :departamento"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByMinicipio", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.minicipio = :minicipio"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByCodZona", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.codZona = :codZona"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByFecAfiliacionEntidad", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.fecAfiliacionEntidad = :fecAfiliacionEntidad"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByGrupoPoblacional", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.grupoPoblacional = :grupoPoblacional"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByNivelSisben", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.nivelSisben = :nivelSisben"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByTipoTraslado", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.tipoTraslado = :tipoTraslado"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByContratoAfil", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByOrigenReporte", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.origenReporte = :origenReporte"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByMesReporte", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.mesReporte = :mesReporte"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByProcesoReporte", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.procesoReporte = :procesoReporte"),
    @NamedQuery(name = "AfeBduaMsvalReportadosAdres.findByOrdenAnualidad", query = "SELECT a FROM AfeBduaMsvalReportadosAdres a WHERE a.ordenAnualidad = :ordenAnualidad")})
public class AfeBduaMsvalReportadosAdres implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_bdua_msval_reportado_adres")
    private Integer idBduaMsvalReportadoAdres;
    @Column(name = "id")
    private Integer id;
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
    @Column(name = "minicipio")
    private String minicipio;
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
    @Column(name = "tipo_Traslado")
    private String tipoTraslado;
    @Size(max = 50)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 50)
    @Column(name = "origen_reporte")
    private String origenReporte;
    @Size(max = 50)
    @Column(name = "mes_reporte")
    private String mesReporte;
    @Size(max = 50)
    @Column(name = "proceso_reporte")
    private String procesoReporte;
    @Size(max = 50)
    @Column(name = "orden_anualidad")
    private String ordenAnualidad;

    public AfeBduaMsvalReportadosAdres() {
    }

    public AfeBduaMsvalReportadosAdres(Integer idBduaMsvalReportadoAdres) {
        this.idBduaMsvalReportadoAdres = idBduaMsvalReportadoAdres;
    }

    public Integer getIdBduaMsvalReportadoAdres() {
        return idBduaMsvalReportadoAdres;
    }

    public void setIdBduaMsvalReportadoAdres(Integer idBduaMsvalReportadoAdres) {
        this.idBduaMsvalReportadoAdres = idBduaMsvalReportadoAdres;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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

    public String getMinicipio() {
        return minicipio;
    }

    public void setMinicipio(String minicipio) {
        this.minicipio = minicipio;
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
        hash += (idBduaMsvalReportadoAdres != null ? idBduaMsvalReportadoAdres.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfeBduaMsvalReportadosAdres)) {
            return false;
        }
        AfeBduaMsvalReportadosAdres other = (AfeBduaMsvalReportadosAdres) object;
        if ((this.idBduaMsvalReportadoAdres == null && other.idBduaMsvalReportadoAdres != null) || (this.idBduaMsvalReportadoAdres != null && !this.idBduaMsvalReportadoAdres.equals(other.idBduaMsvalReportadoAdres))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfeBduaMsvalReportadosAdres[ idBduaMsvalReportadoAdres=" + idBduaMsvalReportadoAdres + " ]";
    }
    
}
