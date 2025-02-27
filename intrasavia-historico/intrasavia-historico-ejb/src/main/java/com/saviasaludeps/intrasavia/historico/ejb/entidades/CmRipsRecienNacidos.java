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
@Table(name = "cm_rips_recien_nacidos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmRipsRecienNacidos.findAll", query = "SELECT c FROM CmRipsRecienNacidos c"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByIdRipsRecienNacido", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.idRipsRecienNacido = :idRipsRecienNacido"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByNumFactura", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.numFactura = :numFactura"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByCodHabilitacionSede", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.codHabilitacionSede = :codHabilitacionSede"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByIdTipoDocumento", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.idTipoDocumento = :idTipoDocumento"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByCodTipoDocumento", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.codTipoDocumento = :codTipoDocumento"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByDocumentoAfiliado", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.documentoAfiliado = :documentoAfiliado"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByFecNacimiento", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.fecNacimiento = :fecNacimiento"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByHoraNacimiento", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.horaNacimiento = :horaNacimiento"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByEdadGestacion", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.edadGestacion = :edadGestacion"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByCodControlPrenatal", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.codControlPrenatal = :codControlPrenatal"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByCodGenero", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.codGenero = :codGenero"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByPeso", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.peso = :peso"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByIdDiagnostico", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.idDiagnostico = :idDiagnostico"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByCodDiagnostico", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.codDiagnostico = :codDiagnostico"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByCausaMuerte", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.causaMuerte = :causaMuerte"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByFecMuerte", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.fecMuerte = :fecMuerte"),
    @NamedQuery(name = "CmRipsRecienNacidos.findByHoraMuerte", query = "SELECT c FROM CmRipsRecienNacidos c WHERE c.horaMuerte = :horaMuerte")})
public class CmRipsRecienNacidos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_rips_recien_nacido")
    private Integer idRipsRecienNacido;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "num_factura")
    private String numFactura;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 13)
    @Column(name = "cod_habilitacion_sede")
    private String codHabilitacionSede;
    @Column(name = "id_tipo_documento")
    private Integer idTipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 3)
    @Column(name = "cod_tipo_documento")
    private String codTipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "documento_afiliado")
    private String documentoAfiliado;
    @Column(name = "fec_nacimiento")
    @Temporal(TemporalType.DATE)
    private Date fecNacimiento;
    @Size(max = 5)
    @Column(name = "hora_nacimiento")
    private String horaNacimiento;
    @Column(name = "edad_gestacion")
    private Integer edadGestacion;
    @Size(max = 2)
    @Column(name = "cod_control_prenatal")
    private String codControlPrenatal;
    @Size(max = 1)
    @Column(name = "cod_genero")
    private String codGenero;
    @Column(name = "peso")
    private Integer peso;
    @Column(name = "id_diagnostico")
    private Integer idDiagnostico;
    @Size(max = 10)
    @Column(name = "cod_diagnostico")
    private String codDiagnostico;
    @Size(max = 10)
    @Column(name = "causa_muerte")
    private String causaMuerte;
    @Column(name = "fec_muerte")
    @Temporal(TemporalType.DATE)
    private Date fecMuerte;
    @Column(name = "hora_muerte")
    @Temporal(TemporalType.TIME)
    private Date horaMuerte;
    @JoinColumn(name = "id_rips_factura", referencedColumnName = "id_rips_factura")
    @ManyToOne(fetch = FetchType.LAZY)
    private CmRipsFacturas idRipsFactura;
    @JoinColumn(name = "id_ips_sede", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSede;

    public CmRipsRecienNacidos() {
    }

    public CmRipsRecienNacidos(Integer idRipsRecienNacido) {
        this.idRipsRecienNacido = idRipsRecienNacido;
    }

    public CmRipsRecienNacidos(Integer idRipsRecienNacido, String numFactura, String codHabilitacionSede, String codTipoDocumento, String documentoAfiliado) {
        this.idRipsRecienNacido = idRipsRecienNacido;
        this.numFactura = numFactura;
        this.codHabilitacionSede = codHabilitacionSede;
        this.codTipoDocumento = codTipoDocumento;
        this.documentoAfiliado = documentoAfiliado;
    }

    public Integer getIdRipsRecienNacido() {
        return idRipsRecienNacido;
    }

    public void setIdRipsRecienNacido(Integer idRipsRecienNacido) {
        this.idRipsRecienNacido = idRipsRecienNacido;
    }

    public String getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(String numFactura) {
        this.numFactura = numFactura;
    }

    public String getCodHabilitacionSede() {
        return codHabilitacionSede;
    }

    public void setCodHabilitacionSede(String codHabilitacionSede) {
        this.codHabilitacionSede = codHabilitacionSede;
    }

    public Integer getIdTipoDocumento() {
        return idTipoDocumento;
    }

    public void setIdTipoDocumento(Integer idTipoDocumento) {
        this.idTipoDocumento = idTipoDocumento;
    }

    public String getCodTipoDocumento() {
        return codTipoDocumento;
    }

    public void setCodTipoDocumento(String codTipoDocumento) {
        this.codTipoDocumento = codTipoDocumento;
    }

    public String getDocumentoAfiliado() {
        return documentoAfiliado;
    }

    public void setDocumentoAfiliado(String documentoAfiliado) {
        this.documentoAfiliado = documentoAfiliado;
    }

    public Date getFecNacimiento() {
        return fecNacimiento;
    }

    public void setFecNacimiento(Date fecNacimiento) {
        this.fecNacimiento = fecNacimiento;
    }

    public String getHoraNacimiento() {
        return horaNacimiento;
    }

    public void setHoraNacimiento(String horaNacimiento) {
        this.horaNacimiento = horaNacimiento;
    }

    public Integer getEdadGestacion() {
        return edadGestacion;
    }

    public void setEdadGestacion(Integer edadGestacion) {
        this.edadGestacion = edadGestacion;
    }

    public String getCodControlPrenatal() {
        return codControlPrenatal;
    }

    public void setCodControlPrenatal(String codControlPrenatal) {
        this.codControlPrenatal = codControlPrenatal;
    }

    public String getCodGenero() {
        return codGenero;
    }

    public void setCodGenero(String codGenero) {
        this.codGenero = codGenero;
    }

    public Integer getPeso() {
        return peso;
    }

    public void setPeso(Integer peso) {
        this.peso = peso;
    }

    public Integer getIdDiagnostico() {
        return idDiagnostico;
    }

    public void setIdDiagnostico(Integer idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
    }

    public String getCodDiagnostico() {
        return codDiagnostico;
    }

    public void setCodDiagnostico(String codDiagnostico) {
        this.codDiagnostico = codDiagnostico;
    }

    public String getCausaMuerte() {
        return causaMuerte;
    }

    public void setCausaMuerte(String causaMuerte) {
        this.causaMuerte = causaMuerte;
    }

    public Date getFecMuerte() {
        return fecMuerte;
    }

    public void setFecMuerte(Date fecMuerte) {
        this.fecMuerte = fecMuerte;
    }

    public Date getHoraMuerte() {
        return horaMuerte;
    }

    public void setHoraMuerte(Date horaMuerte) {
        this.horaMuerte = horaMuerte;
    }

    public CmRipsFacturas getIdRipsFactura() {
        return idRipsFactura;
    }

    public void setIdRipsFactura(CmRipsFacturas idRipsFactura) {
        this.idRipsFactura = idRipsFactura;
    }

    public CoIpsSedes getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(CoIpsSedes idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idRipsRecienNacido != null ? idRipsRecienNacido.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmRipsRecienNacidos)) {
            return false;
        }
        CmRipsRecienNacidos other = (CmRipsRecienNacidos) object;
        if ((this.idRipsRecienNacido == null && other.idRipsRecienNacido != null) || (this.idRipsRecienNacido != null && !this.idRipsRecienNacido.equals(other.idRipsRecienNacido))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmRipsRecienNacidos[ idRipsRecienNacido=" + idRipsRecienNacido + " ]";
    }
    
}
