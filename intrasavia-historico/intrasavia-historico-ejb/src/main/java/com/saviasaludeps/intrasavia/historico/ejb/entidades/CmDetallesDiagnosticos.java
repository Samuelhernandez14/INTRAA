/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigInteger;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author Fabian Coronel
 */
@Entity
@Table(name = "cm_detalles_diagnosticos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmDetallesDiagnosticos.findAll", query = "SELECT c FROM CmDetallesDiagnosticos c"),
    @NamedQuery(name = "CmDetallesDiagnosticos.findByIdDetalleDiagnostico", query = "SELECT c FROM CmDetallesDiagnosticos c WHERE c.idDetalleDiagnostico = :idDetalleDiagnostico"),
    @NamedQuery(name = "CmDetallesDiagnosticos.findByNumRadica", query = "SELECT c FROM CmDetallesDiagnosticos c WHERE c.numRadica = :numRadica"),
    @NamedQuery(name = "CmDetallesDiagnosticos.findByItem", query = "SELECT c FROM CmDetallesDiagnosticos c WHERE c.item = :item"),
    @NamedQuery(name = "CmDetallesDiagnosticos.findByIdDiagnosticoPpal", query = "SELECT c FROM CmDetallesDiagnosticos c WHERE c.idDiagnosticoPpal = :idDiagnosticoPpal"),
    @NamedQuery(name = "CmDetallesDiagnosticos.findByCodDiagnostico", query = "SELECT c FROM CmDetallesDiagnosticos c WHERE c.codDiagnostico = :codDiagnostico"),
    @NamedQuery(name = "CmDetallesDiagnosticos.findByIdDiagnosticoRel1", query = "SELECT c FROM CmDetallesDiagnosticos c WHERE c.idDiagnosticoRel1 = :idDiagnosticoRel1"),
    @NamedQuery(name = "CmDetallesDiagnosticos.findByCodDiagnosticoRelacionado", query = "SELECT c FROM CmDetallesDiagnosticos c WHERE c.codDiagnosticoRelacionado = :codDiagnosticoRelacionado"),
    @NamedQuery(name = "CmDetallesDiagnosticos.findByIdDiagnosticoRel2", query = "SELECT c FROM CmDetallesDiagnosticos c WHERE c.idDiagnosticoRel2 = :idDiagnosticoRel2"),
    @NamedQuery(name = "CmDetallesDiagnosticos.findByCodDiagnosticoRelacionado2", query = "SELECT c FROM CmDetallesDiagnosticos c WHERE c.codDiagnosticoRelacionado2 = :codDiagnosticoRelacionado2"),
    @NamedQuery(name = "CmDetallesDiagnosticos.findByIdDiagnosticoRel3", query = "SELECT c FROM CmDetallesDiagnosticos c WHERE c.idDiagnosticoRel3 = :idDiagnosticoRel3"),
    @NamedQuery(name = "CmDetallesDiagnosticos.findByCodDiagnosticoRelacionado3", query = "SELECT c FROM CmDetallesDiagnosticos c WHERE c.codDiagnosticoRelacionado3 = :codDiagnosticoRelacionado3")})
public class CmDetallesDiagnosticos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_detalle_diagnostico")
    private Integer idDetalleDiagnostico;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_radica")
    private BigInteger numRadica;
    @Basic(optional = false)
    @NotNull
    @Column(name = "item")
    private int item;
    @Column(name = "id_diagnostico_ppal")
    private Integer idDiagnosticoPpal;
    @Size(max = 10)
    @Column(name = "cod_diagnostico")
    private String codDiagnostico;
    @Column(name = "id_diagnostico_rel1")
    private Integer idDiagnosticoRel1;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_relacionado")
    private String codDiagnosticoRelacionado;
    @Column(name = "id_diagnostico_rel2")
    private Integer idDiagnosticoRel2;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_relacionado_2")
    private String codDiagnosticoRelacionado2;
    @Column(name = "id_diagnostico_rel3")
    private Integer idDiagnosticoRel3;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_relacionado_3")
    private String codDiagnosticoRelacionado3;
    @JoinColumn(name = "id_cuenta_medica_detalle", referencedColumnName = "id_cuenta_medica_detalle")
    @ManyToOne
    private CmCuentasMedicasDetalles idCuentaMedicaDetalle;

    public CmDetallesDiagnosticos() {
    }

    public CmDetallesDiagnosticos(Integer idDetalleDiagnostico) {
        this.idDetalleDiagnostico = idDetalleDiagnostico;
    }

    public CmDetallesDiagnosticos(Integer idDetalleDiagnostico, BigInteger numRadica, int item) {
        this.idDetalleDiagnostico = idDetalleDiagnostico;
        this.numRadica = numRadica;
        this.item = item;
    }

    public Integer getIdDetalleDiagnostico() {
        return idDetalleDiagnostico;
    }

    public void setIdDetalleDiagnostico(Integer idDetalleDiagnostico) {
        this.idDetalleDiagnostico = idDetalleDiagnostico;
    }

    public BigInteger getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(BigInteger numRadica) {
        this.numRadica = numRadica;
    }

    public int getItem() {
        return item;
    }

    public void setItem(int item) {
        this.item = item;
    }

    public Integer getIdDiagnosticoPpal() {
        return idDiagnosticoPpal;
    }

    public void setIdDiagnosticoPpal(Integer idDiagnosticoPpal) {
        this.idDiagnosticoPpal = idDiagnosticoPpal;
    }

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    public Integer getIdDiagnosticoRel1() {
        return idDiagnosticoRel1;
    }

    public void setIdDiagnosticoRel1(Integer idDiagnosticoRel1) {
        this.idDiagnosticoRel1 = idDiagnosticoRel1;
    }

    public String getCodDiagnosticoRelacionado() {
        return codDiagnosticoRelacionado;
    }

    public void setCodDiagnosticoRelacionado(String codDiagnosticoRelacionado) {
        this.codDiagnosticoRelacionado = codDiagnosticoRelacionado;
    }

    public Integer getIdDiagnosticoRel2() {
        return idDiagnosticoRel2;
    }

    public void setIdDiagnosticoRel2(Integer idDiagnosticoRel2) {
        this.idDiagnosticoRel2 = idDiagnosticoRel2;
    }

    public String getCodDiagnosticoRelacionado2() {
        return codDiagnosticoRelacionado2;
    }

    public void setCodDiagnosticoRelacionado2(String codDiagnosticoRelacionado2) {
        this.codDiagnosticoRelacionado2 = codDiagnosticoRelacionado2;
    }

    public Integer getIdDiagnosticoRel3() {
        return idDiagnosticoRel3;
    }

    public void setIdDiagnosticoRel3(Integer idDiagnosticoRel3) {
        this.idDiagnosticoRel3 = idDiagnosticoRel3;
    }

    public String getCodDiagnosticoRelacionado3() {
        return codDiagnosticoRelacionado3;
    }

    public void setCodDiagnosticoRelacionado3(String codDiagnosticoRelacionado3) {
        this.codDiagnosticoRelacionado3 = codDiagnosticoRelacionado3;
    }

    public CmCuentasMedicasDetalles getIdCuentaMedicaDetalle() {
        return idCuentaMedicaDetalle;
    }

    public void setIdCuentaMedicaDetalle(CmCuentasMedicasDetalles idCuentaMedicaDetalle) {
        this.idCuentaMedicaDetalle = idCuentaMedicaDetalle;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDetalleDiagnostico != null ? idDetalleDiagnostico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmDetallesDiagnosticos)) {
            return false;
        }
        CmDetallesDiagnosticos other = (CmDetallesDiagnosticos) object;
        if ((this.idDetalleDiagnostico == null && other.idDetalleDiagnostico != null) || (this.idDetalleDiagnostico != null && !this.idDetalleDiagnostico.equals(other.idDetalleDiagnostico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmDetallesDiagnosticos[ idDetalleDiagnostico=" + idDetalleDiagnostico + " ]";
    }
    
}
