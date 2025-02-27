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
@Table(name = "afe_bdua_s1_autom_reportados_adres")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findAll", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByIdBduaS1AutomReportadoAdres", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.idBduaS1AutomReportadoAdres = :idBduaS1AutomReportadoAdres"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByEntidad", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.entidad = :entidad"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByTipoIdentificacionActual", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.tipoIdentificacionActual = :tipoIdentificacionActual"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByIdentificacionActual", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.identificacionActual = :identificacionActual"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByPrimerApellidoActual", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.primerApellidoActual = :primerApellidoActual"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findBySegundoApellidoActual", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.segundoApellidoActual = :segundoApellidoActual"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByPrimerNombreActual", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.primerNombreActual = :primerNombreActual"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findBySegundoNombreActual", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.segundoNombreActual = :segundoNombreActual"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByFecNacimientoActual", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.fecNacimientoActual = :fecNacimientoActual"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findBySexoActual", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.sexoActual = :sexoActual"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByTipoIdentificacionNuevo", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.tipoIdentificacionNuevo = :tipoIdentificacionNuevo"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByIdentificacionNuevo", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.identificacionNuevo = :identificacionNuevo"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByPrimerApellidoNuevo", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.primerApellidoNuevo = :primerApellidoNuevo"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findBySegundoApellidoNuevo", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.segundoApellidoNuevo = :segundoApellidoNuevo"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByPrimerNombreNuevo", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.primerNombreNuevo = :primerNombreNuevo"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findBySegundoNombreNuevo", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.segundoNombreNuevo = :segundoNombreNuevo"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByFecNacimientoNuevo", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.fecNacimientoNuevo = :fecNacimientoNuevo"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findBySexoNuevo", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.sexoNuevo = :sexoNuevo"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByDepartamento", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.departamento = :departamento"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByMunicipio", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.municipio = :municipio"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByIdZona", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.idZona = :idZona"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByFecAfiliacionEntidad", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.fecAfiliacionEntidad = :fecAfiliacionEntidad"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByGrupoPoblacional", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.grupoPoblacional = :grupoPoblacional"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByNivelSisben", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.nivelSisben = :nivelSisben"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByTipoTraslado", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.tipoTraslado = :tipoTraslado"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByContratoAfil", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findBySerialBdua", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.serialBdua = :serialBdua"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByMesReporte", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.mesReporte = :mesReporte"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByProcesoReporte", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.procesoReporte = :procesoReporte"),
    @NamedQuery(name = "AfeBduaS1AutomReportadosAdres.findByOrdenAnualidad", query = "SELECT a FROM AfeBduaS1AutomReportadosAdres a WHERE a.ordenAnualidad = :ordenAnualidad")})
public class AfeBduaS1AutomReportadosAdres implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_bdua_s1_autom_reportado_adres")
    private Integer idBduaS1AutomReportadoAdres;
    @Size(max = 12)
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
    @Size(max = 3)
    @Column(name = "tipo_identificacion_nuevo")
    private String tipoIdentificacionNuevo;
    @Size(max = 20)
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
    @Size(max = 24)
    @Column(name = "serial_bdua")
    private String serialBdua;
    @Size(max = 30)
    @Column(name = "mes_reporte")
    private String mesReporte;
    @Size(max = 24)
    @Column(name = "proceso_reporte")
    private String procesoReporte;
    @Size(max = 20)
    @Column(name = "orden_anualidad")
    private String ordenAnualidad;

    public AfeBduaS1AutomReportadosAdres() {
    }

    public AfeBduaS1AutomReportadosAdres(Integer idBduaS1AutomReportadoAdres) {
        this.idBduaS1AutomReportadoAdres = idBduaS1AutomReportadoAdres;
    }

    public Integer getIdBduaS1AutomReportadoAdres() {
        return idBduaS1AutomReportadoAdres;
    }

    public void setIdBduaS1AutomReportadoAdres(Integer idBduaS1AutomReportadoAdres) {
        this.idBduaS1AutomReportadoAdres = idBduaS1AutomReportadoAdres;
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
        hash += (idBduaS1AutomReportadoAdres != null ? idBduaS1AutomReportadoAdres.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfeBduaS1AutomReportadosAdres)) {
            return false;
        }
        AfeBduaS1AutomReportadosAdres other = (AfeBduaS1AutomReportadosAdres) object;
        if ((this.idBduaS1AutomReportadoAdres == null && other.idBduaS1AutomReportadoAdres != null) || (this.idBduaS1AutomReportadoAdres != null && !this.idBduaS1AutomReportadoAdres.equals(other.idBduaS1AutomReportadoAdres))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfeBduaS1AutomReportadosAdres[ idBduaS1AutomReportadoAdres=" + idBduaS1AutomReportadoAdres + " ]";
    }
    
}
