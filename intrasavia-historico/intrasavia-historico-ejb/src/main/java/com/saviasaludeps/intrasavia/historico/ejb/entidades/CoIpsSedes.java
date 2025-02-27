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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Table(name = "co_ips_sedes")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CoIpsSedes.findAll", query = "SELECT c FROM CoIpsSedes c"),
    @NamedQuery(name = "CoIpsSedes.findByIdIpsSede", query = "SELECT c FROM CoIpsSedes c WHERE c.idIpsSede = :idIpsSede"),
    @NamedQuery(name = "CoIpsSedes.findByCodHabilitacionSede", query = "SELECT c FROM CoIpsSedes c WHERE c.codHabilitacionSede = :codHabilitacionSede"),
    @NamedQuery(name = "CoIpsSedes.findByCodHabilitacionIps", query = "SELECT c FROM CoIpsSedes c WHERE c.codHabilitacionIps = :codHabilitacionIps"),
    @NamedQuery(name = "CoIpsSedes.findByNomSede", query = "SELECT c FROM CoIpsSedes c WHERE c.nomSede = :nomSede"),
    @NamedQuery(name = "CoIpsSedes.findByTipoPrestador", query = "SELECT c FROM CoIpsSedes c WHERE c.tipoPrestador = :tipoPrestador"),
    @NamedQuery(name = "CoIpsSedes.findByLocalidad", query = "SELECT c FROM CoIpsSedes c WHERE c.localidad = :localidad"),
    @NamedQuery(name = "CoIpsSedes.findByCodMunicipioSede", query = "SELECT c FROM CoIpsSedes c WHERE c.codMunicipioSede = :codMunicipioSede"),
    @NamedQuery(name = "CoIpsSedes.findByBarrioSede", query = "SELECT c FROM CoIpsSedes c WHERE c.barrioSede = :barrioSede"),
    @NamedQuery(name = "CoIpsSedes.findByDireccionSede", query = "SELECT c FROM CoIpsSedes c WHERE c.direccionSede = :direccionSede"),
    @NamedQuery(name = "CoIpsSedes.findByTelefonoSede", query = "SELECT c FROM CoIpsSedes c WHERE c.telefonoSede = :telefonoSede"),
    @NamedQuery(name = "CoIpsSedes.findByFaxSede", query = "SELECT c FROM CoIpsSedes c WHERE c.faxSede = :faxSede"),
    @NamedQuery(name = "CoIpsSedes.findByEmailSede", query = "SELECT c FROM CoIpsSedes c WHERE c.emailSede = :emailSede"),
    @NamedQuery(name = "CoIpsSedes.findByNumSede", query = "SELECT c FROM CoIpsSedes c WHERE c.numSede = :numSede"),
    @NamedQuery(name = "CoIpsSedes.findByActividadEconomica", query = "SELECT c FROM CoIpsSedes c WHERE c.actividadEconomica = :actividadEconomica"),
    @NamedQuery(name = "CoIpsSedes.findByDirector", query = "SELECT c FROM CoIpsSedes c WHERE c.director = :director"),
    @NamedQuery(name = "CoIpsSedes.findByFecIncripcion", query = "SELECT c FROM CoIpsSedes c WHERE c.fecIncripcion = :fecIncripcion"),
    @NamedQuery(name = "CoIpsSedes.findByFecVencimiento", query = "SELECT c FROM CoIpsSedes c WHERE c.fecVencimiento = :fecVencimiento"),
    @NamedQuery(name = "CoIpsSedes.findByNumActo", query = "SELECT c FROM CoIpsSedes c WHERE c.numActo = :numActo"),
    @NamedQuery(name = "CoIpsSedes.findByFechaActo", query = "SELECT c FROM CoIpsSedes c WHERE c.fechaActo = :fechaActo"),
    @NamedQuery(name = "CoIpsSedes.findByFecRenovacion", query = "SELECT c FROM CoIpsSedes c WHERE c.fecRenovacion = :fecRenovacion"),
    @NamedQuery(name = "CoIpsSedes.findByInterrupcionVoluntariaEmbarazo", query = "SELECT c FROM CoIpsSedes c WHERE c.interrupcionVoluntariaEmbarazo = :interrupcionVoluntariaEmbarazo"),
    @NamedQuery(name = "CoIpsSedes.findBySedePrincipal", query = "SELECT c FROM CoIpsSedes c WHERE c.sedePrincipal = :sedePrincipal"),
    @NamedQuery(name = "CoIpsSedes.findByCodZonaGeografica", query = "SELECT c FROM CoIpsSedes c WHERE c.codZonaGeografica = :codZonaGeografica"),
    @NamedQuery(name = "CoIpsSedes.findByAutorizaSinContrato", query = "SELECT c FROM CoIpsSedes c WHERE c.autorizaSinContrato = :autorizaSinContrato"),
    @NamedQuery(name = "CoIpsSedes.findByEstadoSedeIps", query = "SELECT c FROM CoIpsSedes c WHERE c.estadoSedeIps = :estadoSedeIps"),
    @NamedQuery(name = "CoIpsSedes.findByEmailAlterno1", query = "SELECT c FROM CoIpsSedes c WHERE c.emailAlterno1 = :emailAlterno1"),
    @NamedQuery(name = "CoIpsSedes.findByEmailAlterno2", query = "SELECT c FROM CoIpsSedes c WHERE c.emailAlterno2 = :emailAlterno2"),
    @NamedQuery(name = "CoIpsSedes.findByPrefijoFacturacionDian", query = "SELECT c FROM CoIpsSedes c WHERE c.prefijoFacturacionDian = :prefijoFacturacionDian"),
    @NamedQuery(name = "CoIpsSedes.findByObsIpsSede", query = "SELECT c FROM CoIpsSedes c WHERE c.obsIpsSede = :obsIpsSede")})
public class CoIpsSedes implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_ips_sede")
    private Integer idIpsSede;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_sede")
    private String codHabilitacionSede;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_ips")
    private String codHabilitacionIps;
    @Size(max = 200)
    @Column(name = "nom_sede")
    private String nomSede;
    @Size(max = 100)
    @Column(name = "tipo_prestador")
    private String tipoPrestador;
    @Size(max = 50)
    @Column(name = "localidad")
    private String localidad;
    @Size(max = 5)
    @Column(name = "cod_municipio_sede")
    private String codMunicipioSede;
    @Size(max = 100)
    @Column(name = "barrio_sede")
    private String barrioSede;
    @Size(max = 100)
    @Column(name = "direccion_sede")
    private String direccionSede;
    @Size(max = 100)
    @Column(name = "telefono_sede")
    private String telefonoSede;
    @Size(max = 100)
    @Column(name = "fax_sede")
    private String faxSede;
    @Size(max = 100)
    @Column(name = "email_sede")
    private String emailSede;
    @Size(max = 3)
    @Column(name = "num_sede")
    private String numSede;
    @Size(max = 50)
    @Column(name = "actividad_economica")
    private String actividadEconomica;
    @Size(max = 200)
    @Column(name = "director")
    private String director;
    @Size(max = 10)
    @Column(name = "fec_incripcion")
    private String fecIncripcion;
    @Size(max = 10)
    @Column(name = "fec_vencimiento")
    private String fecVencimiento;
    @Size(max = 20)
    @Column(name = "num_acto")
    private String numActo;
    @Size(max = 10)
    @Column(name = "fecha_acto")
    private String fechaActo;
    @Size(max = 10)
    @Column(name = "fec_renovacion")
    private String fecRenovacion;
    @Size(max = 2)
    @Column(name = "interrupcion_voluntaria_embarazo")
    private String interrupcionVoluntariaEmbarazo;
    @Size(max = 2)
    @Column(name = "sede_principal")
    private String sedePrincipal;
    @Size(max = 1)
    @Column(name = "cod_zona_geografica")
    private String codZonaGeografica;
    @Size(max = 2)
    @Column(name = "autoriza_sin_contrato")
    private String autorizaSinContrato;
    @Size(max = 10)
    @Column(name = "estado_sede_ips")
    private String estadoSedeIps;
    @Size(max = 100)
    @Column(name = "email_alterno1")
    private String emailAlterno1;
    @Size(max = 50)
    @Column(name = "email_alterno2")
    private String emailAlterno2;
    @Size(max = 50)
    @Column(name = "prefijo_facturacion_dian")
    private String prefijoFacturacionDian;
    @Size(max = 200)
    @Column(name = "obs_ips_sede")
    private String obsIpsSede;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<CoContratosIps> coContratosIpsList;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<CrContactosFallidos> crContactosFallidosList;
    @JoinColumn(name = "id_ips", referencedColumnName = "id_ips")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIps idIps;
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idMunicipio;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<CtCtcMedicamentos> ctCtcMedicamentosList;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<CmRipsProcedimientos> cmRipsProcedimientosList;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<CmRipsUrgencias> cmRipsUrgenciasList;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<AfAfiliadosPortabilidad> afAfiliadosPortabilidadList;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<AfAfiliadosPlan> afAfiliadosPlanList;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<CtMipresPrescripcion> ctMipresPrescripcionList;
    @OneToMany(mappedBy = "idIpsSedeCc", fetch = FetchType.LAZY)
    private List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList;
    @OneToMany(mappedBy = "idIpsSedeMamog", fetch = FetchType.LAZY)
    private List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList1;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList2;
    @OneToMany(mappedBy = "idIpsSedeBioSen", fetch = FetchType.LAZY)
    private List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList3;
    @OneToMany(mappedBy = "idIpsSedeCol", fetch = FetchType.LAZY)
    private List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList4;
    @OneToMany(mappedBy = "idIpsSedeBiCer", fetch = FetchType.LAZY)
    private List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList5;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<CrAcciones> crAccionesList;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<CmRipsMedicamentos> cmRipsMedicamentosList;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<CrContactos> crContactosList;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<CoContratosIpsCobertura> coContratosIpsCoberturaList;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<AuAnexo3> auAnexo3List;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<AuAnexo4> auAnexo4List;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<CmRipsRecienNacidos> cmRipsRecienNacidosList;
    @OneToMany(mappedBy = "idIpsSede", fetch = FetchType.LAZY)
    private List<CtCtcProcedimientos> ctCtcProcedimientosList;

    public CoIpsSedes() {
    }

    public CoIpsSedes(Integer idIpsSede) {
        this.idIpsSede = idIpsSede;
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

    public String getCodHabilitacionIps() {
        return codHabilitacionIps;
    }

    public void setCodHabilitacionIps(String codHabilitacionIps) {
        this.codHabilitacionIps = codHabilitacionIps;
    }

    public String getNomSede() {
        return nomSede;
    }

    public void setNomSede(String nomSede) {
        this.nomSede = nomSede;
    }

    public String getTipoPrestador() {
        return tipoPrestador;
    }

    public void setTipoPrestador(String tipoPrestador) {
        this.tipoPrestador = tipoPrestador;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getCodMunicipioSede() {
        return codMunicipioSede;
    }

    public void setCodMunicipioSede(String codMunicipioSede) {
        this.codMunicipioSede = codMunicipioSede;
    }

    public String getBarrioSede() {
        return barrioSede;
    }

    public void setBarrioSede(String barrioSede) {
        this.barrioSede = barrioSede;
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

    public String getEmailSede() {
        return emailSede;
    }

    public void setEmailSede(String emailSede) {
        this.emailSede = emailSede;
    }

    public String getNumSede() {
        return numSede;
    }

    public void setNumSede(String numSede) {
        this.numSede = numSede;
    }

    public String getActividadEconomica() {
        return actividadEconomica;
    }

    public void setActividadEconomica(String actividadEconomica) {
        this.actividadEconomica = actividadEconomica;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getFecIncripcion() {
        return fecIncripcion;
    }

    public void setFecIncripcion(String fecIncripcion) {
        this.fecIncripcion = fecIncripcion;
    }

    public String getFecVencimiento() {
        return fecVencimiento;
    }

    public void setFecVencimiento(String fecVencimiento) {
        this.fecVencimiento = fecVencimiento;
    }

    public String getNumActo() {
        return numActo;
    }

    public void setNumActo(String numActo) {
        this.numActo = numActo;
    }

    public String getFechaActo() {
        return fechaActo;
    }

    public void setFechaActo(String fechaActo) {
        this.fechaActo = fechaActo;
    }

    public String getFecRenovacion() {
        return fecRenovacion;
    }

    public void setFecRenovacion(String fecRenovacion) {
        this.fecRenovacion = fecRenovacion;
    }

    public String getInterrupcionVoluntariaEmbarazo() {
        return interrupcionVoluntariaEmbarazo;
    }

    public void setInterrupcionVoluntariaEmbarazo(String interrupcionVoluntariaEmbarazo) {
        this.interrupcionVoluntariaEmbarazo = interrupcionVoluntariaEmbarazo;
    }

    public String getSedePrincipal() {
        return sedePrincipal;
    }

    public void setSedePrincipal(String sedePrincipal) {
        this.sedePrincipal = sedePrincipal;
    }

    public String getCodZonaGeografica() {
        return codZonaGeografica;
    }

    public void setCodZonaGeografica(String codZonaGeografica) {
        this.codZonaGeografica = codZonaGeografica;
    }

    public String getAutorizaSinContrato() {
        return autorizaSinContrato;
    }

    public void setAutorizaSinContrato(String autorizaSinContrato) {
        this.autorizaSinContrato = autorizaSinContrato;
    }

    public String getEstadoSedeIps() {
        return estadoSedeIps;
    }

    public void setEstadoSedeIps(String estadoSedeIps) {
        this.estadoSedeIps = estadoSedeIps;
    }

    public String getEmailAlterno1() {
        return emailAlterno1;
    }

    public void setEmailAlterno1(String emailAlterno1) {
        this.emailAlterno1 = emailAlterno1;
    }

    public String getEmailAlterno2() {
        return emailAlterno2;
    }

    public void setEmailAlterno2(String emailAlterno2) {
        this.emailAlterno2 = emailAlterno2;
    }

    public String getPrefijoFacturacionDian() {
        return prefijoFacturacionDian;
    }

    public void setPrefijoFacturacionDian(String prefijoFacturacionDian) {
        this.prefijoFacturacionDian = prefijoFacturacionDian;
    }

    public String getObsIpsSede() {
        return obsIpsSede;
    }

    public void setObsIpsSede(String obsIpsSede) {
        this.obsIpsSede = obsIpsSede;
    }

    @XmlTransient
    public List<CoContratosIps> getCoContratosIpsList() {
        return coContratosIpsList;
    }

    public void setCoContratosIpsList(List<CoContratosIps> coContratosIpsList) {
        this.coContratosIpsList = coContratosIpsList;
    }

    @XmlTransient
    public List<CrContactosFallidos> getCrContactosFallidosList() {
        return crContactosFallidosList;
    }

    public void setCrContactosFallidosList(List<CrContactosFallidos> crContactosFallidosList) {
        this.crContactosFallidosList = crContactosFallidosList;
    }

    public CoIps getIdIps() {
        return idIps;
    }

    public void setIdIps(CoIps idIps) {
        this.idIps = idIps;
    }

    public MaMunicipios getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(MaMunicipios idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    @XmlTransient
    public List<CtCtcMedicamentos> getCtCtcMedicamentosList() {
        return ctCtcMedicamentosList;
    }

    public void setCtCtcMedicamentosList(List<CtCtcMedicamentos> ctCtcMedicamentosList) {
        this.ctCtcMedicamentosList = ctCtcMedicamentosList;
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

    @XmlTransient
    public List<AfAfiliadosPortabilidad> getAfAfiliadosPortabilidadList() {
        return afAfiliadosPortabilidadList;
    }

    public void setAfAfiliadosPortabilidadList(List<AfAfiliadosPortabilidad> afAfiliadosPortabilidadList) {
        this.afAfiliadosPortabilidadList = afAfiliadosPortabilidadList;
    }

    @XmlTransient
    public List<AfAfiliadosPlan> getAfAfiliadosPlanList() {
        return afAfiliadosPlanList;
    }

    public void setAfAfiliadosPlanList(List<AfAfiliadosPlan> afAfiliadosPlanList) {
        this.afAfiliadosPlanList = afAfiliadosPlanList;
    }

    @XmlTransient
    public List<CtMipresPrescripcion> getCtMipresPrescripcionList() {
        return ctMipresPrescripcionList;
    }

    public void setCtMipresPrescripcionList(List<CtMipresPrescripcion> ctMipresPrescripcionList) {
        this.ctMipresPrescripcionList = ctMipresPrescripcionList;
    }

    @XmlTransient
    public List<GrCargasArchivos4505Detalles> getGrCargasArchivos4505DetallesList() {
        return grCargasArchivos4505DetallesList;
    }

    public void setGrCargasArchivos4505DetallesList(List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList) {
        this.grCargasArchivos4505DetallesList = grCargasArchivos4505DetallesList;
    }

    @XmlTransient
    public List<GrCargasArchivos4505Detalles> getGrCargasArchivos4505DetallesList1() {
        return grCargasArchivos4505DetallesList1;
    }

    public void setGrCargasArchivos4505DetallesList1(List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList1) {
        this.grCargasArchivos4505DetallesList1 = grCargasArchivos4505DetallesList1;
    }

    @XmlTransient
    public List<GrCargasArchivos4505Detalles> getGrCargasArchivos4505DetallesList2() {
        return grCargasArchivos4505DetallesList2;
    }

    public void setGrCargasArchivos4505DetallesList2(List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList2) {
        this.grCargasArchivos4505DetallesList2 = grCargasArchivos4505DetallesList2;
    }

    @XmlTransient
    public List<GrCargasArchivos4505Detalles> getGrCargasArchivos4505DetallesList3() {
        return grCargasArchivos4505DetallesList3;
    }

    public void setGrCargasArchivos4505DetallesList3(List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList3) {
        this.grCargasArchivos4505DetallesList3 = grCargasArchivos4505DetallesList3;
    }

    @XmlTransient
    public List<GrCargasArchivos4505Detalles> getGrCargasArchivos4505DetallesList4() {
        return grCargasArchivos4505DetallesList4;
    }

    public void setGrCargasArchivos4505DetallesList4(List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList4) {
        this.grCargasArchivos4505DetallesList4 = grCargasArchivos4505DetallesList4;
    }

    @XmlTransient
    public List<GrCargasArchivos4505Detalles> getGrCargasArchivos4505DetallesList5() {
        return grCargasArchivos4505DetallesList5;
    }

    public void setGrCargasArchivos4505DetallesList5(List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList5) {
        this.grCargasArchivos4505DetallesList5 = grCargasArchivos4505DetallesList5;
    }

    @XmlTransient
    public List<CrAcciones> getCrAccionesList() {
        return crAccionesList;
    }

    public void setCrAccionesList(List<CrAcciones> crAccionesList) {
        this.crAccionesList = crAccionesList;
    }

    @XmlTransient
    public List<CmRipsMedicamentos> getCmRipsMedicamentosList() {
        return cmRipsMedicamentosList;
    }

    public void setCmRipsMedicamentosList(List<CmRipsMedicamentos> cmRipsMedicamentosList) {
        this.cmRipsMedicamentosList = cmRipsMedicamentosList;
    }

    @XmlTransient
    public List<CrContactos> getCrContactosList() {
        return crContactosList;
    }

    public void setCrContactosList(List<CrContactos> crContactosList) {
        this.crContactosList = crContactosList;
    }

    @XmlTransient
    public List<CoContratosIpsCobertura> getCoContratosIpsCoberturaList() {
        return coContratosIpsCoberturaList;
    }

    public void setCoContratosIpsCoberturaList(List<CoContratosIpsCobertura> coContratosIpsCoberturaList) {
        this.coContratosIpsCoberturaList = coContratosIpsCoberturaList;
    }

    @XmlTransient
    public List<AuAnexo3> getAuAnexo3List() {
        return auAnexo3List;
    }

    public void setAuAnexo3List(List<AuAnexo3> auAnexo3List) {
        this.auAnexo3List = auAnexo3List;
    }

    @XmlTransient
    public List<AuAnexo4> getAuAnexo4List() {
        return auAnexo4List;
    }

    public void setAuAnexo4List(List<AuAnexo4> auAnexo4List) {
        this.auAnexo4List = auAnexo4List;
    }

    @XmlTransient
    public List<CmRipsRecienNacidos> getCmRipsRecienNacidosList() {
        return cmRipsRecienNacidosList;
    }

    public void setCmRipsRecienNacidosList(List<CmRipsRecienNacidos> cmRipsRecienNacidosList) {
        this.cmRipsRecienNacidosList = cmRipsRecienNacidosList;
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
        hash += (idIpsSede != null ? idIpsSede.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CoIpsSedes)) {
            return false;
        }
        CoIpsSedes other = (CoIpsSedes) object;
        if ((this.idIpsSede == null && other.idIpsSede != null) || (this.idIpsSede != null && !this.idIpsSede.equals(other.idIpsSede))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CoIpsSedes[ idIpsSede=" + idIpsSede + " ]";
    }
    
}
