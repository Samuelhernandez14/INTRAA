/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
@Table(name = "cm_rips_facturas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmRipsFacturas.findAll", query = "SELECT c FROM CmRipsFacturas c"),
    @NamedQuery(name = "CmRipsFacturas.findByIdRipsFactura", query = "SELECT c FROM CmRipsFacturas c WHERE c.idRipsFactura = :idRipsFactura"),
    @NamedQuery(name = "CmRipsFacturas.findByIdIpsSede", query = "SELECT c FROM CmRipsFacturas c WHERE c.idIpsSede = :idIpsSede"),
    @NamedQuery(name = "CmRipsFacturas.findByCodHabilitacionIps", query = "SELECT c FROM CmRipsFacturas c WHERE c.codHabilitacionIps = :codHabilitacionIps"),
    @NamedQuery(name = "CmRipsFacturas.findByCodHabilitacionSede", query = "SELECT c FROM CmRipsFacturas c WHERE c.codHabilitacionSede = :codHabilitacionSede"),
    @NamedQuery(name = "CmRipsFacturas.findByRazonSocial", query = "SELECT c FROM CmRipsFacturas c WHERE c.razonSocial = :razonSocial"),
    @NamedQuery(name = "CmRipsFacturas.findByTipoIdentificacion", query = "SELECT c FROM CmRipsFacturas c WHERE c.tipoIdentificacion = :tipoIdentificacion"),
    @NamedQuery(name = "CmRipsFacturas.findByNit", query = "SELECT c FROM CmRipsFacturas c WHERE c.nit = :nit"),
    @NamedQuery(name = "CmRipsFacturas.findByNumFactura", query = "SELECT c FROM CmRipsFacturas c WHERE c.numFactura = :numFactura"),
    @NamedQuery(name = "CmRipsFacturas.findByFecFactura", query = "SELECT c FROM CmRipsFacturas c WHERE c.fecFactura = :fecFactura"),
    @NamedQuery(name = "CmRipsFacturas.findByFecInicio", query = "SELECT c FROM CmRipsFacturas c WHERE c.fecInicio = :fecInicio"),
    @NamedQuery(name = "CmRipsFacturas.findByFecFinal", query = "SELECT c FROM CmRipsFacturas c WHERE c.fecFinal = :fecFinal"),
    @NamedQuery(name = "CmRipsFacturas.findByCodEps", query = "SELECT c FROM CmRipsFacturas c WHERE c.codEps = :codEps"),
    @NamedQuery(name = "CmRipsFacturas.findByNomAdministradora", query = "SELECT c FROM CmRipsFacturas c WHERE c.nomAdministradora = :nomAdministradora"),
    @NamedQuery(name = "CmRipsFacturas.findByContrato", query = "SELECT c FROM CmRipsFacturas c WHERE c.contrato = :contrato"),
    @NamedQuery(name = "CmRipsFacturas.findByPlanBeneficios", query = "SELECT c FROM CmRipsFacturas c WHERE c.planBeneficios = :planBeneficios"),
    @NamedQuery(name = "CmRipsFacturas.findByNumPoliza", query = "SELECT c FROM CmRipsFacturas c WHERE c.numPoliza = :numPoliza"),
    @NamedQuery(name = "CmRipsFacturas.findByValCopago", query = "SELECT c FROM CmRipsFacturas c WHERE c.valCopago = :valCopago"),
    @NamedQuery(name = "CmRipsFacturas.findByValComision", query = "SELECT c FROM CmRipsFacturas c WHERE c.valComision = :valComision"),
    @NamedQuery(name = "CmRipsFacturas.findByValDescuento", query = "SELECT c FROM CmRipsFacturas c WHERE c.valDescuento = :valDescuento"),
    @NamedQuery(name = "CmRipsFacturas.findByValAPagar", query = "SELECT c FROM CmRipsFacturas c WHERE c.valAPagar = :valAPagar"),
    @NamedQuery(name = "CmRipsFacturas.findByArchivoControl", query = "SELECT c FROM CmRipsFacturas c WHERE c.archivoControl = :archivoControl")})
public class CmRipsFacturas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_rips_factura")
    private Integer idRipsFactura;
    @Column(name = "id_ips_sede")
    private Integer idIpsSede;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_ips")
    private String codHabilitacionIps;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_sede")
    private String codHabilitacionSede;
    @Size(max = 250)
    @Column(name = "razon_social")
    private String razonSocial;
    @Size(max = 3)
    @Column(name = "tipo_identificacion")
    private String tipoIdentificacion;
    @Size(max = 13)
    @Column(name = "nit")
    private String nit;
    @Size(max = 20)
    @Column(name = "num_factura")
    private String numFactura;
    @Column(name = "fec_factura")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecFactura;
    @Column(name = "fec_inicio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecInicio;
    @Column(name = "fec_final")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecFinal;
    @Size(max = 6)
    @Column(name = "cod_eps")
    private String codEps;
    @Size(max = 30)
    @Column(name = "nom_administradora")
    private String nomAdministradora;
    @Size(max = 20)
    @Column(name = "contrato")
    private String contrato;
    @Size(max = 1)
    @Column(name = "plan_beneficios")
    private String planBeneficios;
    @Size(max = 10)
    @Column(name = "num_poliza")
    private String numPoliza;
    @Column(name = "val_copago")
    private Long valCopago;
    @Column(name = "val_comision")
    private Long valComision;
    @Column(name = "val_descuento")
    private Long valDescuento;
    @Column(name = "val_a_pagar")
    private Long valAPagar;
    @Size(max = 18)
    @Column(name = "archivo_control")
    private String archivoControl;
    @OneToMany(mappedBy = "idRipsFactura", fetch = FetchType.LAZY)
    private List<CmRipsProcedimientos> cmRipsProcedimientosList;
    @OneToMany(mappedBy = "idRipsFactura", fetch = FetchType.LAZY)
    private List<CmRipsUrgencias> cmRipsUrgenciasList;
    @JoinColumn(name = "id_cuenta_medica", referencedColumnName = "id_cuenta_medica")
    @ManyToOne(fetch = FetchType.LAZY)
    private CmCuentasMedicas idCuentaMedica;
    @OneToMany(mappedBy = "idRipsFactura", fetch = FetchType.LAZY)
    private List<CmRipsMedicamentos> cmRipsMedicamentosList;
    @OneToMany(mappedBy = "idRipsFactura", fetch = FetchType.LAZY)
    private List<CmRipsControl> cmRipsControlList;
    @OneToMany(mappedBy = "idRipsFactura", fetch = FetchType.LAZY)
    private List<CmRipsRecienNacidos> cmRipsRecienNacidosList;

    public CmRipsFacturas() {
    }

    public CmRipsFacturas(Integer idRipsFactura) {
        this.idRipsFactura = idRipsFactura;
    }

    public Integer getIdRipsFactura() {
        return idRipsFactura;
    }

    public void setIdRipsFactura(Integer idRipsFactura) {
        this.idRipsFactura = idRipsFactura;
    }

    public Integer getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(Integer idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    public String getCodHabilitacionIps() {
        return codHabilitacionIps;
    }

    public void setCodHabilitacionIps(String codHabilitacionIps) {
        this.codHabilitacionIps = codHabilitacionIps;
    }

    public String getCodHabilitacionSede() {
        return codHabilitacionSede;
    }

    public void setCodHabilitacionSede(String codHabilitacionSede) {
        this.codHabilitacionSede = codHabilitacionSede;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(String numFactura) {
        this.numFactura = numFactura;
    }

    public Date getFecFactura() {
        return fecFactura;
    }

    public void setFecFactura(Date fecFactura) {
        this.fecFactura = fecFactura;
    }

    public Date getFecInicio() {
        return fecInicio;
    }

    public void setFecInicio(Date fecInicio) {
        this.fecInicio = fecInicio;
    }

    public Date getFecFinal() {
        return fecFinal;
    }

    public void setFecFinal(Date fecFinal) {
        this.fecFinal = fecFinal;
    }

    public String getCodEps() {
        return codEps;
    }

    public void setCodEps(String codEps) {
        this.codEps = codEps;
    }

    public String getNomAdministradora() {
        return nomAdministradora;
    }

    public void setNomAdministradora(String nomAdministradora) {
        this.nomAdministradora = nomAdministradora;
    }

    public String getContrato() {
        return contrato;
    }

    public void setContrato(String contrato) {
        this.contrato = contrato;
    }

    public String getPlanBeneficios() {
        return planBeneficios;
    }

    public void setPlanBeneficios(String planBeneficios) {
        this.planBeneficios = planBeneficios;
    }

    public String getNumPoliza() {
        return numPoliza;
    }

    public void setNumPoliza(String numPoliza) {
        this.numPoliza = numPoliza;
    }

    public Long getValCopago() {
        return valCopago;
    }

    public void setValCopago(Long valCopago) {
        this.valCopago = valCopago;
    }

    public Long getValComision() {
        return valComision;
    }

    public void setValComision(Long valComision) {
        this.valComision = valComision;
    }

    public Long getValDescuento() {
        return valDescuento;
    }

    public void setValDescuento(Long valDescuento) {
        this.valDescuento = valDescuento;
    }

    public Long getValAPagar() {
        return valAPagar;
    }

    public void setValAPagar(Long valAPagar) {
        this.valAPagar = valAPagar;
    }

    public String getArchivoControl() {
        return archivoControl;
    }

    public void setArchivoControl(String archivoControl) {
        this.archivoControl = archivoControl;
    }

    @XmlTransient
    public List<CmRipsProcedimientos> getCmRipsProcedimientosList() {
        return cmRipsProcedimientosList;
    }

    public void setCmRipsProcedimientosList(List<CmRipsProcedimientos> cmRipsProcedimientosList) {
        this.cmRipsProcedimientosList = cmRipsProcedimientosList;
    }

    @XmlTransient
    public List<CmRipsUrgencias> getCmRipsUrgenciasList() {
        return cmRipsUrgenciasList;
    }

    public void setCmRipsUrgenciasList(List<CmRipsUrgencias> cmRipsUrgenciasList) {
        this.cmRipsUrgenciasList = cmRipsUrgenciasList;
    }

    public CmCuentasMedicas getIdCuentaMedica() {
        return idCuentaMedica;
    }

    public void setIdCuentaMedica(CmCuentasMedicas idCuentaMedica) {
        this.idCuentaMedica = idCuentaMedica;
    }

    @XmlTransient
    public List<CmRipsMedicamentos> getCmRipsMedicamentosList() {
        return cmRipsMedicamentosList;
    }

    public void setCmRipsMedicamentosList(List<CmRipsMedicamentos> cmRipsMedicamentosList) {
        this.cmRipsMedicamentosList = cmRipsMedicamentosList;
    }

    @XmlTransient
    public List<CmRipsControl> getCmRipsControlList() {
        return cmRipsControlList;
    }

    public void setCmRipsControlList(List<CmRipsControl> cmRipsControlList) {
        this.cmRipsControlList = cmRipsControlList;
    }

    @XmlTransient
    public List<CmRipsRecienNacidos> getCmRipsRecienNacidosList() {
        return cmRipsRecienNacidosList;
    }

    public void setCmRipsRecienNacidosList(List<CmRipsRecienNacidos> cmRipsRecienNacidosList) {
        this.cmRipsRecienNacidosList = cmRipsRecienNacidosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idRipsFactura != null ? idRipsFactura.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmRipsFacturas)) {
            return false;
        }
        CmRipsFacturas other = (CmRipsFacturas) object;
        if ((this.idRipsFactura == null && other.idRipsFactura != null) || (this.idRipsFactura != null && !this.idRipsFactura.equals(other.idRipsFactura))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmRipsFacturas[ idRipsFactura=" + idRipsFactura + " ]";
    }
    
}
