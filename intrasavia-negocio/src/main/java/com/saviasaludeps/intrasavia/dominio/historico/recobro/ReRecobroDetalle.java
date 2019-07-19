/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico.recobro;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Fabian Coronel
 */
public class ReRecobroDetalle implements Serializable{

    private static final long serialVersionUID = 1L;
    private Integer id;
    private long numRadica;
    private int item;
    private String tipoRecobro;
    private String origenRecobro;
    private Long porcRecobro;
    private String nitIps;
    private String razonSocial;
    private String patologiaAltoCosto;
    private ReRecobro ReRecobro;

    public ReRecobroDetalle() {
    }

    public ReRecobroDetalle(Integer id) {
        this.id = id;
    }

    public ReRecobroDetalle(Integer id, long numRadica, int item, String tipoRecobro) {
        this.id = id;
        this.numRadica = numRadica;
        this.item = item;
        this.tipoRecobro = tipoRecobro;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public long getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(long numRadica) {
        this.numRadica = numRadica;
    }

    public int getItem() {
        return item;
    }

    public void setItem(int item) {
        this.item = item;
    }

    public String getTipoRecobro() {
        return tipoRecobro;
    }

    public void setTipoRecobro(String tipoRecobro) {
        this.tipoRecobro = tipoRecobro;
    }

    public String getOrigenRecobro() {
        return origenRecobro;
    }

    public void setOrigenRecobro(String origenRecobro) {
        this.origenRecobro = origenRecobro;
    }

    public Long getPorcRecobro() {
        return porcRecobro;
    }

    public void setPorcRecobro(Long porcRecobro) {
        this.porcRecobro = porcRecobro;
    }

    public String getNitIps() {
        return nitIps;
    }

    public void setNitIps(String nitIps) {
        this.nitIps = nitIps;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getPatologiaAltoCosto() {
        return patologiaAltoCosto;
    }

    public void setPatologiaAltoCosto(String patologiaAltoCosto) {
        this.patologiaAltoCosto = patologiaAltoCosto;
    }

    public ReRecobro getReRecobro() {
        return ReRecobro;
    }

    public void setReRecobro(ReRecobro ReRecobro) {
        this.ReRecobro = ReRecobro;
    }

    @Override
    public String toString() {
        return "ReRecobroDetalle{" + "id=" + id + ", numRadica=" + numRadica + ", item=" + item + ", tipoRecobro=" + tipoRecobro + ", origenRecobro=" + origenRecobro + ", porcRecobro=" + porcRecobro + ", nitIps=" + nitIps + ", razonSocial=" + razonSocial + ", patologiaAltoCosto=" + patologiaAltoCosto + ", ReRecobro=" + ReRecobro + '}';
    }

}
