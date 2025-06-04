/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.List;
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
@Table(name = "ws_externo_servicios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "WsExternoServicios.findAll", query = "SELECT w FROM WsExternoServicios w"),
    @NamedQuery(name = "WsExternoServicios.findById", query = "SELECT w FROM WsExternoServicios w WHERE w.id = :id"),
    @NamedQuery(name = "WsExternoServicios.findByNombre", query = "SELECT w FROM WsExternoServicios w WHERE w.nombre = :nombre"),
    @NamedQuery(name = "WsExternoServicios.findByTipo", query = "SELECT w FROM WsExternoServicios w WHERE w.tipo = :tipo")})
public class WsExternoServicios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo")
    private int tipo;
    @JoinColumn(name = "bases_datos_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private BasesDatos basesDatosId;
    @JoinColumn(name = "ws_externo_usuarios_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private WsExternoUsuarios wsExternoUsuariosId;
    @OneToMany(mappedBy = "wsExternoServiciosId", fetch = FetchType.LAZY)
    private List<WsServicios> wsServiciosList;
    @OneToMany(mappedBy = "wsExternoServiciosIdCont", fetch = FetchType.LAZY)
    private List<WsServicios> wsServiciosList1;

    public WsExternoServicios() {
    }

    public WsExternoServicios(Integer id) {
        this.id = id;
    }

    public WsExternoServicios(Integer id, String nombre, int tipo) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public BasesDatos getBasesDatosId() {
        return basesDatosId;
    }

    public void setBasesDatosId(BasesDatos basesDatosId) {
        this.basesDatosId = basesDatosId;
    }

    public WsExternoUsuarios getWsExternoUsuariosId() {
        return wsExternoUsuariosId;
    }

    public void setWsExternoUsuariosId(WsExternoUsuarios wsExternoUsuariosId) {
        this.wsExternoUsuariosId = wsExternoUsuariosId;
    }

    @XmlTransient
    public List<WsServicios> getWsServiciosList() {
        return wsServiciosList;
    }

    public void setWsServiciosList(List<WsServicios> wsServiciosList) {
        this.wsServiciosList = wsServiciosList;
    }

    @XmlTransient
    public List<WsServicios> getWsServiciosList1() {
        return wsServiciosList1;
    }

    public void setWsServiciosList1(List<WsServicios> wsServiciosList1) {
        this.wsServiciosList1 = wsServiciosList1;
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
        if (!(object instanceof WsExternoServicios)) {
            return false;
        }
        WsExternoServicios other = (WsExternoServicios) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.WsExternoServicios[ id=" + id + " ]";
    }
    
}
