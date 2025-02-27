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
@Table(name = "cm_rips_servicios_agrupados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmRipsServiciosAgrupados.findAll", query = "SELECT c FROM CmRipsServiciosAgrupados c"),
    @NamedQuery(name = "CmRipsServiciosAgrupados.findByIdRipsServicioAgrupado", query = "SELECT c FROM CmRipsServiciosAgrupados c WHERE c.idRipsServicioAgrupado = :idRipsServicioAgrupado"),
    @NamedQuery(name = "CmRipsServiciosAgrupados.findByIdRipsFactura", query = "SELECT c FROM CmRipsServiciosAgrupados c WHERE c.idRipsFactura = :idRipsFactura"),
    @NamedQuery(name = "CmRipsServiciosAgrupados.findByArchivoControl", query = "SELECT c FROM CmRipsServiciosAgrupados c WHERE c.archivoControl = :archivoControl"),
    @NamedQuery(name = "CmRipsServiciosAgrupados.findByNumFactura", query = "SELECT c FROM CmRipsServiciosAgrupados c WHERE c.numFactura = :numFactura"),
    @NamedQuery(name = "CmRipsServiciosAgrupados.findByIdIpsSede", query = "SELECT c FROM CmRipsServiciosAgrupados c WHERE c.idIpsSede = :idIpsSede"),
    @NamedQuery(name = "CmRipsServiciosAgrupados.findByCodHabilitacionSede", query = "SELECT c FROM CmRipsServiciosAgrupados c WHERE c.codHabilitacionSede = :codHabilitacionSede"),
    @NamedQuery(name = "CmRipsServiciosAgrupados.findByCanServicios", query = "SELECT c FROM CmRipsServiciosAgrupados c WHERE c.canServicios = :canServicios"),
    @NamedQuery(name = "CmRipsServiciosAgrupados.findByValUnitario", query = "SELECT c FROM CmRipsServiciosAgrupados c WHERE c.valUnitario = :valUnitario"),
    @NamedQuery(name = "CmRipsServiciosAgrupados.findByValConcepto", query = "SELECT c FROM CmRipsServiciosAgrupados c WHERE c.valConcepto = :valConcepto")})
public class CmRipsServiciosAgrupados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_rips_servicio_agrupado")
    private Integer idRipsServicioAgrupado;
    @Column(name = "id_rips_factura")
    private Integer idRipsFactura;
    @Size(max = 18)
    @Column(name = "archivo_control")
    private String archivoControl;
    @Size(max = 20)
    @Column(name = "num_factura")
    private String numFactura;
    @Column(name = "id_ips_sede")
    private Integer idIpsSede;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_sede")
    private String codHabilitacionSede;
    @Column(name = "can_servicios")
    private Integer canServicios;
    @Column(name = "val_unitario")
    private Long valUnitario;
    @Column(name = "val_concepto")
    private Long valConcepto;
    @JoinColumn(name = "id_concepto_rips", referencedColumnName = "id_concepto_rips")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaConceptosRips idConceptoRips;

    public CmRipsServiciosAgrupados() {
    }

    public CmRipsServiciosAgrupados(Integer idRipsServicioAgrupado) {
        this.idRipsServicioAgrupado = idRipsServicioAgrupado;
    }

    public Integer getIdRipsServicioAgrupado() {
        return idRipsServicioAgrupado;
    }

    public void setIdRipsServicioAgrupado(Integer idRipsServicioAgrupado) {
        this.idRipsServicioAgrupado = idRipsServicioAgrupado;
    }

    public Integer getIdRipsFactura() {
        return idRipsFactura;
    }

    public void setIdRipsFactura(Integer idRipsFactura) {
        this.idRipsFactura = idRipsFactura;
    }

    public String getArchivoControl() {
        return archivoControl;
    }

    public void setArchivoControl(String archivoControl) {
        this.archivoControl = archivoControl;
    }

    public String getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(String numFactura) {
        this.numFactura = numFactura;
    }

    public Integer getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(Integer idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    public String getCodHabilitacionSede() {
        return codHabilitacionSede;
    }

    public void setCodHabilitacionSede(String codHabilitacionSede) {
        this.codHabilitacionSede = codHabilitacionSede;
    }

    public Integer getCanServicios() {
        return canServicios;
    }

    public void setCanServicios(Integer canServicios) {
        this.canServicios = canServicios;
    }

    public Long getValUnitario() {
        return valUnitario;
    }

    public void setValUnitario(Long valUnitario) {
        this.valUnitario = valUnitario;
    }

    public Long getValConcepto() {
        return valConcepto;
    }

    public void setValConcepto(Long valConcepto) {
        this.valConcepto = valConcepto;
    }

    public MaConceptosRips getIdConceptoRips() {
        return idConceptoRips;
    }

    public void setIdConceptoRips(MaConceptosRips idConceptoRips) {
        this.idConceptoRips = idConceptoRips;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idRipsServicioAgrupado != null ? idRipsServicioAgrupado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmRipsServiciosAgrupados)) {
            return false;
        }
        CmRipsServiciosAgrupados other = (CmRipsServiciosAgrupados) object;
        if ((this.idRipsServicioAgrupado == null && other.idRipsServicioAgrupado != null) || (this.idRipsServicioAgrupado != null && !this.idRipsServicioAgrupado.equals(other.idRipsServicioAgrupado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmRipsServiciosAgrupados[ idRipsServicioAgrupado=" + idRipsServicioAgrupado + " ]";
    }
    
}
