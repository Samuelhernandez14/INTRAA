/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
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
public class MaDiagnostico implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String codDiagnostico;
    private String nomDiagnostico;
    private String codCategoria;
    private String asterisco;
    private String daga;
    private String estado;
    private Integer caInfantil;
    private List<AfAfiliadoAltoCosto> afAfiliadoAltoCostoList;

    public MaDiagnostico() {
        
    }



}
