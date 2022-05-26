/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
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
@Table(name = "ms_usuario_grupos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsUsuarioGrupos.findAll", query = "SELECT m FROM MsUsuarioGrupos m"),
    @NamedQuery(name = "MsUsuarioGrupos.findById", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.id = :id"),
    @NamedQuery(name = "MsUsuarioGrupos.findByMaeGrupoId", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.maeGrupoId = :maeGrupoId"),
    @NamedQuery(name = "MsUsuarioGrupos.findByMaeGrupoCodigo", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.maeGrupoCodigo = :maeGrupoCodigo"),
    @NamedQuery(name = "MsUsuarioGrupos.findByMaeGrupoValor", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.maeGrupoValor = :maeGrupoValor"),
    @NamedQuery(name = "MsUsuarioGrupos.findByMaeSubGrupoId", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.maeSubGrupoId = :maeSubGrupoId"),
    @NamedQuery(name = "MsUsuarioGrupos.findByMaeSubGrupoCodigo", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.maeSubGrupoCodigo = :maeSubGrupoCodigo"),
    @NamedQuery(name = "MsUsuarioGrupos.findByMaeSubGrupoValor", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.maeSubGrupoValor = :maeSubGrupoValor"),
    @NamedQuery(name = "MsUsuarioGrupos.findByActivo", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.activo = :activo"),
    @NamedQuery(name = "MsUsuarioGrupos.findByUsuarioCrea", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "MsUsuarioGrupos.findByTerminalCrea", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "MsUsuarioGrupos.findByFechaHoraCrea", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "MsUsuarioGrupos.findByUsuarioModifica", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "MsUsuarioGrupos.findByTerminalModifica", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "MsUsuarioGrupos.findByFechaHoraModifica", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.fechaHoraModifica = :fechaHoraModifica"),
    @NamedQuery(name = "MsUsuarioGrupos.findByUsuarioElimina", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.usuarioElimina = :usuarioElimina"),
    @NamedQuery(name = "MsUsuarioGrupos.findByTerminalElimina", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.terminalElimina = :terminalElimina"),
    @NamedQuery(name = "MsUsuarioGrupos.findByFechaHoraElimina", query = "SELECT m FROM MsUsuarioGrupos m WHERE m.fechaHoraElimina = :fechaHoraElimina")})
public class MsUsuarioGrupos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_grupo_id")
    private int maeGrupoId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "mae_grupo_codigo")
    private String maeGrupoCodigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "mae_grupo_valor")
    private String maeGrupoValor;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_sub_grupo_id")
    private int maeSubGrupoId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "mae_sub_grupo_codigo")
    private String maeSubGrupoCodigo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "mae_sub_grupo_valor")
    private String maeSubGrupoValor;
    @Column(name = "activo")
    private Boolean activo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @Size(max = 128)
    @Column(name = "usuario_modifica")
    private String usuarioModifica;
    @Size(max = 16)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;
    @Size(max = 128)
    @Column(name = "usuario_elimina")
    private String usuarioElimina;
    @Size(max = 16)
    @Column(name = "terminal_elimina")
    private String terminalElimina;
    @Column(name = "fecha_hora_elimina")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraElimina;
    @JoinColumn(name = "gn_usuarios_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private GnUsuarios gnUsuariosId;
    @JoinColumn(name = "ms_categorias_id", referencedColumnName = "id")
    @ManyToOne
    private MsCategorias msCategoriasId;

    public MsUsuarioGrupos() {
    }

    public MsUsuarioGrupos(Integer id) {
        this.id = id;
    }

    public MsUsuarioGrupos(Integer id, int maeGrupoId, String maeGrupoCodigo, String maeGrupoValor, int maeSubGrupoId, String maeSubGrupoCodigo, String maeSubGrupoValor, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeGrupoId = maeGrupoId;
        this.maeGrupoCodigo = maeGrupoCodigo;
        this.maeGrupoValor = maeGrupoValor;
        this.maeSubGrupoId = maeSubGrupoId;
        this.maeSubGrupoCodigo = maeSubGrupoCodigo;
        this.maeSubGrupoValor = maeSubGrupoValor;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrea = terminalCrea;
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getMaeGrupoId() {
        return maeGrupoId;
    }

    public void setMaeGrupoId(int maeGrupoId) {
        this.maeGrupoId = maeGrupoId;
    }

    public String getMaeGrupoCodigo() {
        return maeGrupoCodigo;
    }

    public void setMaeGrupoCodigo(String maeGrupoCodigo) {
        this.maeGrupoCodigo = maeGrupoCodigo;
    }

    public String getMaeGrupoValor() {
        return maeGrupoValor;
    }

    public void setMaeGrupoValor(String maeGrupoValor) {
        this.maeGrupoValor = maeGrupoValor;
    }

    public int getMaeSubGrupoId() {
        return maeSubGrupoId;
    }

    public void setMaeSubGrupoId(int maeSubGrupoId) {
        this.maeSubGrupoId = maeSubGrupoId;
    }

    public String getMaeSubGrupoCodigo() {
        return maeSubGrupoCodigo;
    }

    public void setMaeSubGrupoCodigo(String maeSubGrupoCodigo) {
        this.maeSubGrupoCodigo = maeSubGrupoCodigo;
    }

    public String getMaeSubGrupoValor() {
        return maeSubGrupoValor;
    }

    public void setMaeSubGrupoValor(String maeSubGrupoValor) {
        this.maeSubGrupoValor = maeSubGrupoValor;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getTerminalCrea() {
        return terminalCrea;
    }

    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public String getTerminalModifica() {
        return terminalModifica;
    }

    public void setTerminalModifica(String terminalModifica) {
        this.terminalModifica = terminalModifica;
    }

    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
    }

    public String getUsuarioElimina() {
        return usuarioElimina;
    }

    public void setUsuarioElimina(String usuarioElimina) {
        this.usuarioElimina = usuarioElimina;
    }

    public String getTerminalElimina() {
        return terminalElimina;
    }

    public void setTerminalElimina(String terminalElimina) {
        this.terminalElimina = terminalElimina;
    }

    public Date getFechaHoraElimina() {
        return fechaHoraElimina;
    }

    public void setFechaHoraElimina(Date fechaHoraElimina) {
        this.fechaHoraElimina = fechaHoraElimina;
    }

    public GnUsuarios getGnUsuariosId() {
        return gnUsuariosId;
    }

    public void setGnUsuariosId(GnUsuarios gnUsuariosId) {
        this.gnUsuariosId = gnUsuariosId;
    }

    public MsCategorias getMsCategoriasId() {
        return msCategoriasId;
    }

    public void setMsCategoriasId(MsCategorias msCategoriasId) {
        this.msCategoriasId = msCategoriasId;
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
        if (!(object instanceof MsUsuarioGrupos)) {
            return false;
        }
        MsUsuarioGrupos other = (MsUsuarioGrupos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsUsuarioGrupos[ id=" + id + " ]";
    }
    
}
