/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Table(name = "co_contratos_ips_servicios_habilitados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CoContratosIpsServiciosHabilitados.findAll", query = "SELECT c FROM CoContratosIpsServiciosHabilitados c"),
    @NamedQuery(name = "CoContratosIpsServiciosHabilitados.findByIdServiciosHabilitados", query = "SELECT c FROM CoContratosIpsServiciosHabilitados c WHERE c.idServiciosHabilitados = :idServiciosHabilitados"),
    @NamedQuery(name = "CoContratosIpsServiciosHabilitados.findByCodServicio", query = "SELECT c FROM CoContratosIpsServiciosHabilitados c WHERE c.codServicio = :codServicio"),
    @NamedQuery(name = "CoContratosIpsServiciosHabilitados.findByServHabilitadoContratado", query = "SELECT c FROM CoContratosIpsServiciosHabilitados c WHERE c.servHabilitadoContratado = :servHabilitadoContratado"),
    @NamedQuery(name = "CoContratosIpsServiciosHabilitados.findByNumContrato", query = "SELECT c FROM CoContratosIpsServiciosHabilitados c WHERE c.numContrato = :numContrato"),
    @NamedQuery(name = "CoContratosIpsServiciosHabilitados.findByRegional", query = "SELECT c FROM CoContratosIpsServiciosHabilitados c WHERE c.regional = :regional"),
    @NamedQuery(name = "CoContratosIpsServiciosHabilitados.findByModeloContratado", query = "SELECT c FROM CoContratosIpsServiciosHabilitados c WHERE c.modeloContratado = :modeloContratado"),
    @NamedQuery(name = "CoContratosIpsServiciosHabilitados.findByComplejidad", query = "SELECT c FROM CoContratosIpsServiciosHabilitados c WHERE c.complejidad = :complejidad")})
public class CoContratosIpsServiciosHabilitados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_servicios_habilitados")
    private Integer idServiciosHabilitados;
    @Size(max = 4)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Size(max = 150)
    @Column(name = "serv_habilitado_contratado")
    private String servHabilitadoContratado;
    @Size(max = 20)
    @Column(name = "num_contrato")
    private String numContrato;
    @Size(max = 30)
    @Column(name = "regional")
    private String regional;
    @Column(name = "modelo_contratado")
    private Integer modeloContratado;
    @Size(max = 10)
    @Column(name = "complejidad")
    private String complejidad;
    @JoinColumn(name = "id_contratos_ips", referencedColumnName = "id_contrato_ips")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoContratosIps idContratosIps;
    @JoinColumn(name = "id_ma_servicio_habilitado", referencedColumnName = "id_servicio_habilitado")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServiciosHabilitados idMaServicioHabilitado;

    public CoContratosIpsServiciosHabilitados() {
    }

    public CoContratosIpsServiciosHabilitados(Integer idServiciosHabilitados) {
        this.idServiciosHabilitados = idServiciosHabilitados;
    }

    public Integer getIdServiciosHabilitados() {
        return idServiciosHabilitados;
    }

    public void setIdServiciosHabilitados(Integer idServiciosHabilitados) {
        this.idServiciosHabilitados = idServiciosHabilitados;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getServHabilitadoContratado() {
        return servHabilitadoContratado;
    }

    public void setServHabilitadoContratado(String servHabilitadoContratado) {
        this.servHabilitadoContratado = servHabilitadoContratado;
    }

    public String getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(String numContrato) {
        this.numContrato = numContrato;
    }

    public String getRegional() {
        return regional;
    }

    public void setRegional(String regional) {
        this.regional = regional;
    }

    public Integer getModeloContratado() {
        return modeloContratado;
    }

    public void setModeloContratado(Integer modeloContratado) {
        this.modeloContratado = modeloContratado;
    }

    public String getComplejidad() {
        return complejidad;
    }

    public void setComplejidad(String complejidad) {
        this.complejidad = complejidad;
    }

    public CoContratosIps getIdContratosIps() {
        return idContratosIps;
    }

    public void setIdContratosIps(CoContratosIps idContratosIps) {
        this.idContratosIps = idContratosIps;
    }

    public MaServiciosHabilitados getIdMaServicioHabilitado() {
        return idMaServicioHabilitado;
    }

    public void setIdMaServicioHabilitado(MaServiciosHabilitados idMaServicioHabilitado) {
        this.idMaServicioHabilitado = idMaServicioHabilitado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idServiciosHabilitados != null ? idServiciosHabilitados.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CoContratosIpsServiciosHabilitados)) {
            return false;
        }
        CoContratosIpsServiciosHabilitados other = (CoContratosIpsServiciosHabilitados) object;
        if ((this.idServiciosHabilitados == null && other.idServiciosHabilitados != null) || (this.idServiciosHabilitados != null && !this.idServiciosHabilitados.equals(other.idServiciosHabilitados))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CoContratosIpsServiciosHabilitados[ idServiciosHabilitados=" + idServiciosHabilitados + " ]";
    }
    
}
