/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "cm_rips_medicamentos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmRipsMedicamentos.findAll", query = "SELECT c FROM CmRipsMedicamentos c"),
    @NamedQuery(name = "CmRipsMedicamentos.findByIdRipsMedicamentos", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.idRipsMedicamentos = :idRipsMedicamentos"),
    @NamedQuery(name = "CmRipsMedicamentos.findByNumFactura", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.numFactura = :numFactura"),
    @NamedQuery(name = "CmRipsMedicamentos.findByCodHabilitacionSede", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.codHabilitacionSede = :codHabilitacionSede"),
    @NamedQuery(name = "CmRipsMedicamentos.findByIdTipoDocumento", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.idTipoDocumento = :idTipoDocumento"),
    @NamedQuery(name = "CmRipsMedicamentos.findByCodTipoDocumento", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.codTipoDocumento = :codTipoDocumento"),
    @NamedQuery(name = "CmRipsMedicamentos.findByDocumentoAfiliado", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.documentoAfiliado = :documentoAfiliado"),
    @NamedQuery(name = "CmRipsMedicamentos.findByAutorizacion", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.autorizacion = :autorizacion"),
    @NamedQuery(name = "CmRipsMedicamentos.findByCodMedicamento", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.codMedicamento = :codMedicamento"),
    @NamedQuery(name = "CmRipsMedicamentos.findByTipoMedicamento", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.tipoMedicamento = :tipoMedicamento"),
    @NamedQuery(name = "CmRipsMedicamentos.findByNombreGenerico", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.nombreGenerico = :nombreGenerico"),
    @NamedQuery(name = "CmRipsMedicamentos.findByFormaFarmaceutica", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.formaFarmaceutica = :formaFarmaceutica"),
    @NamedQuery(name = "CmRipsMedicamentos.findByConcentracion", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.concentracion = :concentracion"),
    @NamedQuery(name = "CmRipsMedicamentos.findByUnidadMedida", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.unidadMedida = :unidadMedida"),
    @NamedQuery(name = "CmRipsMedicamentos.findByNumUnidades", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.numUnidades = :numUnidades"),
    @NamedQuery(name = "CmRipsMedicamentos.findByValorUnitario", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.valorUnitario = :valorUnitario"),
    @NamedQuery(name = "CmRipsMedicamentos.findByValorAPagar", query = "SELECT c FROM CmRipsMedicamentos c WHERE c.valorAPagar = :valorAPagar")})
public class CmRipsMedicamentos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_rips_medicamentos")
    private Integer idRipsMedicamentos;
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
    @Size(max = 20)
    @Column(name = "autorizacion")
    private String autorizacion;
    @Size(max = 50)
    @Column(name = "cod_medicamento")
    private String codMedicamento;
    @Column(name = "tipo_medicamento")
    private Character tipoMedicamento;
    @Size(max = 50)
    @Column(name = "nombre_generico")
    private String nombreGenerico;
    @Size(max = 20)
    @Column(name = "forma_farmaceutica")
    private String formaFarmaceutica;
    @Size(max = 20)
    @Column(name = "concentracion")
    private String concentracion;
    @Size(max = 20)
    @Column(name = "unidad_medida")
    private String unidadMedida;
    @Column(name = "num_unidades")
    private Integer numUnidades;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "valor_unitario")
    private BigDecimal valorUnitario;
    @Column(name = "valor_a_pagar")
    private BigDecimal valorAPagar;
    @JoinColumn(name = "id_rips_factura", referencedColumnName = "id_rips_factura")
    @ManyToOne(fetch = FetchType.LAZY)
    private CmRipsFacturas idRipsFactura;
    @JoinColumn(name = "id_ips_sede", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSede;

    public CmRipsMedicamentos() {
    }

    public CmRipsMedicamentos(Integer idRipsMedicamentos) {
        this.idRipsMedicamentos = idRipsMedicamentos;
    }

    public CmRipsMedicamentos(Integer idRipsMedicamentos, String numFactura, String codHabilitacionSede, String codTipoDocumento, String documentoAfiliado) {
        this.idRipsMedicamentos = idRipsMedicamentos;
        this.numFactura = numFactura;
        this.codHabilitacionSede = codHabilitacionSede;
        this.codTipoDocumento = codTipoDocumento;
        this.documentoAfiliado = documentoAfiliado;
    }

    public Integer getIdRipsMedicamentos() {
        return idRipsMedicamentos;
    }

    public void setIdRipsMedicamentos(Integer idRipsMedicamentos) {
        this.idRipsMedicamentos = idRipsMedicamentos;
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

    public String getAutorizacion() {
        return autorizacion;
    }

    public void setAutorizacion(String autorizacion) {
        this.autorizacion = autorizacion;
    }

    public String getCodMedicamento() {
        return codMedicamento;
    }

    public void setCodMedicamento(String codMedicamento) {
        this.codMedicamento = codMedicamento;
    }

    public Character getTipoMedicamento() {
        return tipoMedicamento;
    }

    public void setTipoMedicamento(Character tipoMedicamento) {
        this.tipoMedicamento = tipoMedicamento;
    }

    public String getNombreGenerico() {
        return nombreGenerico;
    }

    public void setNombreGenerico(String nombreGenerico) {
        this.nombreGenerico = nombreGenerico;
    }

    public String getFormaFarmaceutica() {
        return formaFarmaceutica;
    }

    public void setFormaFarmaceutica(String formaFarmaceutica) {
        this.formaFarmaceutica = formaFarmaceutica;
    }

    public String getConcentracion() {
        return concentracion;
    }

    public void setConcentracion(String concentracion) {
        this.concentracion = concentracion;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public Integer getNumUnidades() {
        return numUnidades;
    }

    public void setNumUnidades(Integer numUnidades) {
        this.numUnidades = numUnidades;
    }

    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(BigDecimal valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public BigDecimal getValorAPagar() {
        return valorAPagar;
    }

    public void setValorAPagar(BigDecimal valorAPagar) {
        this.valorAPagar = valorAPagar;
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
        hash += (idRipsMedicamentos != null ? idRipsMedicamentos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmRipsMedicamentos)) {
            return false;
        }
        CmRipsMedicamentos other = (CmRipsMedicamentos) object;
        if ((this.idRipsMedicamentos == null && other.idRipsMedicamentos != null) || (this.idRipsMedicamentos != null && !this.idRipsMedicamentos.equals(other.idRipsMedicamentos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmRipsMedicamentos[ idRipsMedicamentos=" + idRipsMedicamentos + " ]";
    }
    
}
