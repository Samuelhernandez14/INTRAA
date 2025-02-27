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
@Table(name = "au_anexo4_log_autorizaciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AuAnexo4LogAutorizaciones.findAll", query = "SELECT a FROM AuAnexo4LogAutorizaciones a"),
    @NamedQuery(name = "AuAnexo4LogAutorizaciones.findByIdAnexo4LogAutorizacion", query = "SELECT a FROM AuAnexo4LogAutorizaciones a WHERE a.idAnexo4LogAutorizacion = :idAnexo4LogAutorizacion"),
    @NamedQuery(name = "AuAnexo4LogAutorizaciones.findByIdGrupoServicio", query = "SELECT a FROM AuAnexo4LogAutorizaciones a WHERE a.idGrupoServicio = :idGrupoServicio"),
    @NamedQuery(name = "AuAnexo4LogAutorizaciones.findByNumAutorizacion", query = "SELECT a FROM AuAnexo4LogAutorizaciones a WHERE a.numAutorizacion = :numAutorizacion"),
    @NamedQuery(name = "AuAnexo4LogAutorizaciones.findByCodGrupo", query = "SELECT a FROM AuAnexo4LogAutorizaciones a WHERE a.codGrupo = :codGrupo"),
    @NamedQuery(name = "AuAnexo4LogAutorizaciones.findByCodServicio", query = "SELECT a FROM AuAnexo4LogAutorizaciones a WHERE a.codServicio = :codServicio"),
    @NamedQuery(name = "AuAnexo4LogAutorizaciones.findByEstadoLog", query = "SELECT a FROM AuAnexo4LogAutorizaciones a WHERE a.estadoLog = :estadoLog"),
    @NamedQuery(name = "AuAnexo4LogAutorizaciones.findByCausaLog", query = "SELECT a FROM AuAnexo4LogAutorizaciones a WHERE a.causaLog = :causaLog"),
    @NamedQuery(name = "AuAnexo4LogAutorizaciones.findByFecModificacion", query = "SELECT a FROM AuAnexo4LogAutorizaciones a WHERE a.fecModificacion = :fecModificacion"),
    @NamedQuery(name = "AuAnexo4LogAutorizaciones.findByNomUsuario", query = "SELECT a FROM AuAnexo4LogAutorizaciones a WHERE a.nomUsuario = :nomUsuario")})
public class AuAnexo4LogAutorizaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_anexo4_log_autorizacion")
    private Integer idAnexo4LogAutorizacion;
    @Column(name = "id_grupo_servicio")
    private Integer idGrupoServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "num_autorizacion")
    private String numAutorizacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "cod_grupo")
    private String codGrupo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "estado_log")
    private String estadoLog;
    @Size(max = 100)
    @Column(name = "causa_log")
    private String causaLog;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_modificacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecModificacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_usuario")
    private String nomUsuario;
    @JoinColumn(name = "id_anexo4", referencedColumnName = "id_anexo4")
    @ManyToOne(fetch = FetchType.LAZY)
    private AuAnexo4 idAnexo4;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServicios idServicio;
    @JoinColumn(name = "id_usuario_sistema", referencedColumnName = "id_usuario_sistema")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaUsuariosSistema idUsuarioSistema;

    public AuAnexo4LogAutorizaciones() {
    }

    public AuAnexo4LogAutorizaciones(Integer idAnexo4LogAutorizacion) {
        this.idAnexo4LogAutorizacion = idAnexo4LogAutorizacion;
    }

    public AuAnexo4LogAutorizaciones(Integer idAnexo4LogAutorizacion, String numAutorizacion, String codGrupo, String codServicio, String estadoLog, Date fecModificacion, String nomUsuario) {
        this.idAnexo4LogAutorizacion = idAnexo4LogAutorizacion;
        this.numAutorizacion = numAutorizacion;
        this.codGrupo = codGrupo;
        this.codServicio = codServicio;
        this.estadoLog = estadoLog;
        this.fecModificacion = fecModificacion;
        this.nomUsuario = nomUsuario;
    }

    public Integer getIdAnexo4LogAutorizacion() {
        return idAnexo4LogAutorizacion;
    }

    public void setIdAnexo4LogAutorizacion(Integer idAnexo4LogAutorizacion) {
        this.idAnexo4LogAutorizacion = idAnexo4LogAutorizacion;
    }

    public Integer getIdGrupoServicio() {
        return idGrupoServicio;
    }

    public void setIdGrupoServicio(Integer idGrupoServicio) {
        this.idGrupoServicio = idGrupoServicio;
    }

    public String getNumAutorizacion() {
        return numAutorizacion;
    }

    public void setNumAutorizacion(String numAutorizacion) {
        this.numAutorizacion = numAutorizacion;
    }

    public String getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(String codGrupo) {
        this.codGrupo = codGrupo;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getEstadoLog() {
        return estadoLog;
    }

    public void setEstadoLog(String estadoLog) {
        this.estadoLog = estadoLog;
    }

    public String getCausaLog() {
        return causaLog;
    }

    public void setCausaLog(String causaLog) {
        this.causaLog = causaLog;
    }

    public Date getFecModificacion() {
        return fecModificacion;
    }

    public void setFecModificacion(Date fecModificacion) {
        this.fecModificacion = fecModificacion;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public AuAnexo4 getIdAnexo4() {
        return idAnexo4;
    }

    public void setIdAnexo4(AuAnexo4 idAnexo4) {
        this.idAnexo4 = idAnexo4;
    }

    public MaServicios getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(MaServicios idServicio) {
        this.idServicio = idServicio;
    }

    public MaUsuariosSistema getIdUsuarioSistema() {
        return idUsuarioSistema;
    }

    public void setIdUsuarioSistema(MaUsuariosSistema idUsuarioSistema) {
        this.idUsuarioSistema = idUsuarioSistema;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAnexo4LogAutorizacion != null ? idAnexo4LogAutorizacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AuAnexo4LogAutorizaciones)) {
            return false;
        }
        AuAnexo4LogAutorizaciones other = (AuAnexo4LogAutorizaciones) object;
        if ((this.idAnexo4LogAutorizacion == null && other.idAnexo4LogAutorizacion != null) || (this.idAnexo4LogAutorizacion != null && !this.idAnexo4LogAutorizacion.equals(other.idAnexo4LogAutorizacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AuAnexo4LogAutorizaciones[ idAnexo4LogAutorizacion=" + idAnexo4LogAutorizacion + " ]";
    }
    
}
