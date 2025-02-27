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
@Table(name = "afe_bdua_ns_reportados_savia")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findAll", query = "SELECT a FROM AfeBduaNsReportadosSavia a"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByIdBduaNsReportadoSavia", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.idBduaNsReportadoSavia = :idBduaNsReportadoSavia"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByConsecutivoNovedad", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.consecutivoNovedad = :consecutivoNovedad"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByEntidad", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.entidad = :entidad"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByTipoIdentificacionNuevo", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.tipoIdentificacionNuevo = :tipoIdentificacionNuevo"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByIdentificacionNuevo", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.identificacionNuevo = :identificacionNuevo"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByPrimerApellidoNuevo", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.primerApellidoNuevo = :primerApellidoNuevo"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findBySegundoApellidoNuevo", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.segundoApellidoNuevo = :segundoApellidoNuevo"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByPrimerNombreNuevo", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.primerNombreNuevo = :primerNombreNuevo"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findBySegundoNombreNuevo", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.segundoNombreNuevo = :segundoNombreNuevo"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByFechaNacimientoNuevo", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.fechaNacimientoNuevo = :fechaNacimientoNuevo"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByDepartamento", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.departamento = :departamento"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByMunicipio", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.municipio = :municipio"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByIdNovedad", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.idNovedad = :idNovedad"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByFecInicioNovedad", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.fecInicioNovedad = :fecInicioNovedad"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByNuevoValor1", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.nuevoValor1 = :nuevoValor1"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByNuevoValor2", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.nuevoValor2 = :nuevoValor2"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByNuevoValor3", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.nuevoValor3 = :nuevoValor3"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByNuevoValor4", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.nuevoValor4 = :nuevoValor4"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByNuevoValor5", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.nuevoValor5 = :nuevoValor5"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByNuevoValor6", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.nuevoValor6 = :nuevoValor6"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByNuevoValor7", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.nuevoValor7 = :nuevoValor7"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByContratoAfil", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByOrigenReporte", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.origenReporte = :origenReporte"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByEstadoGlosa", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.estadoGlosa = :estadoGlosa"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findBySerialBdua", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.serialBdua = :serialBdua"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByMesReporte", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.mesReporte = :mesReporte"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByProcesoReportado", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.procesoReportado = :procesoReportado"),
    @NamedQuery(name = "AfeBduaNsReportadosSavia.findByOrdenAnualidad", query = "SELECT a FROM AfeBduaNsReportadosSavia a WHERE a.ordenAnualidad = :ordenAnualidad")})
public class AfeBduaNsReportadosSavia implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_bdua_ns_reportado_savia")
    private Integer idBduaNsReportadoSavia;
    @Size(max = 50)
    @Column(name = "consecutivo_novedad")
    private String consecutivoNovedad;
    @Size(max = 12)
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
    @Column(name = "fec_inicio_novedad")
    private String fecInicioNovedad;
    @Size(max = 100)
    @Column(name = "nuevo_valor_1")
    private String nuevoValor1;
    @Size(max = 100)
    @Column(name = "nuevo_valor_2")
    private String nuevoValor2;
    @Size(max = 100)
    @Column(name = "nuevo_valor_3")
    private String nuevoValor3;
    @Size(max = 100)
    @Column(name = "nuevo_valor_4")
    private String nuevoValor4;
    @Size(max = 100)
    @Column(name = "nuevo_valor_5")
    private String nuevoValor5;
    @Size(max = 100)
    @Column(name = "nuevo_valor_6")
    private String nuevoValor6;
    @Size(max = 100)
    @Column(name = "nuevo_valor_7")
    private String nuevoValor7;
    @Size(max = 50)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 50)
    @Column(name = "origen_reporte")
    private String origenReporte;
    @Size(max = 50)
    @Column(name = "estado_glosa")
    private String estadoGlosa;
    @Size(max = 100)
    @Column(name = "serial_bdua")
    private String serialBdua;
    @Size(max = 50)
    @Column(name = "mes_reporte")
    private String mesReporte;
    @Size(max = 50)
    @Column(name = "proceso_reportado")
    private String procesoReportado;
    @Size(max = 50)
    @Column(name = "orden_anualidad")
    private String ordenAnualidad;

    public AfeBduaNsReportadosSavia() {
    }

    public AfeBduaNsReportadosSavia(Integer idBduaNsReportadoSavia) {
        this.idBduaNsReportadoSavia = idBduaNsReportadoSavia;
    }

    public Integer getIdBduaNsReportadoSavia() {
        return idBduaNsReportadoSavia;
    }

    public void setIdBduaNsReportadoSavia(Integer idBduaNsReportadoSavia) {
        this.idBduaNsReportadoSavia = idBduaNsReportadoSavia;
    }

    public String getConsecutivoNovedad() {
        return consecutivoNovedad;
    }

    public void setConsecutivoNovedad(String consecutivoNovedad) {
        this.consecutivoNovedad = consecutivoNovedad;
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

    public String getFecInicioNovedad() {
        return fecInicioNovedad;
    }

    public void setFecInicioNovedad(String fecInicioNovedad) {
        this.fecInicioNovedad = fecInicioNovedad;
    }

    public String getNuevoValor1() {
        return nuevoValor1;
    }

    public void setNuevoValor1(String nuevoValor1) {
        this.nuevoValor1 = nuevoValor1;
    }

    public String getNuevoValor2() {
        return nuevoValor2;
    }

    public void setNuevoValor2(String nuevoValor2) {
        this.nuevoValor2 = nuevoValor2;
    }

    public String getNuevoValor3() {
        return nuevoValor3;
    }

    public void setNuevoValor3(String nuevoValor3) {
        this.nuevoValor3 = nuevoValor3;
    }

    public String getNuevoValor4() {
        return nuevoValor4;
    }

    public void setNuevoValor4(String nuevoValor4) {
        this.nuevoValor4 = nuevoValor4;
    }

    public String getNuevoValor5() {
        return nuevoValor5;
    }

    public void setNuevoValor5(String nuevoValor5) {
        this.nuevoValor5 = nuevoValor5;
    }

    public String getNuevoValor6() {
        return nuevoValor6;
    }

    public void setNuevoValor6(String nuevoValor6) {
        this.nuevoValor6 = nuevoValor6;
    }

    public String getNuevoValor7() {
        return nuevoValor7;
    }

    public void setNuevoValor7(String nuevoValor7) {
        this.nuevoValor7 = nuevoValor7;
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

    public String getEstadoGlosa() {
        return estadoGlosa;
    }

    public void setEstadoGlosa(String estadoGlosa) {
        this.estadoGlosa = estadoGlosa;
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

    public String getOrdenAnualidad() {
        return ordenAnualidad;
    }

    public void setOrdenAnualidad(String ordenAnualidad) {
        this.ordenAnualidad = ordenAnualidad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idBduaNsReportadoSavia != null ? idBduaNsReportadoSavia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfeBduaNsReportadosSavia)) {
            return false;
        }
        AfeBduaNsReportadosSavia other = (AfeBduaNsReportadosSavia) object;
        if ((this.idBduaNsReportadoSavia == null && other.idBduaNsReportadoSavia != null) || (this.idBduaNsReportadoSavia != null && !this.idBduaNsReportadoSavia.equals(other.idBduaNsReportadoSavia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfeBduaNsReportadosSavia[ idBduaNsReportadoSavia=" + idBduaNsReportadoSavia + " ]";
    }
    
}
