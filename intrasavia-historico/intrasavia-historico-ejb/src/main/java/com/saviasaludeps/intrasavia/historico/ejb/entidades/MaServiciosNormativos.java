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
@Table(name = "ma_servicios_normativos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaServiciosNormativos.findAll", query = "SELECT m FROM MaServiciosNormativos m"),
    @NamedQuery(name = "MaServiciosNormativos.findByIdServicioNormativo", query = "SELECT m FROM MaServiciosNormativos m WHERE m.idServicioNormativo = :idServicioNormativo"),
    @NamedQuery(name = "MaServiciosNormativos.findByCodServicioNormativo", query = "SELECT m FROM MaServiciosNormativos m WHERE m.codServicioNormativo = :codServicioNormativo"),
    @NamedQuery(name = "MaServiciosNormativos.findByResol256", query = "SELECT m FROM MaServiciosNormativos m WHERE m.resol256 = :resol256"),
    @NamedQuery(name = "MaServiciosNormativos.findByRes019A2", query = "SELECT m FROM MaServiciosNormativos m WHERE m.res019A2 = :res019A2"),
    @NamedQuery(name = "MaServiciosNormativos.findByRes019A3", query = "SELECT m FROM MaServiciosNormativos m WHERE m.res019A3 = :res019A3"),
    @NamedQuery(name = "MaServiciosNormativos.findByRes019A4", query = "SELECT m FROM MaServiciosNormativos m WHERE m.res019A4 = :res019A4"),
    @NamedQuery(name = "MaServiciosNormativos.findByRes019A5", query = "SELECT m FROM MaServiciosNormativos m WHERE m.res019A5 = :res019A5"),
    @NamedQuery(name = "MaServiciosNormativos.findByRes019A6", query = "SELECT m FROM MaServiciosNormativos m WHERE m.res019A6 = :res019A6"),
    @NamedQuery(name = "MaServiciosNormativos.findByRes019A7", query = "SELECT m FROM MaServiciosNormativos m WHERE m.res019A7 = :res019A7"),
    @NamedQuery(name = "MaServiciosNormativos.findByRes019A9", query = "SELECT m FROM MaServiciosNormativos m WHERE m.res019A9 = :res019A9"),
    @NamedQuery(name = "MaServiciosNormativos.findByRes019A17", query = "SELECT m FROM MaServiciosNormativos m WHERE m.res019A17 = :res019A17"),
    @NamedQuery(name = "MaServiciosNormativos.findByRes019A11", query = "SELECT m FROM MaServiciosNormativos m WHERE m.res019A11 = :res019A11"),
    @NamedQuery(name = "MaServiciosNormativos.findByRes019A18", query = "SELECT m FROM MaServiciosNormativos m WHERE m.res019A18 = :res019A18")})
public class MaServiciosNormativos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_servicio_normativo")
    private Integer idServicioNormativo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "cod_servicio_normativo")
    private String codServicioNormativo;
    @Column(name = "resol_256")
    private Integer resol256;
    @Column(name = "res019_a2")
    private Integer res019A2;
    @Column(name = "res019_a3")
    private Integer res019A3;
    @Column(name = "res019_a4")
    private Integer res019A4;
    @Column(name = "res019_a5")
    private Integer res019A5;
    @Column(name = "res019_a6")
    private Integer res019A6;
    @Column(name = "res019_a7")
    private Integer res019A7;
    @Column(name = "res019_a9")
    private Integer res019A9;
    @Column(name = "res019_a17")
    private Integer res019A17;
    @Column(name = "res019_a11")
    private Integer res019A11;
    @Column(name = "res019_a18")
    private Integer res019A18;

    public MaServiciosNormativos() {
    }

    public MaServiciosNormativos(Integer idServicioNormativo) {
        this.idServicioNormativo = idServicioNormativo;
    }

    public MaServiciosNormativos(Integer idServicioNormativo, String codServicioNormativo) {
        this.idServicioNormativo = idServicioNormativo;
        this.codServicioNormativo = codServicioNormativo;
    }

    public Integer getIdServicioNormativo() {
        return idServicioNormativo;
    }

    public void setIdServicioNormativo(Integer idServicioNormativo) {
        this.idServicioNormativo = idServicioNormativo;
    }

    public String getCodServicioNormativo() {
        return codServicioNormativo;
    }

    public void setCodServicioNormativo(String codServicioNormativo) {
        this.codServicioNormativo = codServicioNormativo;
    }

    public Integer getResol256() {
        return resol256;
    }

    public void setResol256(Integer resol256) {
        this.resol256 = resol256;
    }

    public Integer getRes019A2() {
        return res019A2;
    }

    public void setRes019A2(Integer res019A2) {
        this.res019A2 = res019A2;
    }

    public Integer getRes019A3() {
        return res019A3;
    }

    public void setRes019A3(Integer res019A3) {
        this.res019A3 = res019A3;
    }

    public Integer getRes019A4() {
        return res019A4;
    }

    public void setRes019A4(Integer res019A4) {
        this.res019A4 = res019A4;
    }

    public Integer getRes019A5() {
        return res019A5;
    }

    public void setRes019A5(Integer res019A5) {
        this.res019A5 = res019A5;
    }

    public Integer getRes019A6() {
        return res019A6;
    }

    public void setRes019A6(Integer res019A6) {
        this.res019A6 = res019A6;
    }

    public Integer getRes019A7() {
        return res019A7;
    }

    public void setRes019A7(Integer res019A7) {
        this.res019A7 = res019A7;
    }

    public Integer getRes019A9() {
        return res019A9;
    }

    public void setRes019A9(Integer res019A9) {
        this.res019A9 = res019A9;
    }

    public Integer getRes019A17() {
        return res019A17;
    }

    public void setRes019A17(Integer res019A17) {
        this.res019A17 = res019A17;
    }

    public Integer getRes019A11() {
        return res019A11;
    }

    public void setRes019A11(Integer res019A11) {
        this.res019A11 = res019A11;
    }

    public Integer getRes019A18() {
        return res019A18;
    }

    public void setRes019A18(Integer res019A18) {
        this.res019A18 = res019A18;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idServicioNormativo != null ? idServicioNormativo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaServiciosNormativos)) {
            return false;
        }
        MaServiciosNormativos other = (MaServiciosNormativos) object;
        if ((this.idServicioNormativo == null && other.idServicioNormativo != null) || (this.idServicioNormativo != null && !this.idServicioNormativo.equals(other.idServicioNormativo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaServiciosNormativos[ idServicioNormativo=" + idServicioNormativo + " ]";
    }
    
}
