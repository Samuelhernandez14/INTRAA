/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "ma_especialidades")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaEspecialidades.findAll", query = "SELECT m FROM MaEspecialidades m"),
    @NamedQuery(name = "MaEspecialidades.findByIdEspecialidad", query = "SELECT m FROM MaEspecialidades m WHERE m.idEspecialidad = :idEspecialidad"),
    @NamedQuery(name = "MaEspecialidades.findByCodEspecialidad", query = "SELECT m FROM MaEspecialidades m WHERE m.codEspecialidad = :codEspecialidad"),
    @NamedQuery(name = "MaEspecialidades.findByNomEspecialidad", query = "SELECT m FROM MaEspecialidades m WHERE m.nomEspecialidad = :nomEspecialidad"),
    @NamedQuery(name = "MaEspecialidades.findByEstEspecialidad", query = "SELECT m FROM MaEspecialidades m WHERE m.estEspecialidad = :estEspecialidad"),
    @NamedQuery(name = "MaEspecialidades.findBySomEspecialidad", query = "SELECT m FROM MaEspecialidades m WHERE m.somEspecialidad = :somEspecialidad")})
public class MaEspecialidades implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_especialidad")
    private Integer idEspecialidad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 3)
    @Column(name = "cod_especialidad")
    private String codEspecialidad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "nom_especialidad")
    private String nomEspecialidad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "est_especialidad")
    private String estEspecialidad;
    @Column(name = "som_especialidad")
    private Integer somEspecialidad;
    @OneToMany(mappedBy = "idEspecialidad", fetch = FetchType.LAZY)
    private List<CtCtcMedicamentos> ctCtcMedicamentosList;
    @OneToMany(mappedBy = "idEspecialidad", fetch = FetchType.LAZY)
    private List<CrAcciones> crAccionesList;
    @OneToMany(mappedBy = "idEspecialidad", fetch = FetchType.LAZY)
    private List<AcAuditoriasAtenciones> acAuditoriasAtencionesList;
    @OneToMany(mappedBy = "idEspecialidad", fetch = FetchType.LAZY)
    private List<AuAnexo4> auAnexo4List;
    @OneToMany(mappedBy = "idEspecialidad", fetch = FetchType.LAZY)
    private List<CrContactosDatosClinicos> crContactosDatosClinicosList;
    @OneToMany(mappedBy = "idEspecialidad", fetch = FetchType.LAZY)
    private List<CtCtcProcedimientos> ctCtcProcedimientosList;

    public MaEspecialidades() {
    }

    public MaEspecialidades(Integer idEspecialidad) {
        this.idEspecialidad = idEspecialidad;
    }

    public MaEspecialidades(Integer idEspecialidad, String codEspecialidad, String nomEspecialidad, String estEspecialidad) {
        this.idEspecialidad = idEspecialidad;
        this.codEspecialidad = codEspecialidad;
        this.nomEspecialidad = nomEspecialidad;
        this.estEspecialidad = estEspecialidad;
    }

    public Integer getIdEspecialidad() {
        return idEspecialidad;
    }

    public void setIdEspecialidad(Integer idEspecialidad) {
        this.idEspecialidad = idEspecialidad;
    }

    public String getCodEspecialidad() {
        return codEspecialidad;
    }

    public void setCodEspecialidad(String codEspecialidad) {
        this.codEspecialidad = codEspecialidad;
    }

    public String getNomEspecialidad() {
        return nomEspecialidad;
    }

    public void setNomEspecialidad(String nomEspecialidad) {
        this.nomEspecialidad = nomEspecialidad;
    }

    public String getEstEspecialidad() {
        return estEspecialidad;
    }

    public void setEstEspecialidad(String estEspecialidad) {
        this.estEspecialidad = estEspecialidad;
    }

    public Integer getSomEspecialidad() {
        return somEspecialidad;
    }

    public void setSomEspecialidad(Integer somEspecialidad) {
        this.somEspecialidad = somEspecialidad;
    }

    @XmlTransient
    public List<CtCtcMedicamentos> getCtCtcMedicamentosList() {
        return ctCtcMedicamentosList;
    }

    public void setCtCtcMedicamentosList(List<CtCtcMedicamentos> ctCtcMedicamentosList) {
        this.ctCtcMedicamentosList = ctCtcMedicamentosList;
    }

    @XmlTransient
    public List<CrAcciones> getCrAccionesList() {
        return crAccionesList;
    }

    public void setCrAccionesList(List<CrAcciones> crAccionesList) {
        this.crAccionesList = crAccionesList;
    }

    @XmlTransient
    public List<AcAuditoriasAtenciones> getAcAuditoriasAtencionesList() {
        return acAuditoriasAtencionesList;
    }

    public void setAcAuditoriasAtencionesList(List<AcAuditoriasAtenciones> acAuditoriasAtencionesList) {
        this.acAuditoriasAtencionesList = acAuditoriasAtencionesList;
    }

    @XmlTransient
    public List<AuAnexo4> getAuAnexo4List() {
        return auAnexo4List;
    }

    public void setAuAnexo4List(List<AuAnexo4> auAnexo4List) {
        this.auAnexo4List = auAnexo4List;
    }

    @XmlTransient
    public List<CrContactosDatosClinicos> getCrContactosDatosClinicosList() {
        return crContactosDatosClinicosList;
    }

    public void setCrContactosDatosClinicosList(List<CrContactosDatosClinicos> crContactosDatosClinicosList) {
        this.crContactosDatosClinicosList = crContactosDatosClinicosList;
    }

    @XmlTransient
    public List<CtCtcProcedimientos> getCtCtcProcedimientosList() {
        return ctCtcProcedimientosList;
    }

    public void setCtCtcProcedimientosList(List<CtCtcProcedimientos> ctCtcProcedimientosList) {
        this.ctCtcProcedimientosList = ctCtcProcedimientosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEspecialidad != null ? idEspecialidad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaEspecialidades)) {
            return false;
        }
        MaEspecialidades other = (MaEspecialidades) object;
        if ((this.idEspecialidad == null && other.idEspecialidad != null) || (this.idEspecialidad != null && !this.idEspecialidad.equals(other.idEspecialidad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaEspecialidades[ idEspecialidad=" + idEspecialidad + " ]";
    }
    
}
