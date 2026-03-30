/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author ccmartinez
 */
@Entity
@Table(name = "v_solicitudes_promedio_atencion_usuarios_autorizaciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VSolicitudesPromedioAtencionUsuariosAutorizaciones.findAll", query = "SELECT v FROM VSolicitudesPromedioAtencionUsuariosAutorizaciones v"),
    @NamedQuery(name = "VSolicitudesPromedioAtencionUsuariosAutorizaciones.findByUsuario", query = "SELECT v FROM VSolicitudesPromedioAtencionUsuariosAutorizaciones v WHERE v.usuario = :usuario"),
    @NamedQuery(name = "VSolicitudesPromedioAtencionUsuariosAutorizaciones.findByNombre", query = "SELECT v FROM VSolicitudesPromedioAtencionUsuariosAutorizaciones v WHERE v.nombre = :nombre"),
    @NamedQuery(name = "VSolicitudesPromedioAtencionUsuariosAutorizaciones.findByCasos", query = "SELECT v FROM VSolicitudesPromedioAtencionUsuariosAutorizaciones v WHERE v.casos = :casos"),
    @NamedQuery(name = "VSolicitudesPromedioAtencionUsuariosAutorizaciones.findByPromedioHorasAtiende", query = "SELECT v FROM VSolicitudesPromedioAtencionUsuariosAutorizaciones v WHERE v.promedioHorasAtiende = :promedioHorasAtiende"),
    @NamedQuery(name = "VSolicitudesPromedioAtencionUsuariosAutorizaciones.findByPromedioHorasFinaliza", query = "SELECT v FROM VSolicitudesPromedioAtencionUsuariosAutorizaciones v WHERE v.promedioHorasFinaliza = :promedioHorasFinaliza"),
    @NamedQuery(name = "VSolicitudesPromedioAtencionUsuariosAutorizaciones.findByPromedioHorasTotal", query = "SELECT v FROM VSolicitudesPromedioAtencionUsuariosAutorizaciones v WHERE v.promedioHorasTotal = :promedioHorasTotal")})
public class VSolicitudesPromedioAtencionUsuariosAutorizaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 12)
    @Column(name = "usuario")
    private String usuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "casos")
    private long casos;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "promedio_horas_atiende")
    private BigDecimal promedioHorasAtiende;
    @Column(name = "promedio_horas_finaliza")
    private BigDecimal promedioHorasFinaliza;
    @Column(name = "promedio_horas_total")
    private BigDecimal promedioHorasTotal;

    public VSolicitudesPromedioAtencionUsuariosAutorizaciones() {
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public long getCasos() {
        return casos;
    }

    public void setCasos(long casos) {
        this.casos = casos;
    }

    public BigDecimal getPromedioHorasAtiende() {
        return promedioHorasAtiende;
    }

    public void setPromedioHorasAtiende(BigDecimal promedioHorasAtiende) {
        this.promedioHorasAtiende = promedioHorasAtiende;
    }

    public BigDecimal getPromedioHorasFinaliza() {
        return promedioHorasFinaliza;
    }

    public void setPromedioHorasFinaliza(BigDecimal promedioHorasFinaliza) {
        this.promedioHorasFinaliza = promedioHorasFinaliza;
    }

    public BigDecimal getPromedioHorasTotal() {
        return promedioHorasTotal;
    }

    public void setPromedioHorasTotal(BigDecimal promedioHorasTotal) {
        this.promedioHorasTotal = promedioHorasTotal;
    }
    
}
