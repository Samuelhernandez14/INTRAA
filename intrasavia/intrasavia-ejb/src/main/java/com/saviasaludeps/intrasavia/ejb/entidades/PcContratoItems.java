/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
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
@Table(name = "pc_contrato_items")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PcContratoItems.findAll", query = "SELECT p FROM PcContratoItems p"),
    @NamedQuery(name = "PcContratoItems.findById", query = "SELECT p FROM PcContratoItems p WHERE p.id = :id"),
    @NamedQuery(name = "PcContratoItems.findByTipo", query = "SELECT p FROM PcContratoItems p WHERE p.tipo = :tipo"),
    @NamedQuery(name = "PcContratoItems.findByNombre", query = "SELECT p FROM PcContratoItems p WHERE p.nombre = :nombre"),
    @NamedQuery(name = "PcContratoItems.findByDescripcion", query = "SELECT p FROM PcContratoItems p WHERE p.descripcion = :descripcion")})
public class PcContratoItems implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo")
    private int tipo;
    @Size(max = 256)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 4096)
    @Column(name = "descripcion")
    private String descripcion;
    @JoinColumn(name = "pc_contrato_historicos_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private PcContratoHistoricos pcContratoHistoricosId;

    public PcContratoItems() {
    }

    public PcContratoItems(Integer id) {
        this.id = id;
    }

    public PcContratoItems(Integer id, int tipo, String descripcion) {
        this.id = id;
        this.tipo = tipo;
        this.descripcion = descripcion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public PcContratoHistoricos getPcContratoHistoricosId() {
        return pcContratoHistoricosId;
    }

    public void setPcContratoHistoricosId(PcContratoHistoricos pcContratoHistoricosId) {
        this.pcContratoHistoricosId = pcContratoHistoricosId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PcContratoItems)) {
            return false;
        }
        PcContratoItems other = (PcContratoItems) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.PcContratoItems[ id=" + id + " ]";
    }
    
}
