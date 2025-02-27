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
@Table(name = "cm_rips_urgencias")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmRipsUrgencias.findAll", query = "SELECT c FROM CmRipsUrgencias c"),
    @NamedQuery(name = "CmRipsUrgencias.findByIdRipsUrgencia", query = "SELECT c FROM CmRipsUrgencias c WHERE c.idRipsUrgencia = :idRipsUrgencia"),
    @NamedQuery(name = "CmRipsUrgencias.findByNumFactura", query = "SELECT c FROM CmRipsUrgencias c WHERE c.numFactura = :numFactura"),
    @NamedQuery(name = "CmRipsUrgencias.findByCodHabilitacionSede", query = "SELECT c FROM CmRipsUrgencias c WHERE c.codHabilitacionSede = :codHabilitacionSede"),
    @NamedQuery(name = "CmRipsUrgencias.findByIdTipoDocumento", query = "SELECT c FROM CmRipsUrgencias c WHERE c.idTipoDocumento = :idTipoDocumento"),
    @NamedQuery(name = "CmRipsUrgencias.findByCodTipoDocumento", query = "SELECT c FROM CmRipsUrgencias c WHERE c.codTipoDocumento = :codTipoDocumento"),
    @NamedQuery(name = "CmRipsUrgencias.findByDocumentoAfiliado", query = "SELECT c FROM CmRipsUrgencias c WHERE c.documentoAfiliado = :documentoAfiliado"),
    @NamedQuery(name = "CmRipsUrgencias.findByFecIngreso", query = "SELECT c FROM CmRipsUrgencias c WHERE c.fecIngreso = :fecIngreso"),
    @NamedQuery(name = "CmRipsUrgencias.findByHoraIngreso", query = "SELECT c FROM CmRipsUrgencias c WHERE c.horaIngreso = :horaIngreso"),
    @NamedQuery(name = "CmRipsUrgencias.findByAutorizacion", query = "SELECT c FROM CmRipsUrgencias c WHERE c.autorizacion = :autorizacion"),
    @NamedQuery(name = "CmRipsUrgencias.findByIdCausaExt", query = "SELECT c FROM CmRipsUrgencias c WHERE c.idCausaExt = :idCausaExt"),
    @NamedQuery(name = "CmRipsUrgencias.findByCodCausaExterna", query = "SELECT c FROM CmRipsUrgencias c WHERE c.codCausaExterna = :codCausaExterna"),
    @NamedQuery(name = "CmRipsUrgencias.findByIdDiagnosticoPpal", query = "SELECT c FROM CmRipsUrgencias c WHERE c.idDiagnosticoPpal = :idDiagnosticoPpal"),
    @NamedQuery(name = "CmRipsUrgencias.findByCodDiagnosticoPrincipal", query = "SELECT c FROM CmRipsUrgencias c WHERE c.codDiagnosticoPrincipal = :codDiagnosticoPrincipal"),
    @NamedQuery(name = "CmRipsUrgencias.findByIdDiagnosticoRel1", query = "SELECT c FROM CmRipsUrgencias c WHERE c.idDiagnosticoRel1 = :idDiagnosticoRel1"),
    @NamedQuery(name = "CmRipsUrgencias.findByCodDiagnosticoRelacionado1", query = "SELECT c FROM CmRipsUrgencias c WHERE c.codDiagnosticoRelacionado1 = :codDiagnosticoRelacionado1"),
    @NamedQuery(name = "CmRipsUrgencias.findByIdDiagnosticoRel2", query = "SELECT c FROM CmRipsUrgencias c WHERE c.idDiagnosticoRel2 = :idDiagnosticoRel2"),
    @NamedQuery(name = "CmRipsUrgencias.findByCodDiagnosticoRelacionado2", query = "SELECT c FROM CmRipsUrgencias c WHERE c.codDiagnosticoRelacionado2 = :codDiagnosticoRelacionado2"),
    @NamedQuery(name = "CmRipsUrgencias.findByIdDiagnosticoRel3", query = "SELECT c FROM CmRipsUrgencias c WHERE c.idDiagnosticoRel3 = :idDiagnosticoRel3"),
    @NamedQuery(name = "CmRipsUrgencias.findByCodDiagnosticoRelacionado3", query = "SELECT c FROM CmRipsUrgencias c WHERE c.codDiagnosticoRelacionado3 = :codDiagnosticoRelacionado3"),
    @NamedQuery(name = "CmRipsUrgencias.findByCodDestinoUsuario", query = "SELECT c FROM CmRipsUrgencias c WHERE c.codDestinoUsuario = :codDestinoUsuario"),
    @NamedQuery(name = "CmRipsUrgencias.findByCodEstadoSalida", query = "SELECT c FROM CmRipsUrgencias c WHERE c.codEstadoSalida = :codEstadoSalida"),
    @NamedQuery(name = "CmRipsUrgencias.findByCausaMuerte", query = "SELECT c FROM CmRipsUrgencias c WHERE c.causaMuerte = :causaMuerte"),
    @NamedQuery(name = "CmRipsUrgencias.findByFecSalida", query = "SELECT c FROM CmRipsUrgencias c WHERE c.fecSalida = :fecSalida"),
    @NamedQuery(name = "CmRipsUrgencias.findByHoraSalida", query = "SELECT c FROM CmRipsUrgencias c WHERE c.horaSalida = :horaSalida")})
public class CmRipsUrgencias implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_rips_urgencia")
    private Integer idRipsUrgencia;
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
    @Column(name = "fec_ingreso")
    @Temporal(TemporalType.DATE)
    private Date fecIngreso;
    @Size(max = 5)
    @Column(name = "hora_ingreso")
    private String horaIngreso;
    @Size(max = 20)
    @Column(name = "autorizacion")
    private String autorizacion;
    @Column(name = "id_causa_ext")
    private Integer idCausaExt;
    @Size(max = 2)
    @Column(name = "cod_causa_externa")
    private String codCausaExterna;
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
    @Column(name = "id_diagnostico_rel_3")
    private Integer idDiagnosticoRel3;
    @Size(max = 10)
    @Column(name = "cod_diagnostico_relacionado_3")
    private String codDiagnosticoRelacionado3;
    @Column(name = "cod_destino_usuario")
    private Integer codDestinoUsuario;
    @Column(name = "cod_estado_salida")
    private Character codEstadoSalida;
    @Size(max = 6)
    @Column(name = "causa_muerte")
    private String causaMuerte;
    @Column(name = "fec_salida")
    @Temporal(TemporalType.DATE)
    private Date fecSalida;
    @Size(max = 5)
    @Column(name = "hora_salida")
    private String horaSalida;
    @JoinColumn(name = "id_rips_factura", referencedColumnName = "id_rips_factura")
    @ManyToOne(fetch = FetchType.LAZY)
    private CmRipsFacturas idRipsFactura;
    @JoinColumn(name = "id_estado_salida", referencedColumnName = "id_estado_salida")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaEstadosSalida idEstadoSalida;
    @JoinColumn(name = "id_ips_sede", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSede;
    @JoinColumn(name = "id_destino_usuario", referencedColumnName = "id_destino_usuario")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaDestinosUsuario idDestinoUsuario;

    public CmRipsUrgencias() {
    }

    public CmRipsUrgencias(Integer idRipsUrgencia) {
        this.idRipsUrgencia = idRipsUrgencia;
    }

    public Integer getIdRipsUrgencia() {
        return idRipsUrgencia;
    }

    public void setIdRipsUrgencia(Integer idRipsUrgencia) {
        this.idRipsUrgencia = idRipsUrgencia;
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

    public Date getFecIngreso() {
        return fecIngreso;
    }

    public void setFecIngreso(Date fecIngreso) {
        this.fecIngreso = fecIngreso;
    }

    public String getHoraIngreso() {
        return horaIngreso;
    }

    public void setHoraIngreso(String horaIngreso) {
        this.horaIngreso = horaIngreso;
    }

    public String getAutorizacion() {
        return autorizacion;
    }

    public void setAutorizacion(String autorizacion) {
        this.autorizacion = autorizacion;
    }

    public Integer getIdCausaExt() {
        return idCausaExt;
    }

    public void setIdCausaExt(Integer idCausaExt) {
        this.idCausaExt = idCausaExt;
    }

    public String getCodCausaExterna() {
        return codCausaExterna;
    }

    public void setCodCausaExterna(String codCausaExterna) {
        this.codCausaExterna = codCausaExterna;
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

    public Integer getCodDestinoUsuario() {
        return codDestinoUsuario;
    }

    public void setCodDestinoUsuario(Integer codDestinoUsuario) {
        this.codDestinoUsuario = codDestinoUsuario;
    }

    public Character getCodEstadoSalida() {
        return codEstadoSalida;
    }

    public void setCodEstadoSalida(Character codEstadoSalida) {
        this.codEstadoSalida = codEstadoSalida;
    }

    public String getCausaMuerte() {
        return causaMuerte;
    }

    public void setCausaMuerte(String causaMuerte) {
        this.causaMuerte = causaMuerte;
    }

    public Date getFecSalida() {
        return fecSalida;
    }

    public void setFecSalida(Date fecSalida) {
        this.fecSalida = fecSalida;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public CmRipsFacturas getIdRipsFactura() {
        return idRipsFactura;
    }

    public void setIdRipsFactura(CmRipsFacturas idRipsFactura) {
        this.idRipsFactura = idRipsFactura;
    }

    public MaEstadosSalida getIdEstadoSalida() {
        return idEstadoSalida;
    }

    public void setIdEstadoSalida(MaEstadosSalida idEstadoSalida) {
        this.idEstadoSalida = idEstadoSalida;
    }

    public CoIpsSedes getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(CoIpsSedes idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    public MaDestinosUsuario getIdDestinoUsuario() {
        return idDestinoUsuario;
    }

    public void setIdDestinoUsuario(MaDestinosUsuario idDestinoUsuario) {
        this.idDestinoUsuario = idDestinoUsuario;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idRipsUrgencia != null ? idRipsUrgencia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmRipsUrgencias)) {
            return false;
        }
        CmRipsUrgencias other = (CmRipsUrgencias) object;
        if ((this.idRipsUrgencia == null && other.idRipsUrgencia != null) || (this.idRipsUrgencia != null && !this.idRipsUrgencia.equals(other.idRipsUrgencia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmRipsUrgencias[ idRipsUrgencia=" + idRipsUrgencia + " ]";
    }
    
}
