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
@Table(name = "cr_contactos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CrContactos.findAll", query = "SELECT c FROM CrContactos c"),
    @NamedQuery(name = "CrContactos.findByIdContacto", query = "SELECT c FROM CrContactos c WHERE c.idContacto = :idContacto"),
    @NamedQuery(name = "CrContactos.findByNumContacto", query = "SELECT c FROM CrContactos c WHERE c.numContacto = :numContacto"),
    @NamedQuery(name = "CrContactos.findByContratoAfil", query = "SELECT c FROM CrContactos c WHERE c.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "CrContactos.findByCodHabilitacionSede", query = "SELECT c FROM CrContactos c WHERE c.codHabilitacionSede = :codHabilitacionSede"),
    @NamedQuery(name = "CrContactos.findByNumAutorizacion", query = "SELECT c FROM CrContactos c WHERE c.numAutorizacion = :numAutorizacion"),
    @NamedQuery(name = "CrContactos.findByOtraIps", query = "SELECT c FROM CrContactos c WHERE c.otraIps = :otraIps"),
    @NamedQuery(name = "CrContactos.findByNomQuienReporta", query = "SELECT c FROM CrContactos c WHERE c.nomQuienReporta = :nomQuienReporta"),
    @NamedQuery(name = "CrContactos.findByCodMunicipioReporte", query = "SELECT c FROM CrContactos c WHERE c.codMunicipioReporte = :codMunicipioReporte"),
    @NamedQuery(name = "CrContactos.findByTelefono", query = "SELECT c FROM CrContactos c WHERE c.telefono = :telefono"),
    @NamedQuery(name = "CrContactos.findByVinculo", query = "SELECT c FROM CrContactos c WHERE c.vinculo = :vinculo"),
    @NamedQuery(name = "CrContactos.findByFecEvento", query = "SELECT c FROM CrContactos c WHERE c.fecEvento = :fecEvento"),
    @NamedQuery(name = "CrContactos.findByEstadoRemision", query = "SELECT c FROM CrContactos c WHERE c.estadoRemision = :estadoRemision"),
    @NamedQuery(name = "CrContactos.findByNomUsuario", query = "SELECT c FROM CrContactos c WHERE c.nomUsuario = :nomUsuario"),
    @NamedQuery(name = "CrContactos.findByFecLlamada", query = "SELECT c FROM CrContactos c WHERE c.fecLlamada = :fecLlamada"),
    @NamedQuery(name = "CrContactos.findByRemisionPertinente", query = "SELECT c FROM CrContactos c WHERE c.remisionPertinente = :remisionPertinente"),
    @NamedQuery(name = "CrContactos.findByRemisionElectiva", query = "SELECT c FROM CrContactos c WHERE c.remisionElectiva = :remisionElectiva"),
    @NamedQuery(name = "CrContactos.findByRemisionOportuna", query = "SELECT c FROM CrContactos c WHERE c.remisionOportuna = :remisionOportuna"),
    @NamedQuery(name = "CrContactos.findByRemisionCompleta", query = "SELECT c FROM CrContactos c WHERE c.remisionCompleta = :remisionCompleta")})
public class CrContactos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_contacto")
    private Integer idContacto;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_contacto")
    private long numContacto;
    @Size(max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_sede")
    private String codHabilitacionSede;
    @Size(max = 20)
    @Column(name = "num_autorizacion")
    private String numAutorizacion;
    @Size(max = 50)
    @Column(name = "otra_ips")
    private String otraIps;
    @Size(max = 50)
    @Column(name = "nom_quien_reporta")
    private String nomQuienReporta;
    @Size(max = 5)
    @Column(name = "cod_municipio_reporte")
    private String codMunicipioReporte;
    @Size(max = 50)
    @Column(name = "telefono")
    private String telefono;
    @Size(max = 50)
    @Column(name = "vinculo")
    private String vinculo;
    @Column(name = "fec_evento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecEvento;
    @Size(max = 50)
    @Column(name = "estado_remision")
    private String estadoRemision;
    @Size(max = 50)
    @Column(name = "nom_usuario")
    private String nomUsuario;
    @Column(name = "fec_llamada")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecLlamada;
    @Size(max = 2)
    @Column(name = "remision_pertinente")
    private String remisionPertinente;
    @Size(max = 2)
    @Column(name = "remision_electiva")
    private String remisionElectiva;
    @Size(max = 2)
    @Column(name = "remision_oportuna")
    private String remisionOportuna;
    @Size(max = 2)
    @Column(name = "remision_completa")
    private String remisionCompleta;
    @OneToMany(mappedBy = "idContacto", fetch = FetchType.LAZY)
    private List<CrContactosFallidos> crContactosFallidosList;
    @OneToMany(mappedBy = "idContacto", fetch = FetchType.LAZY)
    private List<CrAcciones> crAccionesList;
    @JoinColumn(name = "id_ips_sede", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSede;
    @JoinColumn(name = "id_anexo4", referencedColumnName = "id_anexo4")
    @ManyToOne(fetch = FetchType.LAZY)
    private AuAnexo4 idAnexo4;
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idMunicipio;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne(fetch = FetchType.LAZY)
    private AfAfiliados idAfiliado;
    @OneToMany(mappedBy = "idContacto", fetch = FetchType.LAZY)
    private List<CrContactosAnexos> crContactosAnexosList;
    @OneToMany(mappedBy = "idContacto", fetch = FetchType.LAZY)
    private List<CrContactosDatosClinicos> crContactosDatosClinicosList;

    public CrContactos() {
    }

    public CrContactos(Integer idContacto) {
        this.idContacto = idContacto;
    }

    public CrContactos(Integer idContacto, long numContacto) {
        this.idContacto = idContacto;
        this.numContacto = numContacto;
    }

    public Integer getIdContacto() {
        return idContacto;
    }

    public void setIdContacto(Integer idContacto) {
        this.idContacto = idContacto;
    }

    public long getNumContacto() {
        return numContacto;
    }

    public void setNumContacto(long numContacto) {
        this.numContacto = numContacto;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getCodHabilitacionSede() {
        return codHabilitacionSede;
    }

    public void setCodHabilitacionSede(String codHabilitacionSede) {
        this.codHabilitacionSede = codHabilitacionSede;
    }

    public String getNumAutorizacion() {
        return numAutorizacion;
    }

    public void setNumAutorizacion(String numAutorizacion) {
        this.numAutorizacion = numAutorizacion;
    }

    public String getOtraIps() {
        return otraIps;
    }

    public void setOtraIps(String otraIps) {
        this.otraIps = otraIps;
    }

    public String getNomQuienReporta() {
        return nomQuienReporta;
    }

    public void setNomQuienReporta(String nomQuienReporta) {
        this.nomQuienReporta = nomQuienReporta;
    }

    public String getCodMunicipioReporte() {
        return codMunicipioReporte;
    }

    public void setCodMunicipioReporte(String codMunicipioReporte) {
        this.codMunicipioReporte = codMunicipioReporte;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getVinculo() {
        return vinculo;
    }

    public void setVinculo(String vinculo) {
        this.vinculo = vinculo;
    }

    public Date getFecEvento() {
        return fecEvento;
    }

    public void setFecEvento(Date fecEvento) {
        this.fecEvento = fecEvento;
    }

    public String getEstadoRemision() {
        return estadoRemision;
    }

    public void setEstadoRemision(String estadoRemision) {
        this.estadoRemision = estadoRemision;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public Date getFecLlamada() {
        return fecLlamada;
    }

    public void setFecLlamada(Date fecLlamada) {
        this.fecLlamada = fecLlamada;
    }

    public String getRemisionPertinente() {
        return remisionPertinente;
    }

    public void setRemisionPertinente(String remisionPertinente) {
        this.remisionPertinente = remisionPertinente;
    }

    public String getRemisionElectiva() {
        return remisionElectiva;
    }

    public void setRemisionElectiva(String remisionElectiva) {
        this.remisionElectiva = remisionElectiva;
    }

    public String getRemisionOportuna() {
        return remisionOportuna;
    }

    public void setRemisionOportuna(String remisionOportuna) {
        this.remisionOportuna = remisionOportuna;
    }

    public String getRemisionCompleta() {
        return remisionCompleta;
    }

    public void setRemisionCompleta(String remisionCompleta) {
        this.remisionCompleta = remisionCompleta;
    }

    @XmlTransient
    public List<CrContactosFallidos> getCrContactosFallidosList() {
        return crContactosFallidosList;
    }

    public void setCrContactosFallidosList(List<CrContactosFallidos> crContactosFallidosList) {
        this.crContactosFallidosList = crContactosFallidosList;
    }

    @XmlTransient
    public List<CrAcciones> getCrAccionesList() {
        return crAccionesList;
    }

    public void setCrAccionesList(List<CrAcciones> crAccionesList) {
        this.crAccionesList = crAccionesList;
    }

    public CoIpsSedes getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(CoIpsSedes idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    public AuAnexo4 getIdAnexo4() {
        return idAnexo4;
    }

    public void setIdAnexo4(AuAnexo4 idAnexo4) {
        this.idAnexo4 = idAnexo4;
    }

    public MaMunicipios getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(MaMunicipios idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public AfAfiliados getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(AfAfiliados idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    @XmlTransient
    public List<CrContactosAnexos> getCrContactosAnexosList() {
        return crContactosAnexosList;
    }

    public void setCrContactosAnexosList(List<CrContactosAnexos> crContactosAnexosList) {
        this.crContactosAnexosList = crContactosAnexosList;
    }

    @XmlTransient
    public List<CrContactosDatosClinicos> getCrContactosDatosClinicosList() {
        return crContactosDatosClinicosList;
    }

    public void setCrContactosDatosClinicosList(List<CrContactosDatosClinicos> crContactosDatosClinicosList) {
        this.crContactosDatosClinicosList = crContactosDatosClinicosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idContacto != null ? idContacto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CrContactos)) {
            return false;
        }
        CrContactos other = (CrContactos) object;
        if ((this.idContacto == null && other.idContacto != null) || (this.idContacto != null && !this.idContacto.equals(other.idContacto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CrContactos[ idContacto=" + idContacto + " ]";
    }
    
}
