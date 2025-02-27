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
@Table(name = "cm_rips_control")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmRipsControl.findAll", query = "SELECT c FROM CmRipsControl c"),
    @NamedQuery(name = "CmRipsControl.findByIdRipsControl", query = "SELECT c FROM CmRipsControl c WHERE c.idRipsControl = :idRipsControl"),
    @NamedQuery(name = "CmRipsControl.findByIdIpsSede", query = "SELECT c FROM CmRipsControl c WHERE c.idIpsSede = :idIpsSede"),
    @NamedQuery(name = "CmRipsControl.findByCodHabilitacionSede", query = "SELECT c FROM CmRipsControl c WHERE c.codHabilitacionSede = :codHabilitacionSede"),
    @NamedQuery(name = "CmRipsControl.findByArchivoControl", query = "SELECT c FROM CmRipsControl c WHERE c.archivoControl = :archivoControl"),
    @NamedQuery(name = "CmRipsControl.findByArchivoAf", query = "SELECT c FROM CmRipsControl c WHERE c.archivoAf = :archivoAf"),
    @NamedQuery(name = "CmRipsControl.findByArchivoUs", query = "SELECT c FROM CmRipsControl c WHERE c.archivoUs = :archivoUs"),
    @NamedQuery(name = "CmRipsControl.findByArchivoAd", query = "SELECT c FROM CmRipsControl c WHERE c.archivoAd = :archivoAd"),
    @NamedQuery(name = "CmRipsControl.findByArchivoAc", query = "SELECT c FROM CmRipsControl c WHERE c.archivoAc = :archivoAc"),
    @NamedQuery(name = "CmRipsControl.findByArchivoAp", query = "SELECT c FROM CmRipsControl c WHERE c.archivoAp = :archivoAp"),
    @NamedQuery(name = "CmRipsControl.findByArchivoAh", query = "SELECT c FROM CmRipsControl c WHERE c.archivoAh = :archivoAh"),
    @NamedQuery(name = "CmRipsControl.findByArchivoAu", query = "SELECT c FROM CmRipsControl c WHERE c.archivoAu = :archivoAu"),
    @NamedQuery(name = "CmRipsControl.findByArchivoAm", query = "SELECT c FROM CmRipsControl c WHERE c.archivoAm = :archivoAm"),
    @NamedQuery(name = "CmRipsControl.findByArchivoAt", query = "SELECT c FROM CmRipsControl c WHERE c.archivoAt = :archivoAt"),
    @NamedQuery(name = "CmRipsControl.findByArchivoAn", query = "SELECT c FROM CmRipsControl c WHERE c.archivoAn = :archivoAn"),
    @NamedQuery(name = "CmRipsControl.findByRegistrosAf", query = "SELECT c FROM CmRipsControl c WHERE c.registrosAf = :registrosAf"),
    @NamedQuery(name = "CmRipsControl.findByRegistrosUs", query = "SELECT c FROM CmRipsControl c WHERE c.registrosUs = :registrosUs"),
    @NamedQuery(name = "CmRipsControl.findByRegistrosAd", query = "SELECT c FROM CmRipsControl c WHERE c.registrosAd = :registrosAd"),
    @NamedQuery(name = "CmRipsControl.findByRegistrosAc", query = "SELECT c FROM CmRipsControl c WHERE c.registrosAc = :registrosAc"),
    @NamedQuery(name = "CmRipsControl.findByRegistrosAp", query = "SELECT c FROM CmRipsControl c WHERE c.registrosAp = :registrosAp"),
    @NamedQuery(name = "CmRipsControl.findByRegistrosAh", query = "SELECT c FROM CmRipsControl c WHERE c.registrosAh = :registrosAh"),
    @NamedQuery(name = "CmRipsControl.findByRegistrosAu", query = "SELECT c FROM CmRipsControl c WHERE c.registrosAu = :registrosAu"),
    @NamedQuery(name = "CmRipsControl.findByRegistrosAm", query = "SELECT c FROM CmRipsControl c WHERE c.registrosAm = :registrosAm"),
    @NamedQuery(name = "CmRipsControl.findByRegistrosAt", query = "SELECT c FROM CmRipsControl c WHERE c.registrosAt = :registrosAt"),
    @NamedQuery(name = "CmRipsControl.findByRegistrosAn", query = "SELECT c FROM CmRipsControl c WHERE c.registrosAn = :registrosAn"),
    @NamedQuery(name = "CmRipsControl.findByFecProceso", query = "SELECT c FROM CmRipsControl c WHERE c.fecProceso = :fecProceso"),
    @NamedQuery(name = "CmRipsControl.findByFecRegistro", query = "SELECT c FROM CmRipsControl c WHERE c.fecRegistro = :fecRegistro")})
public class CmRipsControl implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_rips_control")
    private Integer idRipsControl;
    @Column(name = "id_ips_sede")
    private Integer idIpsSede;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 13)
    @Column(name = "cod_habilitacion_sede")
    private String codHabilitacionSede;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "archivo_control")
    private String archivoControl;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "archivo_af")
    private String archivoAf;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "archivo_us")
    private String archivoUs;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "archivo_ad")
    private String archivoAd;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "archivo_ac")
    private String archivoAc;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "archivo_ap")
    private String archivoAp;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "archivo_ah")
    private String archivoAh;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "archivo_au")
    private String archivoAu;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "archivo_am")
    private String archivoAm;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "archivo_at")
    private String archivoAt;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 18)
    @Column(name = "archivo_an")
    private String archivoAn;
    @Basic(optional = false)
    @NotNull
    @Column(name = "registros_af")
    private int registrosAf;
    @Basic(optional = false)
    @NotNull
    @Column(name = "registros_us")
    private int registrosUs;
    @Basic(optional = false)
    @NotNull
    @Column(name = "registros_ad")
    private int registrosAd;
    @Basic(optional = false)
    @NotNull
    @Column(name = "registros_ac")
    private int registrosAc;
    @Basic(optional = false)
    @NotNull
    @Column(name = "registros_ap")
    private int registrosAp;
    @Basic(optional = false)
    @NotNull
    @Column(name = "registros_ah")
    private int registrosAh;
    @Basic(optional = false)
    @NotNull
    @Column(name = "registros_au")
    private int registrosAu;
    @Basic(optional = false)
    @NotNull
    @Column(name = "registros_am")
    private int registrosAm;
    @Basic(optional = false)
    @NotNull
    @Column(name = "registros_at")
    private int registrosAt;
    @Basic(optional = false)
    @NotNull
    @Column(name = "registros_an")
    private int registrosAn;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_proceso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecProceso;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecRegistro;
    @JoinColumn(name = "id_rips_factura", referencedColumnName = "id_rips_factura")
    @ManyToOne(fetch = FetchType.LAZY)
    private CmRipsFacturas idRipsFactura;

    public CmRipsControl() {
    }

    public CmRipsControl(Integer idRipsControl) {
        this.idRipsControl = idRipsControl;
    }

    public CmRipsControl(Integer idRipsControl, String codHabilitacionSede, String archivoControl, String archivoAf, String archivoUs, String archivoAd, String archivoAc, String archivoAp, String archivoAh, String archivoAu, String archivoAm, String archivoAt, String archivoAn, int registrosAf, int registrosUs, int registrosAd, int registrosAc, int registrosAp, int registrosAh, int registrosAu, int registrosAm, int registrosAt, int registrosAn, Date fecProceso, Date fecRegistro) {
        this.idRipsControl = idRipsControl;
        this.codHabilitacionSede = codHabilitacionSede;
        this.archivoControl = archivoControl;
        this.archivoAf = archivoAf;
        this.archivoUs = archivoUs;
        this.archivoAd = archivoAd;
        this.archivoAc = archivoAc;
        this.archivoAp = archivoAp;
        this.archivoAh = archivoAh;
        this.archivoAu = archivoAu;
        this.archivoAm = archivoAm;
        this.archivoAt = archivoAt;
        this.archivoAn = archivoAn;
        this.registrosAf = registrosAf;
        this.registrosUs = registrosUs;
        this.registrosAd = registrosAd;
        this.registrosAc = registrosAc;
        this.registrosAp = registrosAp;
        this.registrosAh = registrosAh;
        this.registrosAu = registrosAu;
        this.registrosAm = registrosAm;
        this.registrosAt = registrosAt;
        this.registrosAn = registrosAn;
        this.fecProceso = fecProceso;
        this.fecRegistro = fecRegistro;
    }

    public Integer getIdRipsControl() {
        return idRipsControl;
    }

    public void setIdRipsControl(Integer idRipsControl) {
        this.idRipsControl = idRipsControl;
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

    public String getArchivoControl() {
        return archivoControl;
    }

    public void setArchivoControl(String archivoControl) {
        this.archivoControl = archivoControl;
    }

    public String getArchivoAf() {
        return archivoAf;
    }

    public void setArchivoAf(String archivoAf) {
        this.archivoAf = archivoAf;
    }

    public String getArchivoUs() {
        return archivoUs;
    }

    public void setArchivoUs(String archivoUs) {
        this.archivoUs = archivoUs;
    }

    public String getArchivoAd() {
        return archivoAd;
    }

    public void setArchivoAd(String archivoAd) {
        this.archivoAd = archivoAd;
    }

    public String getArchivoAc() {
        return archivoAc;
    }

    public void setArchivoAc(String archivoAc) {
        this.archivoAc = archivoAc;
    }

    public String getArchivoAp() {
        return archivoAp;
    }

    public void setArchivoAp(String archivoAp) {
        this.archivoAp = archivoAp;
    }

    public String getArchivoAh() {
        return archivoAh;
    }

    public void setArchivoAh(String archivoAh) {
        this.archivoAh = archivoAh;
    }

    public String getArchivoAu() {
        return archivoAu;
    }

    public void setArchivoAu(String archivoAu) {
        this.archivoAu = archivoAu;
    }

    public String getArchivoAm() {
        return archivoAm;
    }

    public void setArchivoAm(String archivoAm) {
        this.archivoAm = archivoAm;
    }

    public String getArchivoAt() {
        return archivoAt;
    }

    public void setArchivoAt(String archivoAt) {
        this.archivoAt = archivoAt;
    }

    public String getArchivoAn() {
        return archivoAn;
    }

    public void setArchivoAn(String archivoAn) {
        this.archivoAn = archivoAn;
    }

    public int getRegistrosAf() {
        return registrosAf;
    }

    public void setRegistrosAf(int registrosAf) {
        this.registrosAf = registrosAf;
    }

    public int getRegistrosUs() {
        return registrosUs;
    }

    public void setRegistrosUs(int registrosUs) {
        this.registrosUs = registrosUs;
    }

    public int getRegistrosAd() {
        return registrosAd;
    }

    public void setRegistrosAd(int registrosAd) {
        this.registrosAd = registrosAd;
    }

    public int getRegistrosAc() {
        return registrosAc;
    }

    public void setRegistrosAc(int registrosAc) {
        this.registrosAc = registrosAc;
    }

    public int getRegistrosAp() {
        return registrosAp;
    }

    public void setRegistrosAp(int registrosAp) {
        this.registrosAp = registrosAp;
    }

    public int getRegistrosAh() {
        return registrosAh;
    }

    public void setRegistrosAh(int registrosAh) {
        this.registrosAh = registrosAh;
    }

    public int getRegistrosAu() {
        return registrosAu;
    }

    public void setRegistrosAu(int registrosAu) {
        this.registrosAu = registrosAu;
    }

    public int getRegistrosAm() {
        return registrosAm;
    }

    public void setRegistrosAm(int registrosAm) {
        this.registrosAm = registrosAm;
    }

    public int getRegistrosAt() {
        return registrosAt;
    }

    public void setRegistrosAt(int registrosAt) {
        this.registrosAt = registrosAt;
    }

    public int getRegistrosAn() {
        return registrosAn;
    }

    public void setRegistrosAn(int registrosAn) {
        this.registrosAn = registrosAn;
    }

    public Date getFecProceso() {
        return fecProceso;
    }

    public void setFecProceso(Date fecProceso) {
        this.fecProceso = fecProceso;
    }

    public Date getFecRegistro() {
        return fecRegistro;
    }

    public void setFecRegistro(Date fecRegistro) {
        this.fecRegistro = fecRegistro;
    }

    public CmRipsFacturas getIdRipsFactura() {
        return idRipsFactura;
    }

    public void setIdRipsFactura(CmRipsFacturas idRipsFactura) {
        this.idRipsFactura = idRipsFactura;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idRipsControl != null ? idRipsControl.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmRipsControl)) {
            return false;
        }
        CmRipsControl other = (CmRipsControl) object;
        if ((this.idRipsControl == null && other.idRipsControl != null) || (this.idRipsControl != null && !this.idRipsControl.equals(other.idRipsControl))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmRipsControl[ idRipsControl=" + idRipsControl + " ]";
    }
    
}
