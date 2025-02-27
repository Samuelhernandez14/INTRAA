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
@Table(name = "afe_bdua_nsval_reportados_adres")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findAll", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByIdBduaNsvalReportadoAdres", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.idBduaNsvalReportadoAdres = :idBduaNsvalReportadoAdres"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByOrden", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.orden = :orden"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByEntidad", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.entidad = :entidad"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByTipoIdentificacionNuevo", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.tipoIdentificacionNuevo = :tipoIdentificacionNuevo"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByIdentificacionNuevo", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.identificacionNuevo = :identificacionNuevo"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByPrimerApellidoNuevo", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.primerApellidoNuevo = :primerApellidoNuevo"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findBySegundoApellidoNuevo", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.segundoApellidoNuevo = :segundoApellidoNuevo"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByPrimerNombreNuevo", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.primerNombreNuevo = :primerNombreNuevo"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findBySegundoNombreNuevo", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.segundoNombreNuevo = :segundoNombreNuevo"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByFecNacimientoNuevo", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.fecNacimientoNuevo = :fecNacimientoNuevo"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByDepartamento", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.departamento = :departamento"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByMunicipio", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.municipio = :municipio"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByCodNovedad", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.codNovedad = :codNovedad"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByFecNovedad", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.fecNovedad = :fecNovedad"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByValor1", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.valor1 = :valor1"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByValor2", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.valor2 = :valor2"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByValor3", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.valor3 = :valor3"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByValor4", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.valor4 = :valor4"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByValor5", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.valor5 = :valor5"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByValor6", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.valor6 = :valor6"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByValor7", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.valor7 = :valor7"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByContratoAfiliado", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.contratoAfiliado = :contratoAfiliado"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByOrigenReporte", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.origenReporte = :origenReporte"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByMesReporte", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.mesReporte = :mesReporte"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByProcesoReporte", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.procesoReporte = :procesoReporte"),
    @NamedQuery(name = "AfeBduaNsvalReportadosAdres.findByOrdenAnualidad", query = "SELECT a FROM AfeBduaNsvalReportadosAdres a WHERE a.ordenAnualidad = :ordenAnualidad")})
public class AfeBduaNsvalReportadosAdres implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_bdua_nsval_reportado_adres")
    private Integer idBduaNsvalReportadoAdres;
    @Size(max = 100)
    @Column(name = "orden")
    private String orden;
    @Size(max = 100)
    @Column(name = "entidad")
    private String entidad;
    @Size(max = 15)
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
    @Size(max = 20)
    @Column(name = "fec_nacimiento_nuevo")
    private String fecNacimientoNuevo;
    @Size(max = 30)
    @Column(name = "departamento")
    private String departamento;
    @Size(max = 20)
    @Column(name = "municipio")
    private String municipio;
    @Size(max = 30)
    @Column(name = "cod_novedad")
    private String codNovedad;
    @Size(max = 15)
    @Column(name = "fec_novedad")
    private String fecNovedad;
    @Size(max = 100)
    @Column(name = "valor1")
    private String valor1;
    @Size(max = 100)
    @Column(name = "valor2")
    private String valor2;
    @Size(max = 100)
    @Column(name = "valor3")
    private String valor3;
    @Size(max = 100)
    @Column(name = "valor4")
    private String valor4;
    @Size(max = 100)
    @Column(name = "valor5")
    private String valor5;
    @Size(max = 100)
    @Column(name = "valor6")
    private String valor6;
    @Size(max = 100)
    @Column(name = "valor7")
    private String valor7;
    @Size(max = 50)
    @Column(name = "contrato_afiliado")
    private String contratoAfiliado;
    @Size(max = 30)
    @Column(name = "origen_reporte")
    private String origenReporte;
    @Size(max = 20)
    @Column(name = "mes_reporte")
    private String mesReporte;
    @Size(max = 20)
    @Column(name = "proceso_reporte")
    private String procesoReporte;
    @Size(max = 20)
    @Column(name = "orden_anualidad")
    private String ordenAnualidad;

    public AfeBduaNsvalReportadosAdres() {
    }

    public AfeBduaNsvalReportadosAdres(Integer idBduaNsvalReportadoAdres) {
        this.idBduaNsvalReportadoAdres = idBduaNsvalReportadoAdres;
    }

    public Integer getIdBduaNsvalReportadoAdres() {
        return idBduaNsvalReportadoAdres;
    }

    public void setIdBduaNsvalReportadoAdres(Integer idBduaNsvalReportadoAdres) {
        this.idBduaNsvalReportadoAdres = idBduaNsvalReportadoAdres;
    }

    public String getOrden() {
        return orden;
    }

    public void setOrden(String orden) {
        this.orden = orden;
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

    public String getCodNovedad() {
        return codNovedad;
    }

    public void setCodNovedad(String codNovedad) {
        this.codNovedad = codNovedad;
    }

    public String getFecNovedad() {
        return fecNovedad;
    }

    public void setFecNovedad(String fecNovedad) {
        this.fecNovedad = fecNovedad;
    }

    public String getValor1() {
        return valor1;
    }

    public void setValor1(String valor1) {
        this.valor1 = valor1;
    }

    public String getValor2() {
        return valor2;
    }

    public void setValor2(String valor2) {
        this.valor2 = valor2;
    }

    public String getValor3() {
        return valor3;
    }

    public void setValor3(String valor3) {
        this.valor3 = valor3;
    }

    public String getValor4() {
        return valor4;
    }

    public void setValor4(String valor4) {
        this.valor4 = valor4;
    }

    public String getValor5() {
        return valor5;
    }

    public void setValor5(String valor5) {
        this.valor5 = valor5;
    }

    public String getValor6() {
        return valor6;
    }

    public void setValor6(String valor6) {
        this.valor6 = valor6;
    }

    public String getValor7() {
        return valor7;
    }

    public void setValor7(String valor7) {
        this.valor7 = valor7;
    }

    public String getContratoAfiliado() {
        return contratoAfiliado;
    }

    public void setContratoAfiliado(String contratoAfiliado) {
        this.contratoAfiliado = contratoAfiliado;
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
        hash += (idBduaNsvalReportadoAdres != null ? idBduaNsvalReportadoAdres.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfeBduaNsvalReportadosAdres)) {
            return false;
        }
        AfeBduaNsvalReportadosAdres other = (AfeBduaNsvalReportadosAdres) object;
        if ((this.idBduaNsvalReportadoAdres == null && other.idBduaNsvalReportadoAdres != null) || (this.idBduaNsvalReportadoAdres != null && !this.idBduaNsvalReportadoAdres.equals(other.idBduaNsvalReportadoAdres))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfeBduaNsvalReportadosAdres[ idBduaNsvalReportadoAdres=" + idBduaNsvalReportadoAdres + " ]";
    }
    
}
