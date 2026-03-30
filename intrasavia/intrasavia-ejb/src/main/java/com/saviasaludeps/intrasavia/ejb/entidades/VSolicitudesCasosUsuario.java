/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author ccmartinez
 */
@Entity
@Table(name = "v_solicitudes_casos_usuario")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VSolicitudesCasosUsuario.findAll", query = "SELECT v FROM VSolicitudesCasosUsuario v"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByUsuarioUsuario", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.usuarioUsuario = :usuarioUsuario"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByUsuarioNombre", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.usuarioNombre = :usuarioNombre"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByUsaurioEstado", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.usaurioEstado = :usaurioEstado"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByUltimoIngreso", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.ultimoIngreso = :ultimoIngreso"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByZonaNombre", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.zonaNombre = :zonaNombre"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByAfilia", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.afilia = :afilia"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByAfiliacionesRegistrados", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.afiliacionesRegistrados = :afiliacionesRegistrados"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByAfiliacionesEnGestion", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.afiliacionesEnGestion = :afiliacionesEnGestion"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByAfiliacionesResueltos", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.afiliacionesResueltos = :afiliacionesResueltos"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByAfiliacionesRechazados", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.afiliacionesRechazados = :afiliacionesRechazados"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByAfiliacionesTotal", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.afiliacionesTotal = :afiliacionesTotal"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByAutoriza", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.autoriza = :autoriza"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByAutorizacionesRegistrados", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.autorizacionesRegistrados = :autorizacionesRegistrados"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByAutorizacionesEnGestion", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.autorizacionesEnGestion = :autorizacionesEnGestion"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByAutorizacionesResueltos", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.autorizacionesResueltos = :autorizacionesResueltos"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByAutorizacionesRechazados", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.autorizacionesRechazados = :autorizacionesRechazados"),
    @NamedQuery(name = "VSolicitudesCasosUsuario.findByAutorizacionesTotal", query = "SELECT v FROM VSolicitudesCasosUsuario v WHERE v.autorizacionesTotal = :autorizacionesTotal")})
public class VSolicitudesCasosUsuario implements Serializable {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 12)
    @Column(name = "usuario_usuario")
    private String usuarioUsuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "usuario_nombre")
    private String usuarioNombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "usaurio_estado")
    private String usaurioEstado;
    @Column(name = "ultimo_ingreso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date ultimoIngreso;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "zona_nombre")
    private String zonaNombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "afilia")
    private String afilia;
    @Column(name = "afiliaciones_registrados")
    private BigInteger afiliacionesRegistrados;
    @Column(name = "afiliaciones_en_gestion")
    private BigInteger afiliacionesEnGestion;
    @Column(name = "afiliaciones_resueltos")
    private BigInteger afiliacionesResueltos;
    @Column(name = "afiliaciones_rechazados")
    private BigInteger afiliacionesRechazados;
    @Column(name = "afiliaciones_total")
    private BigInteger afiliacionesTotal;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "autoriza")
    private String autoriza;
    @Column(name = "autorizaciones_registrados")
    private BigInteger autorizacionesRegistrados;
    @Column(name = "autorizaciones_en_gestion")
    private BigInteger autorizacionesEnGestion;
    @Column(name = "autorizaciones_resueltos")
    private BigInteger autorizacionesResueltos;
    @Column(name = "autorizaciones_rechazados")
    private BigInteger autorizacionesRechazados;
    @Column(name = "autorizaciones_total")
    private BigInteger autorizacionesTotal;

    public VSolicitudesCasosUsuario() {
    }

    public String getUsuarioUsuario() {
        return usuarioUsuario;
    }

    public void setUsuarioUsuario(String usuarioUsuario) {
        this.usuarioUsuario = usuarioUsuario;
    }

    public String getUsuarioNombre() {
        return usuarioNombre;
    }

    public void setUsuarioNombre(String usuarioNombre) {
        this.usuarioNombre = usuarioNombre;
    }

    public String getUsaurioEstado() {
        return usaurioEstado;
    }

    public void setUsaurioEstado(String usaurioEstado) {
        this.usaurioEstado = usaurioEstado;
    }

    public Date getUltimoIngreso() {
        return ultimoIngreso;
    }

    public void setUltimoIngreso(Date ultimoIngreso) {
        this.ultimoIngreso = ultimoIngreso;
    }

    public String getZonaNombre() {
        return zonaNombre;
    }

    public void setZonaNombre(String zonaNombre) {
        this.zonaNombre = zonaNombre;
    }

    public String getAfilia() {
        return afilia;
    }

    public void setAfilia(String afilia) {
        this.afilia = afilia;
    }

    public BigInteger getAfiliacionesRegistrados() {
        return afiliacionesRegistrados;
    }

    public void setAfiliacionesRegistrados(BigInteger afiliacionesRegistrados) {
        this.afiliacionesRegistrados = afiliacionesRegistrados;
    }

    public BigInteger getAfiliacionesEnGestion() {
        return afiliacionesEnGestion;
    }

    public void setAfiliacionesEnGestion(BigInteger afiliacionesEnGestion) {
        this.afiliacionesEnGestion = afiliacionesEnGestion;
    }

    public BigInteger getAfiliacionesResueltos() {
        return afiliacionesResueltos;
    }

    public void setAfiliacionesResueltos(BigInteger afiliacionesResueltos) {
        this.afiliacionesResueltos = afiliacionesResueltos;
    }

    public BigInteger getAfiliacionesRechazados() {
        return afiliacionesRechazados;
    }

    public void setAfiliacionesRechazados(BigInteger afiliacionesRechazados) {
        this.afiliacionesRechazados = afiliacionesRechazados;
    }

    public BigInteger getAfiliacionesTotal() {
        return afiliacionesTotal;
    }

    public void setAfiliacionesTotal(BigInteger afiliacionesTotal) {
        this.afiliacionesTotal = afiliacionesTotal;
    }

    public String getAutoriza() {
        return autoriza;
    }

    public void setAutoriza(String autoriza) {
        this.autoriza = autoriza;
    }

    public BigInteger getAutorizacionesRegistrados() {
        return autorizacionesRegistrados;
    }

    public void setAutorizacionesRegistrados(BigInteger autorizacionesRegistrados) {
        this.autorizacionesRegistrados = autorizacionesRegistrados;
    }

    public BigInteger getAutorizacionesEnGestion() {
        return autorizacionesEnGestion;
    }

    public void setAutorizacionesEnGestion(BigInteger autorizacionesEnGestion) {
        this.autorizacionesEnGestion = autorizacionesEnGestion;
    }

    public BigInteger getAutorizacionesResueltos() {
        return autorizacionesResueltos;
    }

    public void setAutorizacionesResueltos(BigInteger autorizacionesResueltos) {
        this.autorizacionesResueltos = autorizacionesResueltos;
    }

    public BigInteger getAutorizacionesRechazados() {
        return autorizacionesRechazados;
    }

    public void setAutorizacionesRechazados(BigInteger autorizacionesRechazados) {
        this.autorizacionesRechazados = autorizacionesRechazados;
    }

    public BigInteger getAutorizacionesTotal() {
        return autorizacionesTotal;
    }

    public void setAutorizacionesTotal(BigInteger autorizacionesTotal) {
        this.autorizacionesTotal = autorizacionesTotal;
    }
    
}
