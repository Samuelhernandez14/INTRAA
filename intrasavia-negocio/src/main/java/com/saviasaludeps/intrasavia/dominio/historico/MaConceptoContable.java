/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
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
 * @author Fabian Coronel
 */
public class MaConceptoContable extends Auditoria{

    private static final long serialVersionUID = 1L;
    private Integer id;
    private int codConceptoContable;
    private String nomConceptoContable;
    private List<ReConciliacionRecobroDetalle> reConciliacionRecobrosDetallesList;

    public MaConceptoContable() {
    }

    public MaConceptoContable(Integer id) {
        this.id = id;
    }

    public MaConceptoContable(Integer id, int codConceptoContable, String nomConceptoContable) {
        this.id = id;
        this.codConceptoContable = codConceptoContable;
        this.nomConceptoContable = nomConceptoContable;
    }

    public Integer getIdConceptoContable() {
        return id;
    }

    public void setIdConceptoContable(Integer id) {
        this.id = id;
    }

    public int getCodConceptoContable() {
        return codConceptoContable;
    }

    public void setCodConceptoContable(int codConceptoContable) {
        this.codConceptoContable = codConceptoContable;
    }

    public String getNomConceptoContable() {
        return nomConceptoContable;
    }

    public void setNomConceptoContable(String nomConceptoContable) {
        this.nomConceptoContable = nomConceptoContable;
    }

    public List<ReConciliacionRecobroDetalle> getReConciliacionRecobrosDetallesList() {
        return reConciliacionRecobrosDetallesList;
    }

    public void setReConciliacionRecobrosDetallesList(List<ReConciliacionRecobroDetalle> reConciliacionRecobrosDetallesList) {
        this.reConciliacionRecobrosDetallesList = reConciliacionRecobrosDetallesList;
    }

    @Override
    public String toString() {
        return "MaConceptoContable{" + "id=" + id + ", codConceptoContable=" + codConceptoContable + ", nomConceptoContable=" + nomConceptoContable + ", reConciliacionRecobrosDetallesList=" + reConciliacionRecobrosDetallesList + '}';
    }
    
}
