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
import javax.persistence.Lob;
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
@Table(name = "afe_bdua_nsneg_reportados_adres")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findAll", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByIdBduaNsnegReportadoAdres", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.idBduaNsnegReportadoAdres = :idBduaNsnegReportadoAdres"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByOrden", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.orden = :orden"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByEntidad", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.entidad = :entidad"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByTipoIdentificacionNuevo", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.tipoIdentificacionNuevo = :tipoIdentificacionNuevo"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByIdentificacionNuevo", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.identificacionNuevo = :identificacionNuevo"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByPrimerApellidoNuevo", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.primerApellidoNuevo = :primerApellidoNuevo"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findBySegundoApellidoNuevo", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.segundoApellidoNuevo = :segundoApellidoNuevo"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByPrimerNombreNuevo", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.primerNombreNuevo = :primerNombreNuevo"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findBySegundoNombreNuevo", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.segundoNombreNuevo = :segundoNombreNuevo"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByFechaNacimientoNuevo", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.fechaNacimientoNuevo = :fechaNacimientoNuevo"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByDepartamento", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.departamento = :departamento"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByMunicipio", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.municipio = :municipio"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByIdNovedad", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.idNovedad = :idNovedad"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByFecNovedad", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.fecNovedad = :fecNovedad"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByValor1", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.valor1 = :valor1"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByValor2", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.valor2 = :valor2"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByValor3", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.valor3 = :valor3"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByValor4", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.valor4 = :valor4"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByValor5", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.valor5 = :valor5"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByValor6", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.valor6 = :valor6"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByValor7", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.valor7 = :valor7"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByContratoAfil", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByOrigenReporte", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.origenReporte = :origenReporte"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findBySerialBdua", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.serialBdua = :serialBdua"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByMesReporte", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.mesReporte = :mesReporte"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByProcesoReportado", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.procesoReportado = :procesoReportado"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByObservacion", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.observacion = :observacion"),
    @NamedQuery(name = "AfeBduaNsnegReportadosAdres.findByOrdenAnualidad", query = "SELECT a FROM AfeBduaNsnegReportadosAdres a WHERE a.ordenAnualidad = :ordenAnualidad")})
public class AfeBduaNsnegReportadosAdres implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_bdua_nsneg_reportado_adres")
    private Integer idBduaNsnegReportadoAdres;
    @Size(max = 50)
    @Column(name = "orden")
    private String orden;
    @Size(max = 50)
    @Column(name = "entidad")
    private String entidad;
    @Size(max = 10)
    @Column(name = "tipo_identificacion_nuevo")
    private String tipoIdentificacionNuevo;
    @Size(max = 50)
    @Column(name = "identificacion_nuevo")
    private String identificacionNuevo;
    @Size(max = 100)
    @Column(name = "primer_apellido_nuevo")
    private String primerApellidoNuevo;
    @Size(max = 100)
    @Column(name = "segundo_apellido_nuevo")
    private String segundoApellidoNuevo;
    @Size(max = 100)
    @Column(name = "primer_nombre_nuevo")
    private String primerNombreNuevo;
    @Size(max = 100)
    @Column(name = "segundo_nombre_nuevo")
    private String segundoNombreNuevo;
    @Size(max = 20)
    @Column(name = "fecha_nacimiento_nuevo")
    private String fechaNacimientoNuevo;
    @Size(max = 4)
    @Column(name = "departamento")
    private String departamento;
    @Size(max = 6)
    @Column(name = "municipio")
    private String municipio;
    @Size(max = 6)
    @Column(name = "id_novedad")
    private String idNovedad;
    @Size(max = 20)
    @Column(name = "fec_novedad")
    private String fecNovedad;
    @Size(max = 100)
    @Column(name = "valor_1")
    private String valor1;
    @Size(max = 100)
    @Column(name = "valor_2")
    private String valor2;
    @Size(max = 100)
    @Column(name = "valor_3")
    private String valor3;
    @Size(max = 100)
    @Column(name = "valor_4")
    private String valor4;
    @Size(max = 100)
    @Column(name = "valor_5")
    private String valor5;
    @Size(max = 100)
    @Column(name = "valor_6")
    private String valor6;
    @Size(max = 100)
    @Column(name = "valor_7")
    private String valor7;
    @Size(max = 50)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 50)
    @Column(name = "origen_reporte")
    private String origenReporte;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "glosa_total")
    private String glosaTotal;
    @Size(max = 50)
    @Column(name = "serial_bdua")
    private String serialBdua;
    @Size(max = 50)
    @Column(name = "mes_reporte")
    private String mesReporte;
    @Size(max = 50)
    @Column(name = "proceso_reportado")
    private String procesoReportado;
    @Size(max = 500)
    @Column(name = "observacion")
    private String observacion;
    @Size(max = 50)
    @Column(name = "orden_anualidad")
    private String ordenAnualidad;

    public AfeBduaNsnegReportadosAdres() {
    }

    public AfeBduaNsnegReportadosAdres(Integer idBduaNsnegReportadoAdres) {
        this.idBduaNsnegReportadoAdres = idBduaNsnegReportadoAdres;
    }

    public Integer getIdBduaNsnegReportadoAdres() {
        return idBduaNsnegReportadoAdres;
    }

    public void setIdBduaNsnegReportadoAdres(Integer idBduaNsnegReportadoAdres) {
        this.idBduaNsnegReportadoAdres = idBduaNsnegReportadoAdres;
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

    public String getFechaNacimientoNuevo() {
        return fechaNacimientoNuevo;
    }

    public void setFechaNacimientoNuevo(String fechaNacimientoNuevo) {
        this.fechaNacimientoNuevo = fechaNacimientoNuevo;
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

    public String getIdNovedad() {
        return idNovedad;
    }

    public void setIdNovedad(String idNovedad) {
        this.idNovedad = idNovedad;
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

    public String getGlosaTotal() {
        return glosaTotal;
    }

    public void setGlosaTotal(String glosaTotal) {
        this.glosaTotal = glosaTotal;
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

    public String getProcesoReportado() {
        return procesoReportado;
    }

    public void setProcesoReportado(String procesoReportado) {
        this.procesoReportado = procesoReportado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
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
        hash += (idBduaNsnegReportadoAdres != null ? idBduaNsnegReportadoAdres.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfeBduaNsnegReportadosAdres)) {
            return false;
        }
        AfeBduaNsnegReportadosAdres other = (AfeBduaNsnegReportadosAdres) object;
        if ((this.idBduaNsnegReportadoAdres == null && other.idBduaNsnegReportadoAdres != null) || (this.idBduaNsnegReportadoAdres != null && !this.idBduaNsnegReportadoAdres.equals(other.idBduaNsnegReportadoAdres))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfeBduaNsnegReportadosAdres[ idBduaNsnegReportadoAdres=" + idBduaNsnegReportadoAdres + " ]";
    }
    
}
