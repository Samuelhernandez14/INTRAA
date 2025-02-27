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
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Table(name = "pqe_casos_seguimiento")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqeCasosSeguimiento.findAll", query = "SELECT p FROM PqeCasosSeguimiento p"),
    @NamedQuery(name = "PqeCasosSeguimiento.findByIdPqeCasoSeguimiento", query = "SELECT p FROM PqeCasosSeguimiento p WHERE p.idPqeCasoSeguimiento = :idPqeCasoSeguimiento"),
    @NamedQuery(name = "PqeCasosSeguimiento.findByNumSeguimiento", query = "SELECT p FROM PqeCasosSeguimiento p WHERE p.numSeguimiento = :numSeguimiento"),
    @NamedQuery(name = "PqeCasosSeguimiento.findByNumCaso", query = "SELECT p FROM PqeCasosSeguimiento p WHERE p.numCaso = :numCaso"),
    @NamedQuery(name = "PqeCasosSeguimiento.findByFecSeguimiento", query = "SELECT p FROM PqeCasosSeguimiento p WHERE p.fecSeguimiento = :fecSeguimiento"),
    @NamedQuery(name = "PqeCasosSeguimiento.findByFecSolucion", query = "SELECT p FROM PqeCasosSeguimiento p WHERE p.fecSolucion = :fecSolucion"),
    @NamedQuery(name = "PqeCasosSeguimiento.findByFecEnvio", query = "SELECT p FROM PqeCasosSeguimiento p WHERE p.fecEnvio = :fecEnvio"),
    @NamedQuery(name = "PqeCasosSeguimiento.findByFecTramite", query = "SELECT p FROM PqeCasosSeguimiento p WHERE p.fecTramite = :fecTramite"),
    @NamedQuery(name = "PqeCasosSeguimiento.findByNomUsuario", query = "SELECT p FROM PqeCasosSeguimiento p WHERE p.nomUsuario = :nomUsuario"),
    @NamedQuery(name = "PqeCasosSeguimiento.findByCodUsuario", query = "SELECT p FROM PqeCasosSeguimiento p WHERE p.codUsuario = :codUsuario"),
    @NamedQuery(name = "PqeCasosSeguimiento.findByCourier", query = "SELECT p FROM PqeCasosSeguimiento p WHERE p.courier = :courier"),
    @NamedQuery(name = "PqeCasosSeguimiento.findByNumGuia", query = "SELECT p FROM PqeCasosSeguimiento p WHERE p.numGuia = :numGuia"),
    @NamedQuery(name = "PqeCasosSeguimiento.findByObsSeguimiento", query = "SELECT p FROM PqeCasosSeguimiento p WHERE p.obsSeguimiento = :obsSeguimiento"),
    @NamedQuery(name = "PqeCasosSeguimiento.findByNomUsuarioRegistra", query = "SELECT p FROM PqeCasosSeguimiento p WHERE p.nomUsuarioRegistra = :nomUsuarioRegistra")})
public class PqeCasosSeguimiento implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_pqe_caso_seguimiento")
    private Integer idPqeCasoSeguimiento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_seguimiento")
    private int numSeguimiento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_caso")
    private int numCaso;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_seguimiento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecSeguimiento;
    @Column(name = "fec_solucion")
    @Temporal(TemporalType.DATE)
    private Date fecSolucion;
    @Column(name = "fec_envio")
    @Temporal(TemporalType.DATE)
    private Date fecEnvio;
    @Column(name = "fec_tramite")
    @Temporal(TemporalType.DATE)
    private Date fecTramite;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_usuario")
    private String nomUsuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "cod_usuario")
    private String codUsuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "courier")
    private String courier;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "num_guia")
    private String numGuia;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8000)
    @Column(name = "obs_seguimiento")
    private String obsSeguimiento;
    @Size(max = 50)
    @Column(name = "nom_usuario_registra")
    private String nomUsuarioRegistra;
    @JoinColumn(name = "id_estado_pqrsf", referencedColumnName = "id_estado_pqrsf")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MaEstadosPqrsf idEstadoPqrsf;
    @JoinColumn(name = "id_respuesta_pqrsf", referencedColumnName = "id_motivo_pqrsf")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMotivosPqrsf idRespuestaPqrsf;
    @JoinColumn(name = "id_pqe_caso", referencedColumnName = "id_pqe_caso")
    @ManyToOne(fetch = FetchType.LAZY)
    private PqeCasos idPqeCaso;

    public PqeCasosSeguimiento() {
    }

    public PqeCasosSeguimiento(Integer idPqeCasoSeguimiento) {
        this.idPqeCasoSeguimiento = idPqeCasoSeguimiento;
    }

    public PqeCasosSeguimiento(Integer idPqeCasoSeguimiento, int numSeguimiento, int numCaso, Date fecSeguimiento, String nomUsuario, String codUsuario, String courier, String numGuia, String obsSeguimiento) {
        this.idPqeCasoSeguimiento = idPqeCasoSeguimiento;
        this.numSeguimiento = numSeguimiento;
        this.numCaso = numCaso;
        this.fecSeguimiento = fecSeguimiento;
        this.nomUsuario = nomUsuario;
        this.codUsuario = codUsuario;
        this.courier = courier;
        this.numGuia = numGuia;
        this.obsSeguimiento = obsSeguimiento;
    }

    public Integer getIdPqeCasoSeguimiento() {
        return idPqeCasoSeguimiento;
    }

    public void setIdPqeCasoSeguimiento(Integer idPqeCasoSeguimiento) {
        this.idPqeCasoSeguimiento = idPqeCasoSeguimiento;
    }

    public int getNumSeguimiento() {
        return numSeguimiento;
    }

    public void setNumSeguimiento(int numSeguimiento) {
        this.numSeguimiento = numSeguimiento;
    }

    public int getNumCaso() {
        return numCaso;
    }

    public void setNumCaso(int numCaso) {
        this.numCaso = numCaso;
    }

    public Date getFecSeguimiento() {
        return fecSeguimiento;
    }

    public void setFecSeguimiento(Date fecSeguimiento) {
        this.fecSeguimiento = fecSeguimiento;
    }

    public Date getFecSolucion() {
        return fecSolucion;
    }

    public void setFecSolucion(Date fecSolucion) {
        this.fecSolucion = fecSolucion;
    }

    public Date getFecEnvio() {
        return fecEnvio;
    }

    public void setFecEnvio(Date fecEnvio) {
        this.fecEnvio = fecEnvio;
    }

    public Date getFecTramite() {
        return fecTramite;
    }

    public void setFecTramite(Date fecTramite) {
        this.fecTramite = fecTramite;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public String getCodUsuario() {
        return codUsuario;
    }

    public void setCodUsuario(String codUsuario) {
        this.codUsuario = codUsuario;
    }

    public String getCourier() {
        return courier;
    }

    public void setCourier(String courier) {
        this.courier = courier;
    }

    public String getNumGuia() {
        return numGuia;
    }

    public void setNumGuia(String numGuia) {
        this.numGuia = numGuia;
    }

    public String getObsSeguimiento() {
        return obsSeguimiento;
    }

    public void setObsSeguimiento(String obsSeguimiento) {
        this.obsSeguimiento = obsSeguimiento;
    }

    public String getNomUsuarioRegistra() {
        return nomUsuarioRegistra;
    }

    public void setNomUsuarioRegistra(String nomUsuarioRegistra) {
        this.nomUsuarioRegistra = nomUsuarioRegistra;
    }

    public MaEstadosPqrsf getIdEstadoPqrsf() {
        return idEstadoPqrsf;
    }

    public void setIdEstadoPqrsf(MaEstadosPqrsf idEstadoPqrsf) {
        this.idEstadoPqrsf = idEstadoPqrsf;
    }

    public MaMotivosPqrsf getIdRespuestaPqrsf() {
        return idRespuestaPqrsf;
    }

    public void setIdRespuestaPqrsf(MaMotivosPqrsf idRespuestaPqrsf) {
        this.idRespuestaPqrsf = idRespuestaPqrsf;
    }

    public PqeCasos getIdPqeCaso() {
        return idPqeCaso;
    }

    public void setIdPqeCaso(PqeCasos idPqeCaso) {
        this.idPqeCaso = idPqeCaso;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPqeCasoSeguimiento != null ? idPqeCasoSeguimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqeCasosSeguimiento)) {
            return false;
        }
        PqeCasosSeguimiento other = (PqeCasosSeguimiento) object;
        if ((this.idPqeCasoSeguimiento == null && other.idPqeCasoSeguimiento != null) || (this.idPqeCasoSeguimiento != null && !this.idPqeCasoSeguimiento.equals(other.idPqeCasoSeguimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.PqeCasosSeguimiento[ idPqeCasoSeguimiento=" + idPqeCasoSeguimiento + " ]";
    }
    
}
