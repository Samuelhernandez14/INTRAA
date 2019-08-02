/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author Fabian Coronel
 */
public class AfAfiliadoPortabilidad implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String contratoAfil;
    private String codIps;
    private String nomIps;
    private String descPortabilidad;
    private Integer periodo;
    private Integer prorroga;
    private Date fecSolicitud;
    private Date fecIngreso;
    private String obsPortabilidad;
    private String codMunicipioPortabilidad;
    private String medioComunicacion;
    private String estadoTramite;
    private String telContacto;
    private String tel2Contacto;
    private String email;
    private String acudiente;
    private AfAfiliado Afiliado;

    public AfAfiliadoPortabilidad() {
    }

    
}
