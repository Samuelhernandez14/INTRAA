/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "cm_rips_procedimientos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmRipsProcedimientos.findAll", query = "SELECT c FROM CmRipsProcedimientos c"),
    @NamedQuery(name = "CmRipsProcedimientos.findByIdRipsProcedimiento", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.idRipsProcedimiento = :idRipsProcedimiento"),
    @NamedQuery(name = "CmRipsProcedimientos.findByNumFactura", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.numFactura = :numFactura"),
    @NamedQuery(name = "CmRipsProcedimientos.findByCodHabilitacionSede", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.codHabilitacionSede = :codHabilitacionSede"),
    @NamedQuery(name = "CmRipsProcedimientos.findByIdTipoDocumento", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.idTipoDocumento = :idTipoDocumento"),
    @NamedQuery(name = "CmRipsProcedimientos.findByCodTipoDocumento", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.codTipoDocumento = :codTipoDocumento"),
    @NamedQuery(name = "CmRipsProcedimientos.findByDocumentoAfiliado", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.documentoAfiliado = :documentoAfiliado"),
    @NamedQuery(name = "CmRipsProcedimientos.findByFecProcedimiento", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.fecProcedimiento = :fecProcedimiento"),
    @NamedQuery(name = "CmRipsProcedimientos.findByAutorizacion", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.autorizacion = :autorizacion"),
    @NamedQuery(name = "CmRipsProcedimientos.findByCodServicio", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.codServicio = :codServicio"),
    @NamedQuery(name = "CmRipsProcedimientos.findByIdAmbitoAtencion", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.idAmbitoAtencion = :idAmbitoAtencion"),
    @NamedQuery(name = "CmRipsProcedimientos.findByCodAmbitoAtencion", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.codAmbitoAtencion = :codAmbitoAtencion"),
    @NamedQuery(name = "CmRipsProcedimientos.findByIdFinalidadProcedimiento", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.idFinalidadProcedimiento = :idFinalidadProcedimiento"),
    @NamedQuery(name = "CmRipsProcedimientos.findByCodFinalidadProcedimiento", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.codFinalidadProcedimiento = :codFinalidadProcedimiento"),
    @NamedQuery(name = "CmRipsProcedimientos.findByPersonal", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.personal = :personal"),
    @NamedQuery(name = "CmRipsProcedimientos.findByIdDiagnosticoPpal", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.idDiagnosticoPpal = :idDiagnosticoPpal"),
    @NamedQuery(name = "CmRipsProcedimientos.findByCodDiagnosticoPrincipal", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.codDiagnosticoPrincipal = :codDiagnosticoPrincipal"),
    @NamedQuery(name = "CmRipsProcedimientos.findByIdDiagnosticoRel1", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.idDiagnosticoRel1 = :idDiagnosticoRel1"),
    @NamedQuery(name = "CmRipsProcedimientos.findByCodDiagnosticoRelacionado1", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.codDiagnosticoRelacionado1 = :codDiagnosticoRelacionado1"),
    @NamedQuery(name = "CmRipsProcedimientos.findByIdDiagnosticoRel2", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.idDiagnosticoRel2 = :idDiagnosticoRel2"),
    @NamedQuery(name = "CmRipsProcedimientos.findByCodDiagnosticoRelacionado2", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.codDiagnosticoRelacionado2 = :codDiagnosticoRelacionado2"),
    @NamedQuery(name = "CmRipsProcedimientos.findByFormaActo", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.formaActo = :formaActo"),
    @NamedQuery(name = "CmRipsProcedimientos.findByValorAPagar", query = "SELECT c FROM CmRipsProcedimientos c WHERE c.valorAPagar = :valorAPagar")})
public class CmRipsProcedimientos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_rips_procedimiento")
    private Integer idRipsProcedimiento;
    @Size(max = 20)
    @Column(name = "num_factura")
    private String numFactura;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_sede")
    private String codHabilitacionSede;
    @Column(name = "id_tipo_documento")
    private Integer idTipoDocumento;
    @Size(max = 3)
    @Column(name = "cod_tipo_documento")
    private String codTipoDocumento;
    @Size(max = 20)
    @Column(name = "documento_afiliado")
    private String documentoAfiliado;
    @Column(name = "fec_procedimiento")
    @Temporal(TemporalType.DATE)
    private Date fecProcedimiento;
    @Size(max = 20)
    @Column(name = "autorizacion")
    private String autorizacion;
    @Size(max = 50)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Column(name = "id_ambito_atencion")
    private Integer idAmbitoAtencion;
    @Column(name = "cod_ambito_atencion")
    private Integer codAmbitoAtencion;
    @Column(name = "id_finalidad_procedimiento")
    private Integer idFinalidadProcedimiento;
    @Column(name = "cod_finalidad_procedimiento")
    private Integer codFinalidadProcedimiento;
    @Column(name = "personal")
    private Character personal;
    @Column(name = "id_diagnostico_ppal")
    private Integer idDiagnosticoPpal;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_principal")
    private String codDiagnosticoPrincipal;
    @Column(name = "id_diagnostico_rel_1")
    private Integer idDiagnosticoRel1;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_relacionado_1")
    private String codDiagnosticoRelacionado1;
    @Column(name = "id_diagnostico_rel_2")
    private Integer idDiagnosticoRel2;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_relacionado_2")
    private String codDiagnosticoRelacionado2;
    @Column(name = "forma_acto")
    private Character formaActo;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "valor_a_pagar")
    private BigDecimal valorAPagar;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServicios idServicio;
    @JoinColumn(name = "id_rips_factura", referencedColumnName = "id_rips_factura")
    @ManyToOne(fetch = FetchType.LAZY)
    private CmRipsFacturas idRipsFactura;
    @JoinColumn(name = "id_ips_sede", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSede;

    public CmRipsProcedimientos() {
    }

    public CmRipsProcedimientos(Integer idRipsProcedimiento) {
        this.idRipsProcedimiento = idRipsProcedimiento;
    }

    public Integer getIdRipsProcedimiento() {
        return idRipsProcedimiento;
    }

    public void setIdRipsProcedimiento(Integer idRipsProcedimiento) {
        this.idRipsProcedimiento = idRipsProcedimiento;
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

    public Date getFecProcedimiento() {
        return fecProcedimiento;
    }

    public void setFecProcedimiento(Date fecProcedimiento) {
        this.fecProcedimiento = fecProcedimiento;
    }

    public String getAutorizacion() {
        return autorizacion;
    }

    public void setAutorizacion(String autorizacion) {
        this.autorizacion = autorizacion;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public Integer getIdAmbitoAtencion() {
        return idAmbitoAtencion;
    }

    public void setIdAmbitoAtencion(Integer idAmbitoAtencion) {
        this.idAmbitoAtencion = idAmbitoAtencion;
    }

    public Integer getCodAmbitoAtencion() {
        return codAmbitoAtencion;
    }

    public void setCodAmbitoAtencion(Integer codAmbitoAtencion) {
        this.codAmbitoAtencion = codAmbitoAtencion;
    }

    public Integer getIdFinalidadProcedimiento() {
        return idFinalidadProcedimiento;
    }

    public void setIdFinalidadProcedimiento(Integer idFinalidadProcedimiento) {
        this.idFinalidadProcedimiento = idFinalidadProcedimiento;
    }

    public Integer getCodFinalidadProcedimiento() {
        return codFinalidadProcedimiento;
    }

    public void setCodFinalidadProcedimiento(Integer codFinalidadProcedimiento) {
        this.codFinalidadProcedimiento = codFinalidadProcedimiento;
    }

    public Character getPersonal() {
        return personal;
    }

    public void setPersonal(Character personal) {
        this.personal = personal;
    }

    public Integer getIdDiagnosticoPpal() {
        return idDiagnosticoPpal;
    }

    public void setIdDiagnosticoPpal(Integer idDiagnosticoPpal) {
        this.idDiagnosticoPpal = idDiagnosticoPpal;
    }

    public String getCodDiagnosticoPrincipal() {
        return codDiagnosticoPrincipal;
    }

    public void setCodDiagnosticoPrincipal(String codDiagnosticoPrincipal) {
        this.codDiagnosticoPrincipal = codDiagnosticoPrincipal;
    }

    public Integer getIdDiagnosticoRel1() {
        return idDiagnosticoRel1;
    }

    public void setIdDiagnosticoRel1(Integer idDiagnosticoRel1) {
        this.idDiagnosticoRel1 = idDiagnosticoRel1;
    }

    public String getCodDiagnosticoRelacionado1() {
        return codDiagnosticoRelacionado1;
    }

    public void setCodDiagnosticoRelacionado1(String codDiagnosticoRelacionado1) {
        this.codDiagnosticoRelacionado1 = codDiagnosticoRelacionado1;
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

    public Character getFormaActo() {
        return formaActo;
    }

    public void setFormaActo(Character formaActo) {
        this.formaActo = formaActo;
    }

    public BigDecimal getValorAPagar() {
        return valorAPagar;
    }

    public void setValorAPagar(BigDecimal valorAPagar) {
        this.valorAPagar = valorAPagar;
    }

    public MaServicios getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(MaServicios idServicio) {
        this.idServicio = idServicio;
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
        hash += (idRipsProcedimiento != null ? idRipsProcedimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmRipsProcedimientos)) {
            return false;
        }
        CmRipsProcedimientos other = (CmRipsProcedimientos) object;
        if ((this.idRipsProcedimiento == null && other.idRipsProcedimiento != null) || (this.idRipsProcedimiento != null && !this.idRipsProcedimiento.equals(other.idRipsProcedimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmRipsProcedimientos[ idRipsProcedimiento=" + idRipsProcedimiento + " ]";
    }
    
}
