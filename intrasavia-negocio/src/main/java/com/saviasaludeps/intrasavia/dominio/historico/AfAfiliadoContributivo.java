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
public class AfAfiliadoContributivo implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String contratoAfil;
    private String tipoAfiliado;
    private String tipoTraslado;
    private String tipoCotizante;
    private String cotizantePrincipal;
    private String codTipoDocumentoAportante;
    private String documentoAportante;
    private Character digitoVerificacion;
    private String actividadEconomica;
    private String codTipoDocumentoCotizante;
    private String documentoCotizante;
    private String parentesco;
    private Date fecMovilidadContributivo;
    private String condicionBeneficiarioMayor18;
    private BigDecimal salario;
    private String estadoRegimenContributivo;
    private Integer codTipoDiscapacidad;
    private Float porcDiscapacidadContributivo;
    private Date fecMovilidadSubsidiado;
    private String obsContributivo;
    private String cargo;
    private String tipoContrato;
    private String administradoraRiesgoLaboral;
    private String fondoPension;
    private String codMunicipioDesempenaCargo;
    private String productorAgropecuario;
    private String viviendaPropia;
    private String nivelEducativo;
    private String ultimoAnoAprobado;
    private Date fecInicioLaboral;
    private BigDecimal upcAdicional;
    private BigDecimal valorIbc;
    private BigDecimal valorCotizacion;
    private AfAfiliado Afiliado;

    public AfAfiliadoContributivo() {
    }

}
