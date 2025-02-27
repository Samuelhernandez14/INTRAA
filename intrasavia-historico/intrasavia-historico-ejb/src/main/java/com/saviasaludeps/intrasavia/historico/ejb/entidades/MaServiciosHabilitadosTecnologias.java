/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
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
@Table(name = "ma_servicios_habilitados_tecnologias")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaServiciosHabilitadosTecnologias.findAll", query = "SELECT m FROM MaServiciosHabilitadosTecnologias m"),
    @NamedQuery(name = "MaServiciosHabilitadosTecnologias.findByIdServicioHabilitadoTecnologia", query = "SELECT m FROM MaServiciosHabilitadosTecnologias m WHERE m.idServicioHabilitadoTecnologia = :idServicioHabilitadoTecnologia"),
    @NamedQuery(name = "MaServiciosHabilitadosTecnologias.findByCodHabilitacionIps", query = "SELECT m FROM MaServiciosHabilitadosTecnologias m WHERE m.codHabilitacionIps = :codHabilitacionIps"),
    @NamedQuery(name = "MaServiciosHabilitadosTecnologias.findByCodTecnologia", query = "SELECT m FROM MaServiciosHabilitadosTecnologias m WHERE m.codTecnologia = :codTecnologia"),
    @NamedQuery(name = "MaServiciosHabilitadosTecnologias.findByNomTecnologia", query = "SELECT m FROM MaServiciosHabilitadosTecnologias m WHERE m.nomTecnologia = :nomTecnologia"),
    @NamedQuery(name = "MaServiciosHabilitadosTecnologias.findByCodGrupo", query = "SELECT m FROM MaServiciosHabilitadosTecnologias m WHERE m.codGrupo = :codGrupo"),
    @NamedQuery(name = "MaServiciosHabilitadosTecnologias.findByCodServicioHabilitado", query = "SELECT m FROM MaServiciosHabilitadosTecnologias m WHERE m.codServicioHabilitado = :codServicioHabilitado"),
    @NamedQuery(name = "MaServiciosHabilitadosTecnologias.findByNomServicioHabilitado", query = "SELECT m FROM MaServiciosHabilitadosTecnologias m WHERE m.nomServicioHabilitado = :nomServicioHabilitado")})
public class MaServiciosHabilitadosTecnologias implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_servicio_habilitado_tecnologia")
    private Integer idServicioHabilitadoTecnologia;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_ips")
    private String codHabilitacionIps;
    @Size(max = 20)
    @Column(name = "cod_tecnologia")
    private String codTecnologia;
    @Size(max = 255)
    @Column(name = "nom_tecnologia")
    private String nomTecnologia;
    @Size(max = 20)
    @Column(name = "cod_grupo")
    private String codGrupo;
    @Column(name = "cod_servicio_habilitado")
    private Integer codServicioHabilitado;
    @Size(max = 100)
    @Column(name = "nom_servicio_habilitado")
    private String nomServicioHabilitado;

    public MaServiciosHabilitadosTecnologias() {
    }

    public MaServiciosHabilitadosTecnologias(Integer idServicioHabilitadoTecnologia) {
        this.idServicioHabilitadoTecnologia = idServicioHabilitadoTecnologia;
    }

    public Integer getIdServicioHabilitadoTecnologia() {
        return idServicioHabilitadoTecnologia;
    }

    public void setIdServicioHabilitadoTecnologia(Integer idServicioHabilitadoTecnologia) {
        this.idServicioHabilitadoTecnologia = idServicioHabilitadoTecnologia;
    }

    public String getCodHabilitacionIps() {
        return codHabilitacionIps;
    }

    public void setCodHabilitacionIps(String codHabilitacionIps) {
        this.codHabilitacionIps = codHabilitacionIps;
    }

    public String getCodTecnologia() {
        return codTecnologia;
    }

    public void setCodTecnologia(String codTecnologia) {
        this.codTecnologia = codTecnologia;
    }

    public String getNomTecnologia() {
        return nomTecnologia;
    }

    public void setNomTecnologia(String nomTecnologia) {
        this.nomTecnologia = nomTecnologia;
    }

    public String getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(String codGrupo) {
        this.codGrupo = codGrupo;
    }

    public Integer getCodServicioHabilitado() {
        return codServicioHabilitado;
    }

    public void setCodServicioHabilitado(Integer codServicioHabilitado) {
        this.codServicioHabilitado = codServicioHabilitado;
    }

    public String getNomServicioHabilitado() {
        return nomServicioHabilitado;
    }

    public void setNomServicioHabilitado(String nomServicioHabilitado) {
        this.nomServicioHabilitado = nomServicioHabilitado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idServicioHabilitadoTecnologia != null ? idServicioHabilitadoTecnologia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaServiciosHabilitadosTecnologias)) {
            return false;
        }
        MaServiciosHabilitadosTecnologias other = (MaServiciosHabilitadosTecnologias) object;
        if ((this.idServicioHabilitadoTecnologia == null && other.idServicioHabilitadoTecnologia != null) || (this.idServicioHabilitadoTecnologia != null && !this.idServicioHabilitadoTecnologia.equals(other.idServicioHabilitadoTecnologia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaServiciosHabilitadosTecnologias[ idServicioHabilitadoTecnologia=" + idServicioHabilitadoTecnologia + " ]";
    }
    
}
