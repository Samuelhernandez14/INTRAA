/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "pe_afiliados_programas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PeAfiliadosProgramas.findAll", query = "SELECT p FROM PeAfiliadosProgramas p"),
    @NamedQuery(name = "PeAfiliadosProgramas.findById", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.id = :id"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByActivo", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.activo = :activo"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByMaeCausaActivoId", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.maeCausaActivoId = :maeCausaActivoId"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByMaeCausaInactivoId", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.maeCausaInactivoId = :maeCausaInactivoId"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByFechaInicioPrograma", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.fechaInicioPrograma = :fechaInicioPrograma"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByFechaFinPrograma", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.fechaFinPrograma = :fechaFinPrograma"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByMaeDxPrincipalId", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.maeDxPrincipalId = :maeDxPrincipalId"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByMaeDx2Id", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.maeDx2Id = :maeDx2Id"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByMaeDx3Id", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.maeDx3Id = :maeDx3Id"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByFechaDiagnostico", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.fechaDiagnostico = :fechaDiagnostico"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByMaeRegionCorporalId", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.maeRegionCorporalId = :maeRegionCorporalId"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByMaeMedioDxId", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.maeMedioDxId = :maeMedioDxId"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByUsuarioCrea", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByTerminalCrea", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByFechaHoraCrea", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByUsuarioModifica", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByTerminalModifica", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "PeAfiliadosProgramas.findByFechaHoraModifica", query = "SELECT p FROM PeAfiliadosProgramas p WHERE p.fechaHoraModifica = :fechaHoraModifica")})
public class PeAfiliadosProgramas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "activo")
    private boolean activo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_causa_activo_id")
    private int maeCausaActivoId;
    @Column(name = "mae_causa_inactivo_id")
    private Integer maeCausaInactivoId;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_inicio_programa")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaInicioPrograma;
    @Column(name = "fecha_fin_programa")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFinPrograma;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_dx_principal_id")
    private int maeDxPrincipalId;
    @Column(name = "mae_dx_2_id")
    private Integer maeDx2Id;
    @Column(name = "mae_dx_3_id")
    private Integer maeDx3Id;
    @Column(name = "fecha_diagnostico")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaDiagnostico;
    @Column(name = "mae_region_corporal_id")
    private Integer maeRegionCorporalId;
    @Column(name = "mae_medio_dx_id")
    private Integer maeMedioDxId;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "peAfiliadosId", fetch = FetchType.LAZY)
    private List<PeAdjuntos> peAdjuntosList;
    @JoinColumn(name = "pe_programas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private PeProgramas peProgramasId;
    @JoinColumn(name = "aseg_afiliados_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private AsegAfiliados asegAfiliadosId;
    @JoinColumn(name = "cnt_prestador_sedes_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private CntPrestadorSedes cntPrestadorSedesId;
    @JoinColumn(name = "usuarios_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Usuarios usuariosId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "peAfiliadosProgramasId", fetch = FetchType.LAZY)
    private List<PeGestiones> peGestionesList;

    public PeAfiliadosProgramas() {
    }

    public PeAfiliadosProgramas(Integer id) {
        this.id = id;
    }

    public PeAfiliadosProgramas(Integer id, boolean activo, int maeCausaActivoId, Date fechaInicioPrograma, int maeDxPrincipalId, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.activo = activo;
        this.maeCausaActivoId = maeCausaActivoId;
        this.fechaInicioPrograma = fechaInicioPrograma;
        this.maeDxPrincipalId = maeDxPrincipalId;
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

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public int getMaeCausaActivoId() {
        return maeCausaActivoId;
    }

    public void setMaeCausaActivoId(int maeCausaActivoId) {
        this.maeCausaActivoId = maeCausaActivoId;
    }

    public Integer getMaeCausaInactivoId() {
        return maeCausaInactivoId;
    }

    public void setMaeCausaInactivoId(Integer maeCausaInactivoId) {
        this.maeCausaInactivoId = maeCausaInactivoId;
    }

    public Date getFechaInicioPrograma() {
        return fechaInicioPrograma;
    }

    public void setFechaInicioPrograma(Date fechaInicioPrograma) {
        this.fechaInicioPrograma = fechaInicioPrograma;
    }

    public Date getFechaFinPrograma() {
        return fechaFinPrograma;
    }

    public void setFechaFinPrograma(Date fechaFinPrograma) {
        this.fechaFinPrograma = fechaFinPrograma;
    }

    public int getMaeDxPrincipalId() {
        return maeDxPrincipalId;
    }

    public void setMaeDxPrincipalId(int maeDxPrincipalId) {
        this.maeDxPrincipalId = maeDxPrincipalId;
    }

    public Integer getMaeDx2Id() {
        return maeDx2Id;
    }

    public void setMaeDx2Id(Integer maeDx2Id) {
        this.maeDx2Id = maeDx2Id;
    }

    public Integer getMaeDx3Id() {
        return maeDx3Id;
    }

    public void setMaeDx3Id(Integer maeDx3Id) {
        this.maeDx3Id = maeDx3Id;
    }

    public Date getFechaDiagnostico() {
        return fechaDiagnostico;
    }

    public void setFechaDiagnostico(Date fechaDiagnostico) {
        this.fechaDiagnostico = fechaDiagnostico;
    }

    public Integer getMaeRegionCorporalId() {
        return maeRegionCorporalId;
    }

    public void setMaeRegionCorporalId(Integer maeRegionCorporalId) {
        this.maeRegionCorporalId = maeRegionCorporalId;
    }

    public Integer getMaeMedioDxId() {
        return maeMedioDxId;
    }

    public void setMaeMedioDxId(Integer maeMedioDxId) {
        this.maeMedioDxId = maeMedioDxId;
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

    @XmlTransient
    public List<PeAdjuntos> getPeAdjuntosList() {
        return peAdjuntosList;
    }

    public void setPeAdjuntosList(List<PeAdjuntos> peAdjuntosList) {
        this.peAdjuntosList = peAdjuntosList;
    }

    public PeProgramas getPeProgramasId() {
        return peProgramasId;
    }

    public void setPeProgramasId(PeProgramas peProgramasId) {
        this.peProgramasId = peProgramasId;
    }

    public AsegAfiliados getAsegAfiliadosId() {
        return asegAfiliadosId;
    }

    public void setAsegAfiliadosId(AsegAfiliados asegAfiliadosId) {
        this.asegAfiliadosId = asegAfiliadosId;
    }

    public CntPrestadorSedes getCntPrestadorSedesId() {
        return cntPrestadorSedesId;
    }

    public void setCntPrestadorSedesId(CntPrestadorSedes cntPrestadorSedesId) {
        this.cntPrestadorSedesId = cntPrestadorSedesId;
    }

    public Usuarios getUsuariosId() {
        return usuariosId;
    }

    public void setUsuariosId(Usuarios usuariosId) {
        this.usuariosId = usuariosId;
    }

    @XmlTransient
    public List<PeGestiones> getPeGestionesList() {
        return peGestionesList;
    }

    public void setPeGestionesList(List<PeGestiones> peGestionesList) {
        this.peGestionesList = peGestionesList;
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
        if (!(object instanceof PeAfiliadosProgramas)) {
            return false;
        }
        PeAfiliadosProgramas other = (PeAfiliadosProgramas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.PeAfiliadosProgramas[ id=" + id + " ]";
    }
    
}
