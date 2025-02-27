/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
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
@Table(name = "co_contratos_ips")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CoContratosIps.findAll", query = "SELECT c FROM CoContratosIps c"),
    @NamedQuery(name = "CoContratosIps.findByIdContratoIps", query = "SELECT c FROM CoContratosIps c WHERE c.idContratoIps = :idContratoIps"),
    @NamedQuery(name = "CoContratosIps.findByNumContrato", query = "SELECT c FROM CoContratosIps c WHERE c.numContrato = :numContrato"),
    @NamedQuery(name = "CoContratosIps.findByRegional", query = "SELECT c FROM CoContratosIps c WHERE c.regional = :regional"),
    @NamedQuery(name = "CoContratosIps.findByCodEps", query = "SELECT c FROM CoContratosIps c WHERE c.codEps = :codEps"),
    @NamedQuery(name = "CoContratosIps.findByRegimen", query = "SELECT c FROM CoContratosIps c WHERE c.regimen = :regimen"),
    @NamedQuery(name = "CoContratosIps.findByCodHabilitacion", query = "SELECT c FROM CoContratosIps c WHERE c.codHabilitacion = :codHabilitacion"),
    @NamedQuery(name = "CoContratosIps.findByComplejidad", query = "SELECT c FROM CoContratosIps c WHERE c.complejidad = :complejidad"),
    @NamedQuery(name = "CoContratosIps.findByIpsPrimaria", query = "SELECT c FROM CoContratosIps c WHERE c.ipsPrimaria = :ipsPrimaria"),
    @NamedQuery(name = "CoContratosIps.findByAplicaAuditoriaConcurrente", query = "SELECT c FROM CoContratosIps c WHERE c.aplicaAuditoriaConcurrente = :aplicaAuditoriaConcurrente"),
    @NamedQuery(name = "CoContratosIps.findByRecaudoCopago", query = "SELECT c FROM CoContratosIps c WHERE c.recaudoCopago = :recaudoCopago"),
    @NamedQuery(name = "CoContratosIps.findByValEjecutado", query = "SELECT c FROM CoContratosIps c WHERE c.valEjecutado = :valEjecutado"),
    @NamedQuery(name = "CoContratosIps.findByValAutorizado", query = "SELECT c FROM CoContratosIps c WHERE c.valAutorizado = :valAutorizado"),
    @NamedQuery(name = "CoContratosIps.findByDiasLimitePago", query = "SELECT c FROM CoContratosIps c WHERE c.diasLimitePago = :diasLimitePago"),
    @NamedQuery(name = "CoContratosIps.findByTipoAutorizacion", query = "SELECT c FROM CoContratosIps c WHERE c.tipoAutorizacion = :tipoAutorizacion"),
    @NamedQuery(name = "CoContratosIps.findByEstadoContrato", query = "SELECT c FROM CoContratosIps c WHERE c.estadoContrato = :estadoContrato"),
    @NamedQuery(name = "CoContratosIps.findByContratoLegalizado", query = "SELECT c FROM CoContratosIps c WHERE c.contratoLegalizado = :contratoLegalizado"),
    @NamedQuery(name = "CoContratosIps.findByDescuentoCopagoFactura", query = "SELECT c FROM CoContratosIps c WHERE c.descuentoCopagoFactura = :descuentoCopagoFactura"),
    @NamedQuery(name = "CoContratosIps.findByClaseContrato", query = "SELECT c FROM CoContratosIps c WHERE c.claseContrato = :claseContrato"),
    @NamedQuery(name = "CoContratosIps.findByMecanismoVerificacion", query = "SELECT c FROM CoContratosIps c WHERE c.mecanismoVerificacion = :mecanismoVerificacion"),
    @NamedQuery(name = "CoContratosIps.findByEstadoCaratulaContrato", query = "SELECT c FROM CoContratosIps c WHERE c.estadoCaratulaContrato = :estadoCaratulaContrato"),
    @NamedQuery(name = "CoContratosIps.findByTipoMinuta", query = "SELECT c FROM CoContratosIps c WHERE c.tipoMinuta = :tipoMinuta"),
    @NamedQuery(name = "CoContratosIps.findByNivelAtencioninred", query = "SELECT c FROM CoContratosIps c WHERE c.nivelAtencioninred = :nivelAtencioninred"),
    @NamedQuery(name = "CoContratosIps.findByNivelComplejidadContrato", query = "SELECT c FROM CoContratosIps c WHERE c.nivelComplejidadContrato = :nivelComplejidadContrato"),
    @NamedQuery(name = "CoContratosIps.findByAplicaPortabilidad", query = "SELECT c FROM CoContratosIps c WHERE c.aplicaPortabilidad = :aplicaPortabilidad"),
    @NamedQuery(name = "CoContratosIps.findByModeloContratado", query = "SELECT c FROM CoContratosIps c WHERE c.modeloContratado = :modeloContratado"),
    @NamedQuery(name = "CoContratosIps.findByNit", query = "SELECT c FROM CoContratosIps c WHERE c.nit = :nit"),
    @NamedQuery(name = "CoContratosIps.findByDigitoVerificacion", query = "SELECT c FROM CoContratosIps c WHERE c.digitoVerificacion = :digitoVerificacion"),
    @NamedQuery(name = "CoContratosIps.findByRazonSocial", query = "SELECT c FROM CoContratosIps c WHERE c.razonSocial = :razonSocial"),
    @NamedQuery(name = "CoContratosIps.findBySedeContratada", query = "SELECT c FROM CoContratosIps c WHERE c.sedeContratada = :sedeContratada"),
    @NamedQuery(name = "CoContratosIps.findByDireccionSede", query = "SELECT c FROM CoContratosIps c WHERE c.direccionSede = :direccionSede"),
    @NamedQuery(name = "CoContratosIps.findByTelefonoSede", query = "SELECT c FROM CoContratosIps c WHERE c.telefonoSede = :telefonoSede"),
    @NamedQuery(name = "CoContratosIps.findByFaxSede", query = "SELECT c FROM CoContratosIps c WHERE c.faxSede = :faxSede"),
    @NamedQuery(name = "CoContratosIps.findByDireccionIps", query = "SELECT c FROM CoContratosIps c WHERE c.direccionIps = :direccionIps"),
    @NamedQuery(name = "CoContratosIps.findByTelefonoIps", query = "SELECT c FROM CoContratosIps c WHERE c.telefonoIps = :telefonoIps"),
    @NamedQuery(name = "CoContratosIps.findByFaxIps", query = "SELECT c FROM CoContratosIps c WHERE c.faxIps = :faxIps"),
    @NamedQuery(name = "CoContratosIps.findByContacto", query = "SELECT c FROM CoContratosIps c WHERE c.contacto = :contacto"),
    @NamedQuery(name = "CoContratosIps.findByEmail", query = "SELECT c FROM CoContratosIps c WHERE c.email = :email"),
    @NamedQuery(name = "CoContratosIps.findByTipoIdentificacion", query = "SELECT c FROM CoContratosIps c WHERE c.tipoIdentificacion = :tipoIdentificacion"),
    @NamedQuery(name = "CoContratosIps.findByNumeroAdicion", query = "SELECT c FROM CoContratosIps c WHERE c.numeroAdicion = :numeroAdicion"),
    @NamedQuery(name = "CoContratosIps.findByFecInicio", query = "SELECT c FROM CoContratosIps c WHERE c.fecInicio = :fecInicio"),
    @NamedQuery(name = "CoContratosIps.findByFecFinal", query = "SELECT c FROM CoContratosIps c WHERE c.fecFinal = :fecFinal"),
    @NamedQuery(name = "CoContratosIps.findByNumAfiliados", query = "SELECT c FROM CoContratosIps c WHERE c.numAfiliados = :numAfiliados"),
    @NamedQuery(name = "CoContratosIps.findByMonto", query = "SELECT c FROM CoContratosIps c WHERE c.monto = :monto"),
    @NamedQuery(name = "CoContratosIps.findByCuantia", query = "SELECT c FROM CoContratosIps c WHERE c.cuantia = :cuantia"),
    @NamedQuery(name = "CoContratosIps.findByRegistroPresupuestal", query = "SELECT c FROM CoContratosIps c WHERE c.registroPresupuestal = :registroPresupuestal"),
    @NamedQuery(name = "CoContratosIps.findByCertPresupuestal", query = "SELECT c FROM CoContratosIps c WHERE c.certPresupuestal = :certPresupuestal"),
    @NamedQuery(name = "CoContratosIps.findBySupervisor", query = "SELECT c FROM CoContratosIps c WHERE c.supervisor = :supervisor"),
    @NamedQuery(name = "CoContratosIps.findByObservacion", query = "SELECT c FROM CoContratosIps c WHERE c.observacion = :observacion"),
    @NamedQuery(name = "CoContratosIps.findByCuentaIps", query = "SELECT c FROM CoContratosIps c WHERE c.cuentaIps = :cuentaIps"),
    @NamedQuery(name = "CoContratosIps.findByEntidadFinanciera", query = "SELECT c FROM CoContratosIps c WHERE c.entidadFinanciera = :entidadFinanciera"),
    @NamedQuery(name = "CoContratosIps.findByNumeroCta", query = "SELECT c FROM CoContratosIps c WHERE c.numeroCta = :numeroCta"),
    @NamedQuery(name = "CoContratosIps.findByCuentaEps", query = "SELECT c FROM CoContratosIps c WHERE c.cuentaEps = :cuentaEps"),
    @NamedQuery(name = "CoContratosIps.findByEntidadFinancieraEps", query = "SELECT c FROM CoContratosIps c WHERE c.entidadFinancieraEps = :entidadFinancieraEps"),
    @NamedQuery(name = "CoContratosIps.findByNumCtaEps", query = "SELECT c FROM CoContratosIps c WHERE c.numCtaEps = :numCtaEps"),
    @NamedQuery(name = "CoContratosIps.findByRepreLegalAdmin", query = "SELECT c FROM CoContratosIps c WHERE c.repreLegalAdmin = :repreLegalAdmin"),
    @NamedQuery(name = "CoContratosIps.findByTipoDocRepreLegalAdmin", query = "SELECT c FROM CoContratosIps c WHERE c.tipoDocRepreLegalAdmin = :tipoDocRepreLegalAdmin"),
    @NamedQuery(name = "CoContratosIps.findByNumDocRepreLegalAdmin", query = "SELECT c FROM CoContratosIps c WHERE c.numDocRepreLegalAdmin = :numDocRepreLegalAdmin"),
    @NamedQuery(name = "CoContratosIps.findByRepreLegalIps", query = "SELECT c FROM CoContratosIps c WHERE c.repreLegalIps = :repreLegalIps"),
    @NamedQuery(name = "CoContratosIps.findByTipoDocRepreLegalIps", query = "SELECT c FROM CoContratosIps c WHERE c.tipoDocRepreLegalIps = :tipoDocRepreLegalIps"),
    @NamedQuery(name = "CoContratosIps.findByNumDocRepreLegalIps", query = "SELECT c FROM CoContratosIps c WHERE c.numDocRepreLegalIps = :numDocRepreLegalIps"),
    @NamedQuery(name = "CoContratosIps.findByCargoRepreLegalEps", query = "SELECT c FROM CoContratosIps c WHERE c.cargoRepreLegalEps = :cargoRepreLegalEps"),
    @NamedQuery(name = "CoContratosIps.findByEmailResponsableEps", query = "SELECT c FROM CoContratosIps c WHERE c.emailResponsableEps = :emailResponsableEps"),
    @NamedQuery(name = "CoContratosIps.findByCargoRepreLegalIps", query = "SELECT c FROM CoContratosIps c WHERE c.cargoRepreLegalIps = :cargoRepreLegalIps"),
    @NamedQuery(name = "CoContratosIps.findByEmailResponsableIps", query = "SELECT c FROM CoContratosIps c WHERE c.emailResponsableIps = :emailResponsableIps"),
    @NamedQuery(name = "CoContratosIps.findByTipoContrato", query = "SELECT c FROM CoContratosIps c WHERE c.tipoContrato = :tipoContrato"),
    @NamedQuery(name = "CoContratosIps.findByManualTarifario", query = "SELECT c FROM CoContratosIps c WHERE c.manualTarifario = :manualTarifario"),
    @NamedQuery(name = "CoContratosIps.findByAplicaGlosaExtemporanea", query = "SELECT c FROM CoContratosIps c WHERE c.aplicaGlosaExtemporanea = :aplicaGlosaExtemporanea"),
    @NamedQuery(name = "CoContratosIps.findByObsModelo", query = "SELECT c FROM CoContratosIps c WHERE c.obsModelo = :obsModelo")})
public class CoContratosIps implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_contrato_ips")
    private Integer idContratoIps;
    @Size(max = 20)
    @Column(name = "num_contrato")
    private String numContrato;
    @Size(max = 30)
    @Column(name = "regional")
    private String regional;
    @Size(max = 10)
    @Column(name = "cod_eps")
    private String codEps;
    @Size(max = 40)
    @Column(name = "regimen")
    private String regimen;
    @Size(max = 13)
    @Column(name = "cod_habilitacion")
    private String codHabilitacion;
    @Size(max = 10)
    @Column(name = "complejidad")
    private String complejidad;
    @Size(max = 2)
    @Column(name = "ips_primaria")
    private String ipsPrimaria;
    @Size(max = 2)
    @Column(name = "aplica_auditoria_concurrente")
    private String aplicaAuditoriaConcurrente;
    @Size(max = 50)
    @Column(name = "recaudo_copago")
    private String recaudoCopago;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "val_ejecutado")
    private BigDecimal valEjecutado;
    @Column(name = "val_autorizado")
    private BigDecimal valAutorizado;
    @Column(name = "dias_limite_pago")
    private Integer diasLimitePago;
    @Size(max = 12)
    @Column(name = "tipo_autorizacion")
    private String tipoAutorizacion;
    @Size(max = 8)
    @Column(name = "estado_contrato")
    private String estadoContrato;
    @Size(max = 2)
    @Column(name = "contrato_legalizado")
    private String contratoLegalizado;
    @Size(max = 2)
    @Column(name = "descuento_copago_factura")
    private String descuentoCopagoFactura;
    @Size(max = 50)
    @Column(name = "clase_contrato")
    private String claseContrato;
    @Size(max = 64)
    @Column(name = "mecanismo_verificacion")
    private String mecanismoVerificacion;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "objeto_contractual")
    private String objetoContractual;
    @Size(max = 100)
    @Column(name = "estado_caratula_contrato")
    private String estadoCaratulaContrato;
    @Size(max = 50)
    @Column(name = "tipo_minuta")
    private String tipoMinuta;
    @Size(max = 1)
    @Column(name = "nivel_atencioninred")
    private String nivelAtencioninred;
    @Size(max = 1)
    @Column(name = "nivel_complejidad_contrato")
    private String nivelComplejidadContrato;
    @Size(max = 2)
    @Column(name = "aplica_portabilidad")
    private String aplicaPortabilidad;
    @Column(name = "modelo_contratado")
    private Integer modeloContratado;
    @Size(max = 13)
    @Column(name = "nit")
    private String nit;
    @Size(max = 1)
    @Column(name = "digito_verificacion")
    private String digitoVerificacion;
    @Size(max = 250)
    @Column(name = "razon_social")
    private String razonSocial;
    @Size(max = 250)
    @Column(name = "sede_contratada")
    private String sedeContratada;
    @Size(max = 150)
    @Column(name = "direccion_sede")
    private String direccionSede;
    @Size(max = 150)
    @Column(name = "telefono_sede")
    private String telefonoSede;
    @Size(max = 150)
    @Column(name = "fax_sede")
    private String faxSede;
    @Size(max = 150)
    @Column(name = "direccion_ips")
    private String direccionIps;
    @Size(max = 150)
    @Column(name = "telefono_ips")
    private String telefonoIps;
    @Size(max = 150)
    @Column(name = "fax_ips")
    private String faxIps;
    @Size(max = 50)
    @Column(name = "contacto")
    private String contacto;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Size(max = 100)
    @Column(name = "email")
    private String email;
    @Size(max = 3)
    @Column(name = "tipo_identificacion")
    private String tipoIdentificacion;
    @Column(name = "numero_adicion")
    private Integer numeroAdicion;
    @Column(name = "fec_inicio")
    @Temporal(TemporalType.DATE)
    private Date fecInicio;
    @Column(name = "fec_final")
    @Temporal(TemporalType.DATE)
    private Date fecFinal;
    @Column(name = "num_afiliados")
    private Long numAfiliados;
    @Column(name = "monto")
    private BigDecimal monto;
    @Size(max = 20)
    @Column(name = "cuantia")
    private String cuantia;
    @Size(max = 20)
    @Column(name = "registro_presupuestal")
    private String registroPresupuestal;
    @Size(max = 20)
    @Column(name = "cert_presupuestal")
    private String certPresupuestal;
    @Size(max = 60)
    @Column(name = "supervisor")
    private String supervisor;
    @Size(max = 1024)
    @Column(name = "observacion")
    private String observacion;
    @Size(max = 50)
    @Column(name = "cuenta_ips")
    private String cuentaIps;
    @Size(max = 50)
    @Column(name = "entidad_financiera")
    private String entidadFinanciera;
    @Size(max = 15)
    @Column(name = "numero_cta")
    private String numeroCta;
    @Size(max = 50)
    @Column(name = "cuenta_eps")
    private String cuentaEps;
    @Size(max = 50)
    @Column(name = "entidad_financiera_eps")
    private String entidadFinancieraEps;
    @Size(max = 15)
    @Column(name = "num_cta_eps")
    private String numCtaEps;
    @Size(max = 60)
    @Column(name = "repre_legal_admin")
    private String repreLegalAdmin;
    @Size(max = 3)
    @Column(name = "tipo_doc_repre_legal_admin")
    private String tipoDocRepreLegalAdmin;
    @Size(max = 20)
    @Column(name = "num_doc_repre_legal_admin")
    private String numDocRepreLegalAdmin;
    @Size(max = 60)
    @Column(name = "repre_legal_ips")
    private String repreLegalIps;
    @Size(max = 3)
    @Column(name = "tipo_doc_repre_legal_ips")
    private String tipoDocRepreLegalIps;
    @Size(max = 20)
    @Column(name = "num_doc_repre_legal_ips")
    private String numDocRepreLegalIps;
    @Size(max = 50)
    @Column(name = "cargo_repre_legal_eps")
    private String cargoRepreLegalEps;
    @Size(max = 60)
    @Column(name = "email_responsable_eps")
    private String emailResponsableEps;
    @Size(max = 50)
    @Column(name = "cargo_repre_legal_ips")
    private String cargoRepreLegalIps;
    @Size(max = 150)
    @Column(name = "email_responsable_ips")
    private String emailResponsableIps;
    @Size(max = 30)
    @Column(name = "tipo_contrato")
    private String tipoContrato;
    @Size(max = 100)
    @Column(name = "manual_tarifario")
    private String manualTarifario;
    @Size(max = 2)
    @Column(name = "aplica_glosa_extemporanea")
    private String aplicaGlosaExtemporanea;
    @Size(max = 1024)
    @Column(name = "obs_modelo")
    private String obsModelo;
    @JoinColumn(name = "id_ips_sede", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSede;
    @OneToMany(mappedBy = "idContratosIps", fetch = FetchType.LAZY)
    private List<CoContratosIpsServiciosHabilitados> coContratosIpsServiciosHabilitadosList;
    @OneToMany(mappedBy = "idContratoIps", fetch = FetchType.LAZY)
    private List<CoContratosIpsCobertura> coContratosIpsCoberturaList;
    @OneToMany(mappedBy = "idContratoIps", fetch = FetchType.LAZY)
    private List<CoContratosIpsDetalle> coContratosIpsDetalleList;
    @OneToMany(mappedBy = "idContratoIps", fetch = FetchType.LAZY)
    private List<CoContratosIpsAnexos> coContratosIpsAnexosList;

    public CoContratosIps() {
    }

    public CoContratosIps(Integer idContratoIps) {
        this.idContratoIps = idContratoIps;
    }

    public Integer getIdContratoIps() {
        return idContratoIps;
    }

    public void setIdContratoIps(Integer idContratoIps) {
        this.idContratoIps = idContratoIps;
    }

    public String getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(String numContrato) {
        this.numContrato = numContrato;
    }

    public String getRegional() {
        return regional;
    }

    public void setRegional(String regional) {
        this.regional = regional;
    }

    public String getCodEps() {
        return codEps;
    }

    public void setCodEps(String codEps) {
        this.codEps = codEps;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public String getCodHabilitacion() {
        return codHabilitacion;
    }

    public void setCodHabilitacion(String codHabilitacion) {
        this.codHabilitacion = codHabilitacion;
    }

    public String getComplejidad() {
        return complejidad;
    }

    public void setComplejidad(String complejidad) {
        this.complejidad = complejidad;
    }

    public String getIpsPrimaria() {
        return ipsPrimaria;
    }

    public void setIpsPrimaria(String ipsPrimaria) {
        this.ipsPrimaria = ipsPrimaria;
    }

    public String getAplicaAuditoriaConcurrente() {
        return aplicaAuditoriaConcurrente;
    }

    public void setAplicaAuditoriaConcurrente(String aplicaAuditoriaConcurrente) {
        this.aplicaAuditoriaConcurrente = aplicaAuditoriaConcurrente;
    }

    public String getRecaudoCopago() {
        return recaudoCopago;
    }

    public void setRecaudoCopago(String recaudoCopago) {
        this.recaudoCopago = recaudoCopago;
    }

    public BigDecimal getValEjecutado() {
        return valEjecutado;
    }

    public void setValEjecutado(BigDecimal valEjecutado) {
        this.valEjecutado = valEjecutado;
    }

    public BigDecimal getValAutorizado() {
        return valAutorizado;
    }

    public void setValAutorizado(BigDecimal valAutorizado) {
        this.valAutorizado = valAutorizado;
    }

    public Integer getDiasLimitePago() {
        return diasLimitePago;
    }

    public void setDiasLimitePago(Integer diasLimitePago) {
        this.diasLimitePago = diasLimitePago;
    }

    public String getTipoAutorizacion() {
        return tipoAutorizacion;
    }

    public void setTipoAutorizacion(String tipoAutorizacion) {
        this.tipoAutorizacion = tipoAutorizacion;
    }

    public String getEstadoContrato() {
        return estadoContrato;
    }

    public void setEstadoContrato(String estadoContrato) {
        this.estadoContrato = estadoContrato;
    }

    public String getContratoLegalizado() {
        return contratoLegalizado;
    }

    public void setContratoLegalizado(String contratoLegalizado) {
        this.contratoLegalizado = contratoLegalizado;
    }

    public String getDescuentoCopagoFactura() {
        return descuentoCopagoFactura;
    }

    public void setDescuentoCopagoFactura(String descuentoCopagoFactura) {
        this.descuentoCopagoFactura = descuentoCopagoFactura;
    }

    public String getClaseContrato() {
        return claseContrato;
    }

    public void setClaseContrato(String claseContrato) {
        this.claseContrato = claseContrato;
    }

    public String getMecanismoVerificacion() {
        return mecanismoVerificacion;
    }

    public void setMecanismoVerificacion(String mecanismoVerificacion) {
        this.mecanismoVerificacion = mecanismoVerificacion;
    }

    public String getObjetoContractual() {
        return objetoContractual;
    }

    public void setObjetoContractual(String objetoContractual) {
        this.objetoContractual = objetoContractual;
    }

    public String getEstadoCaratulaContrato() {
        return estadoCaratulaContrato;
    }

    public void setEstadoCaratulaContrato(String estadoCaratulaContrato) {
        this.estadoCaratulaContrato = estadoCaratulaContrato;
    }

    public String getTipoMinuta() {
        return tipoMinuta;
    }

    public void setTipoMinuta(String tipoMinuta) {
        this.tipoMinuta = tipoMinuta;
    }

    public String getNivelAtencioninred() {
        return nivelAtencioninred;
    }

    public void setNivelAtencioninred(String nivelAtencioninred) {
        this.nivelAtencioninred = nivelAtencioninred;
    }

    public String getNivelComplejidadContrato() {
        return nivelComplejidadContrato;
    }

    public void setNivelComplejidadContrato(String nivelComplejidadContrato) {
        this.nivelComplejidadContrato = nivelComplejidadContrato;
    }

    public String getAplicaPortabilidad() {
        return aplicaPortabilidad;
    }

    public void setAplicaPortabilidad(String aplicaPortabilidad) {
        this.aplicaPortabilidad = aplicaPortabilidad;
    }

    public Integer getModeloContratado() {
        return modeloContratado;
    }

    public void setModeloContratado(Integer modeloContratado) {
        this.modeloContratado = modeloContratado;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getDigitoVerificacion() {
        return digitoVerificacion;
    }

    public void setDigitoVerificacion(String digitoVerificacion) {
        this.digitoVerificacion = digitoVerificacion;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getSedeContratada() {
        return sedeContratada;
    }

    public void setSedeContratada(String sedeContratada) {
        this.sedeContratada = sedeContratada;
    }

    public String getDireccionSede() {
        return direccionSede;
    }

    public void setDireccionSede(String direccionSede) {
        this.direccionSede = direccionSede;
    }

    public String getTelefonoSede() {
        return telefonoSede;
    }

    public void setTelefonoSede(String telefonoSede) {
        this.telefonoSede = telefonoSede;
    }

    public String getFaxSede() {
        return faxSede;
    }

    public void setFaxSede(String faxSede) {
        this.faxSede = faxSede;
    }

    public String getDireccionIps() {
        return direccionIps;
    }

    public void setDireccionIps(String direccionIps) {
        this.direccionIps = direccionIps;
    }

    public String getTelefonoIps() {
        return telefonoIps;
    }

    public void setTelefonoIps(String telefonoIps) {
        this.telefonoIps = telefonoIps;
    }

    public String getFaxIps() {
        return faxIps;
    }

    public void setFaxIps(String faxIps) {
        this.faxIps = faxIps;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public Integer getNumeroAdicion() {
        return numeroAdicion;
    }

    public void setNumeroAdicion(Integer numeroAdicion) {
        this.numeroAdicion = numeroAdicion;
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

    public Long getNumAfiliados() {
        return numAfiliados;
    }

    public void setNumAfiliados(Long numAfiliados) {
        this.numAfiliados = numAfiliados;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getCuantia() {
        return cuantia;
    }

    public void setCuantia(String cuantia) {
        this.cuantia = cuantia;
    }

    public String getRegistroPresupuestal() {
        return registroPresupuestal;
    }

    public void setRegistroPresupuestal(String registroPresupuestal) {
        this.registroPresupuestal = registroPresupuestal;
    }

    public String getCertPresupuestal() {
        return certPresupuestal;
    }

    public void setCertPresupuestal(String certPresupuestal) {
        this.certPresupuestal = certPresupuestal;
    }

    public String getSupervisor() {
        return supervisor;
    }

    public void setSupervisor(String supervisor) {
        this.supervisor = supervisor;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getCuentaIps() {
        return cuentaIps;
    }

    public void setCuentaIps(String cuentaIps) {
        this.cuentaIps = cuentaIps;
    }

    public String getEntidadFinanciera() {
        return entidadFinanciera;
    }

    public void setEntidadFinanciera(String entidadFinanciera) {
        this.entidadFinanciera = entidadFinanciera;
    }

    public String getNumeroCta() {
        return numeroCta;
    }

    public void setNumeroCta(String numeroCta) {
        this.numeroCta = numeroCta;
    }

    public String getCuentaEps() {
        return cuentaEps;
    }

    public void setCuentaEps(String cuentaEps) {
        this.cuentaEps = cuentaEps;
    }

    public String getEntidadFinancieraEps() {
        return entidadFinancieraEps;
    }

    public void setEntidadFinancieraEps(String entidadFinancieraEps) {
        this.entidadFinancieraEps = entidadFinancieraEps;
    }

    public String getNumCtaEps() {
        return numCtaEps;
    }

    public void setNumCtaEps(String numCtaEps) {
        this.numCtaEps = numCtaEps;
    }

    public String getRepreLegalAdmin() {
        return repreLegalAdmin;
    }

    public void setRepreLegalAdmin(String repreLegalAdmin) {
        this.repreLegalAdmin = repreLegalAdmin;
    }

    public String getTipoDocRepreLegalAdmin() {
        return tipoDocRepreLegalAdmin;
    }

    public void setTipoDocRepreLegalAdmin(String tipoDocRepreLegalAdmin) {
        this.tipoDocRepreLegalAdmin = tipoDocRepreLegalAdmin;
    }

    public String getNumDocRepreLegalAdmin() {
        return numDocRepreLegalAdmin;
    }

    public void setNumDocRepreLegalAdmin(String numDocRepreLegalAdmin) {
        this.numDocRepreLegalAdmin = numDocRepreLegalAdmin;
    }

    public String getRepreLegalIps() {
        return repreLegalIps;
    }

    public void setRepreLegalIps(String repreLegalIps) {
        this.repreLegalIps = repreLegalIps;
    }

    public String getTipoDocRepreLegalIps() {
        return tipoDocRepreLegalIps;
    }

    public void setTipoDocRepreLegalIps(String tipoDocRepreLegalIps) {
        this.tipoDocRepreLegalIps = tipoDocRepreLegalIps;
    }

    public String getNumDocRepreLegalIps() {
        return numDocRepreLegalIps;
    }

    public void setNumDocRepreLegalIps(String numDocRepreLegalIps) {
        this.numDocRepreLegalIps = numDocRepreLegalIps;
    }

    public String getCargoRepreLegalEps() {
        return cargoRepreLegalEps;
    }

    public void setCargoRepreLegalEps(String cargoRepreLegalEps) {
        this.cargoRepreLegalEps = cargoRepreLegalEps;
    }

    public String getEmailResponsableEps() {
        return emailResponsableEps;
    }

    public void setEmailResponsableEps(String emailResponsableEps) {
        this.emailResponsableEps = emailResponsableEps;
    }

    public String getCargoRepreLegalIps() {
        return cargoRepreLegalIps;
    }

    public void setCargoRepreLegalIps(String cargoRepreLegalIps) {
        this.cargoRepreLegalIps = cargoRepreLegalIps;
    }

    public String getEmailResponsableIps() {
        return emailResponsableIps;
    }

    public void setEmailResponsableIps(String emailResponsableIps) {
        this.emailResponsableIps = emailResponsableIps;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public String getManualTarifario() {
        return manualTarifario;
    }

    public void setManualTarifario(String manualTarifario) {
        this.manualTarifario = manualTarifario;
    }

    public String getAplicaGlosaExtemporanea() {
        return aplicaGlosaExtemporanea;
    }

    public void setAplicaGlosaExtemporanea(String aplicaGlosaExtemporanea) {
        this.aplicaGlosaExtemporanea = aplicaGlosaExtemporanea;
    }

    public String getObsModelo() {
        return obsModelo;
    }

    public void setObsModelo(String obsModelo) {
        this.obsModelo = obsModelo;
    }

    public CoIpsSedes getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(CoIpsSedes idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    @XmlTransient
    public List<CoContratosIpsServiciosHabilitados> getCoContratosIpsServiciosHabilitadosList() {
        return coContratosIpsServiciosHabilitadosList;
    }

    public void setCoContratosIpsServiciosHabilitadosList(List<CoContratosIpsServiciosHabilitados> coContratosIpsServiciosHabilitadosList) {
        this.coContratosIpsServiciosHabilitadosList = coContratosIpsServiciosHabilitadosList;
    }

    @XmlTransient
    public List<CoContratosIpsCobertura> getCoContratosIpsCoberturaList() {
        return coContratosIpsCoberturaList;
    }

    public void setCoContratosIpsCoberturaList(List<CoContratosIpsCobertura> coContratosIpsCoberturaList) {
        this.coContratosIpsCoberturaList = coContratosIpsCoberturaList;
    }

    @XmlTransient
    public List<CoContratosIpsDetalle> getCoContratosIpsDetalleList() {
        return coContratosIpsDetalleList;
    }

    public void setCoContratosIpsDetalleList(List<CoContratosIpsDetalle> coContratosIpsDetalleList) {
        this.coContratosIpsDetalleList = coContratosIpsDetalleList;
    }

    @XmlTransient
    public List<CoContratosIpsAnexos> getCoContratosIpsAnexosList() {
        return coContratosIpsAnexosList;
    }

    public void setCoContratosIpsAnexosList(List<CoContratosIpsAnexos> coContratosIpsAnexosList) {
        this.coContratosIpsAnexosList = coContratosIpsAnexosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idContratoIps != null ? idContratoIps.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CoContratosIps)) {
            return false;
        }
        CoContratosIps other = (CoContratosIps) object;
        if ((this.idContratoIps == null && other.idContratoIps != null) || (this.idContratoIps != null && !this.idContratoIps.equals(other.idContratoIps))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CoContratosIps[ idContratoIps=" + idContratoIps + " ]";
    }
    
}
