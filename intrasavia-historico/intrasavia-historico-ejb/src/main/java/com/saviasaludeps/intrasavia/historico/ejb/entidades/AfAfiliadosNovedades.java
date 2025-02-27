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
@Table(name = "af_afiliados_novedades")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfAfiliadosNovedades.findAll", query = "SELECT a FROM AfAfiliadosNovedades a"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByIdAfAfiliadosNovedades", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.idAfAfiliadosNovedades = :idAfAfiliadosNovedades"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByContratoAfil", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByEstNovedad", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.estNovedad = :estNovedad"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByFecNovedad", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.fecNovedad = :fecNovedad"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByNomUsuario", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.nomUsuario = :nomUsuario"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByNuevoValor", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.nuevoValor = :nuevoValor"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByAntiguoValor", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.antiguoValor = :antiguoValor"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByObsNovedad", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.obsNovedad = :obsNovedad"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByFecAfiliacion", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.fecAfiliacion = :fecAfiliacion"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByFecCarnetizado", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.fecCarnetizado = :fecCarnetizado"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByFecRetiro", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.fecRetiro = :fecRetiro"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByContratoMunicipio", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.contratoMunicipio = :contratoMunicipio"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByFecActivacion", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.fecActivacion = :fecActivacion"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByFecRadicacion", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.fecRadicacion = :fecRadicacion"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByIdMaTipoAnexo", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.idMaTipoAnexo = :idMaTipoAnexo"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByMigSomos", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.migSomos = :migSomos"),
    @NamedQuery(name = "AfAfiliadosNovedades.findByNovedad", query = "SELECT a FROM AfAfiliadosNovedades a WHERE a.novedad = :novedad")})
public class AfAfiliadosNovedades implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_af_afiliados_novedades")
    private Integer idAfAfiliadosNovedades;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "est_novedad")
    private String estNovedad;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_novedad")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecNovedad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_usuario")
    private String nomUsuario;
    @Size(max = 500)
    @Column(name = "nuevo_valor")
    private String nuevoValor;
    @Size(max = 500)
    @Column(name = "antiguo_valor")
    private String antiguoValor;
    @Size(max = 255)
    @Column(name = "obs_novedad")
    private String obsNovedad;
    @Column(name = "fec_afiliacion")
    @Temporal(TemporalType.DATE)
    private Date fecAfiliacion;
    @Column(name = "fec_carnetizado")
    @Temporal(TemporalType.DATE)
    private Date fecCarnetizado;
    @Column(name = "fec_retiro")
    @Temporal(TemporalType.DATE)
    private Date fecRetiro;
    @Size(max = 20)
    @Column(name = "contrato_municipio")
    private String contratoMunicipio;
    @Column(name = "fec_activacion")
    @Temporal(TemporalType.DATE)
    private Date fecActivacion;
    @Column(name = "fec_radicacion")
    @Temporal(TemporalType.DATE)
    private Date fecRadicacion;
    @Column(name = "id_ma_tipo_anexo")
    private Integer idMaTipoAnexo;
    @Size(max = 2)
    @Column(name = "mig_somos")
    private String migSomos;
    @Size(max = 100)
    @Column(name = "novedad")
    private String novedad;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne(fetch = FetchType.LAZY)
    private AfAfiliados idAfiliado;
    @JoinColumn(name = "id_ma_novedades_afiliaciones", referencedColumnName = "id_ma_novedades_afiliaciones")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaNovedadesAfiliaciones idMaNovedadesAfiliaciones;

    public AfAfiliadosNovedades() {
    }

    public AfAfiliadosNovedades(Integer idAfAfiliadosNovedades) {
        this.idAfAfiliadosNovedades = idAfAfiliadosNovedades;
    }

    public AfAfiliadosNovedades(Integer idAfAfiliadosNovedades, String contratoAfil, String estNovedad, Date fecNovedad, String nomUsuario) {
        this.idAfAfiliadosNovedades = idAfAfiliadosNovedades;
        this.contratoAfil = contratoAfil;
        this.estNovedad = estNovedad;
        this.fecNovedad = fecNovedad;
        this.nomUsuario = nomUsuario;
    }

    public Integer getIdAfAfiliadosNovedades() {
        return idAfAfiliadosNovedades;
    }

    public void setIdAfAfiliadosNovedades(Integer idAfAfiliadosNovedades) {
        this.idAfAfiliadosNovedades = idAfAfiliadosNovedades;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getEstNovedad() {
        return estNovedad;
    }

    public void setEstNovedad(String estNovedad) {
        this.estNovedad = estNovedad;
    }

    public Date getFecNovedad() {
        return fecNovedad;
    }

    public void setFecNovedad(Date fecNovedad) {
        this.fecNovedad = fecNovedad;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public String getNuevoValor() {
        return nuevoValor;
    }

    public void setNuevoValor(String nuevoValor) {
        this.nuevoValor = nuevoValor;
    }

    public String getAntiguoValor() {
        return antiguoValor;
    }

    public void setAntiguoValor(String antiguoValor) {
        this.antiguoValor = antiguoValor;
    }

    public String getObsNovedad() {
        return obsNovedad;
    }

    public void setObsNovedad(String obsNovedad) {
        this.obsNovedad = obsNovedad;
    }

    public Date getFecAfiliacion() {
        return fecAfiliacion;
    }

    public void setFecAfiliacion(Date fecAfiliacion) {
        this.fecAfiliacion = fecAfiliacion;
    }

    public Date getFecCarnetizado() {
        return fecCarnetizado;
    }

    public void setFecCarnetizado(Date fecCarnetizado) {
        this.fecCarnetizado = fecCarnetizado;
    }

    public Date getFecRetiro() {
        return fecRetiro;
    }

    public void setFecRetiro(Date fecRetiro) {
        this.fecRetiro = fecRetiro;
    }

    public String getContratoMunicipio() {
        return contratoMunicipio;
    }

    public void setContratoMunicipio(String contratoMunicipio) {
        this.contratoMunicipio = contratoMunicipio;
    }

    public Date getFecActivacion() {
        return fecActivacion;
    }

    public void setFecActivacion(Date fecActivacion) {
        this.fecActivacion = fecActivacion;
    }

    public Date getFecRadicacion() {
        return fecRadicacion;
    }

    public void setFecRadicacion(Date fecRadicacion) {
        this.fecRadicacion = fecRadicacion;
    }

    public Integer getIdMaTipoAnexo() {
        return idMaTipoAnexo;
    }

    public void setIdMaTipoAnexo(Integer idMaTipoAnexo) {
        this.idMaTipoAnexo = idMaTipoAnexo;
    }

    public String getMigSomos() {
        return migSomos;
    }

    public void setMigSomos(String migSomos) {
        this.migSomos = migSomos;
    }

    public String getNovedad() {
        return novedad;
    }

    public void setNovedad(String novedad) {
        this.novedad = novedad;
    }

    public AfAfiliados getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(AfAfiliados idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public MaNovedadesAfiliaciones getIdMaNovedadesAfiliaciones() {
        return idMaNovedadesAfiliaciones;
    }

    public void setIdMaNovedadesAfiliaciones(MaNovedadesAfiliaciones idMaNovedadesAfiliaciones) {
        this.idMaNovedadesAfiliaciones = idMaNovedadesAfiliaciones;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAfAfiliadosNovedades != null ? idAfAfiliadosNovedades.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfAfiliadosNovedades)) {
            return false;
        }
        AfAfiliadosNovedades other = (AfAfiliadosNovedades) object;
        if ((this.idAfAfiliadosNovedades == null && other.idAfAfiliadosNovedades != null) || (this.idAfAfiliadosNovedades != null && !this.idAfAfiliadosNovedades.equals(other.idAfAfiliadosNovedades))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliadosNovedades[ idAfAfiliadosNovedades=" + idAfAfiliadosNovedades + " ]";
    }
    
}
