/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import java.io.Serializable;
import java.math.BigDecimal;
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
public class AfAfiliadoPlan implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String contratoAfil;
    private String nomRegional;
    private String equ1149Estadoafil;
    private String descEstadoAfiliado;
    private String codHabilitacionIpsPrimaria;
    private String descCausa;
    private String codEps;
    private String entidadPensional;
    private String entidadAnterior;
    private String tipoUsuario;
    private String tipoContratoAfiliado;
    private String tipoAfiliado;
    private BigDecimal ingBaseCotizacion;
    private String parentesco;
    private String fechaAfiliacionEps;
    private Long tiempoAfil;
    private Long descuentoAfil;
    private String origenAfiliado;
    private String afiliadoMayor18Anios;
    private String modeloLiquidacion;
    private String modalidadDeCobro;
    private String subsidioParcial;
    private String obs;
    private String existeEnBdua;
    private String afiliadoAsociado;
    private Date fecVencimiento;
    private Date fecRegistroSistema;
    private Date fecRetiro;
    private Date fecActivacion;
    private Date fecVerificacion;
    private AfAfiliado afiliado;

    public AfAfiliadoPlan() {
    }

   

    
}
