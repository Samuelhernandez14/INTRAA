/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Admin}
 */
@Entity
@Table(name = "contratos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Contratos.findAll", query = "SELECT c FROM Contratos c")
    , @NamedQuery(name = "Contratos.findById", query = "SELECT c FROM Contratos c WHERE c.id = :id")
    , @NamedQuery(name = "Contratos.findByNitPrestador", query = "SELECT c FROM Contratos c WHERE c.nitPrestador = :nitPrestador")
    , @NamedQuery(name = "Contratos.findByNombrePrestador", query = "SELECT c FROM Contratos c WHERE c.nombrePrestador = :nombrePrestador")
    , @NamedQuery(name = "Contratos.findByCodigoHabilitacion", query = "SELECT c FROM Contratos c WHERE c.codigoHabilitacion = :codigoHabilitacion")
    , @NamedQuery(name = "Contratos.findByCodigoServicio", query = "SELECT c FROM Contratos c WHERE c.codigoServicio = :codigoServicio")
    , @NamedQuery(name = "Contratos.findByServicioHabilitado", query = "SELECT c FROM Contratos c WHERE c.servicioHabilitado = :servicioHabilitado")
    , @NamedQuery(name = "Contratos.findByTecnologia", query = "SELECT c FROM Contratos c WHERE c.tecnologia = :tecnologia")
    , @NamedQuery(name = "Contratos.findByNombreTecnologia", query = "SELECT c FROM Contratos c WHERE c.nombreTecnologia = :nombreTecnologia")
    , @NamedQuery(name = "Contratos.findByNumeroContrato", query = "SELECT c FROM Contratos c WHERE c.numeroContrato = :numeroContrato")})
public class Contratos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 2147483647)
    @Column(name = "nit_prestador")
    private String nitPrestador;
    @Size(max = 2147483647)
    @Column(name = "nombre_prestador")
    private String nombrePrestador;
    @Size(max = 2147483647)
    @Column(name = "codigo_habilitacion")
    private String codigoHabilitacion;
    @Size(max = 2147483647)
    @Column(name = "codigo_servicio")
    private String codigoServicio;
    @Size(max = 2147483647)
    @Column(name = "servicio_habilitado")
    private String servicioHabilitado;
    @Size(max = 2147483647)
    @Column(name = "tecnologia")
    private String tecnologia;
    @Size(max = 2147483647)
    @Column(name = "nombre_tecnologia")
    private String nombreTecnologia;
    @Size(max = 2147483647)
    @Column(name = "numero_contrato")
    private String numeroContrato;

    public Contratos() {
    }

    public Contratos(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNitPrestador() {
        return nitPrestador;
    }

    public void setNitPrestador(String nitPrestador) {
        this.nitPrestador = nitPrestador;
    }

    public String getNombrePrestador() {
        return nombrePrestador;
    }

    public void setNombrePrestador(String nombrePrestador) {
        this.nombrePrestador = nombrePrestador;
    }

    public String getCodigoHabilitacion() {
        return codigoHabilitacion;
    }

    public void setCodigoHabilitacion(String codigoHabilitacion) {
        this.codigoHabilitacion = codigoHabilitacion;
    }

    public String getCodigoServicio() {
        return codigoServicio;
    }

    public void setCodigoServicio(String codigoServicio) {
        this.codigoServicio = codigoServicio;
    }

    public String getServicioHabilitado() {
        return servicioHabilitado;
    }

    public void setServicioHabilitado(String servicioHabilitado) {
        this.servicioHabilitado = servicioHabilitado;
    }

    public String getTecnologia() {
        return tecnologia;
    }

    public void setTecnologia(String tecnologia) {
        this.tecnologia = tecnologia;
    }

    public String getNombreTecnologia() {
        return nombreTecnologia;
    }

    public void setNombreTecnologia(String nombreTecnologia) {
        this.nombreTecnologia = nombreTecnologia;
    }

    public String getNumeroContrato() {
        return numeroContrato;
    }

    public void setNumeroContrato(String numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Contratos)) {
            return false;
        }
        Contratos other = (Contratos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.Contratos[ id=" + id + " ]";
    }
    
}
