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
@Table(name = "cm_homolo_medicamentos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmHomoloMedicamentos.findAll", query = "SELECT c FROM CmHomoloMedicamentos c"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByIdHomoloMedicamento", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.idHomoloMedicamento = :idHomoloMedicamento"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByCodServicio", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.codServicio = :codServicio"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByCodGrupo", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.codGrupo = :codGrupo"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByExpediente", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.expediente = :expediente"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByConsecutivo", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.consecutivo = :consecutivo"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByAtc", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.atc = :atc"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByCodigoInvima", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.codigoInvima = :codigoInvima"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByComercial", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.comercial = :comercial"),
    @NamedQuery(name = "CmHomoloMedicamentos.findBySustanciaMedicamento", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.sustanciaMedicamento = :sustanciaMedicamento"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByVigenciaRegistroInvima", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.vigenciaRegistroInvima = :vigenciaRegistroInvima"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByNomMedicamento", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.nomMedicamento = :nomMedicamento"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByPresentacion", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.presentacion = :presentacion"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByFormaFarmaceutica", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.formaFarmaceutica = :formaFarmaceutica"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByConcentracion", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.concentracion = :concentracion"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByViaAdministracion", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.viaAdministracion = :viaAdministracion"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByUnidMedida", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.unidMedida = :unidMedida"),
    @NamedQuery(name = "CmHomoloMedicamentos.findByCantUm", query = "SELECT c FROM CmHomoloMedicamentos c WHERE c.cantUm = :cantUm")})
public class CmHomoloMedicamentos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_homolo_medicamento")
    private Integer idHomoloMedicamento;
    @Size(max = 18)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Size(max = 18)
    @Column(name = "cod_grupo")
    private String codGrupo;
    @Size(max = 10)
    @Column(name = "expediente")
    private String expediente;
    @Size(max = 3)
    @Column(name = "consecutivo")
    private String consecutivo;
    @Size(max = 10)
    @Column(name = "atc")
    private String atc;
    @Size(max = 50)
    @Column(name = "codigo_invima")
    private String codigoInvima;
    @Size(max = 2)
    @Column(name = "comercial")
    private String comercial;
    @Size(max = 2)
    @Column(name = "sustancia_medicamento")
    private String sustanciaMedicamento;
    @Size(max = 10)
    @Column(name = "vigencia_registro_invima")
    private String vigenciaRegistroInvima;
    @Size(max = 500)
    @Column(name = "nom_medicamento")
    private String nomMedicamento;
    @Size(max = 50)
    @Column(name = "presentacion")
    private String presentacion;
    @Size(max = 200)
    @Column(name = "forma_farmaceutica")
    private String formaFarmaceutica;
    @Size(max = 100)
    @Column(name = "concentracion")
    private String concentracion;
    @Size(max = 100)
    @Column(name = "via_administracion")
    private String viaAdministracion;
    @Size(max = 2)
    @Column(name = "unid_medida")
    private String unidMedida;
    @Size(max = 20)
    @Column(name = "cant_um")
    private String cantUm;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServicios idServicio;

    public CmHomoloMedicamentos() {
    }

    public CmHomoloMedicamentos(Integer idHomoloMedicamento) {
        this.idHomoloMedicamento = idHomoloMedicamento;
    }

    public Integer getIdHomoloMedicamento() {
        return idHomoloMedicamento;
    }

    public void setIdHomoloMedicamento(Integer idHomoloMedicamento) {
        this.idHomoloMedicamento = idHomoloMedicamento;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(String codGrupo) {
        this.codGrupo = codGrupo;
    }

    public String getExpediente() {
        return expediente;
    }

    public void setExpediente(String expediente) {
        this.expediente = expediente;
    }

    public String getConsecutivo() {
        return consecutivo;
    }

    public void setConsecutivo(String consecutivo) {
        this.consecutivo = consecutivo;
    }

    public String getAtc() {
        return atc;
    }

    public void setAtc(String atc) {
        this.atc = atc;
    }

    public String getCodigoInvima() {
        return codigoInvima;
    }

    public void setCodigoInvima(String codigoInvima) {
        this.codigoInvima = codigoInvima;
    }

    public String getComercial() {
        return comercial;
    }

    public void setComercial(String comercial) {
        this.comercial = comercial;
    }

    public String getSustanciaMedicamento() {
        return sustanciaMedicamento;
    }

    public void setSustanciaMedicamento(String sustanciaMedicamento) {
        this.sustanciaMedicamento = sustanciaMedicamento;
    }

    public String getVigenciaRegistroInvima() {
        return vigenciaRegistroInvima;
    }

    public void setVigenciaRegistroInvima(String vigenciaRegistroInvima) {
        this.vigenciaRegistroInvima = vigenciaRegistroInvima;
    }

    public String getNomMedicamento() {
        return nomMedicamento;
    }

    public void setNomMedicamento(String nomMedicamento) {
        this.nomMedicamento = nomMedicamento;
    }

    public String getPresentacion() {
        return presentacion;
    }

    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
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

    public String getViaAdministracion() {
        return viaAdministracion;
    }

    public void setViaAdministracion(String viaAdministracion) {
        this.viaAdministracion = viaAdministracion;
    }

    public String getUnidMedida() {
        return unidMedida;
    }

    public void setUnidMedida(String unidMedida) {
        this.unidMedida = unidMedida;
    }

    public String getCantUm() {
        return cantUm;
    }

    public void setCantUm(String cantUm) {
        this.cantUm = cantUm;
    }

    public MaServicios getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(MaServicios idServicio) {
        this.idServicio = idServicio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idHomoloMedicamento != null ? idHomoloMedicamento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmHomoloMedicamentos)) {
            return false;
        }
        CmHomoloMedicamentos other = (CmHomoloMedicamentos) object;
        if ((this.idHomoloMedicamento == null && other.idHomoloMedicamento != null) || (this.idHomoloMedicamento != null && !this.idHomoloMedicamento.equals(other.idHomoloMedicamento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmHomoloMedicamentos[ idHomoloMedicamento=" + idHomoloMedicamento + " ]";
    }
    
}
