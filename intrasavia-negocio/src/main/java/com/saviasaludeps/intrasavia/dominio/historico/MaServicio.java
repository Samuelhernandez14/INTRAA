/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class MaServicio extends Auditoria{

    private Integer id;
    private String codServicio;
    private String codGrupo;
    private String nomServicio;
    private String abreviatura;
    private String codEntidad;
    private String clasificacionContable;
    private Character aplicaEspecialidad;
    private String codEntidadSinPuntos;
    private Character complejidad;
    private String registroSanitario;
    private String tipoServicio;
    private String estadoServicio;
    private String cum;
    private String obsServicio;
    private String formulaMagistral;
    private String vitalDisponible;
    private String descTecnologia;
    private MaConceptoContable conceptoContableEvento;
    private MaConceptoContable conceptoContableCapita;
    private List<CoContratoIpsDetalle> coContratoIpsDetalleList;

    public MaServicio() {
    }

    public MaServicio(Integer id) {
        this.id = id;
    }

    public MaServicio(Integer id, String codServicio, String codGrupo, String nomServicio, String abreviatura, String codEntidad, String clasificacionContable, Character aplicaEspecialidad, String codEntidadSinPuntos, Character complejidad, String registroSanitario, String tipoServicio, String estadoServicio, String cum, String obsServicio, String formulaMagistral, String vitalDisponible, String descTecnologia, MaConceptoContable conceptoContableEvento, MaConceptoContable conceptoContableCapita, List<CoContratoIpsDetalle> coContratoIpsDetalleList) {
        this.id = id;
        this.codServicio = codServicio;
        this.codGrupo = codGrupo;
        this.nomServicio = nomServicio;
        this.abreviatura = abreviatura;
        this.codEntidad = codEntidad;
        this.clasificacionContable = clasificacionContable;
        this.aplicaEspecialidad = aplicaEspecialidad;
        this.codEntidadSinPuntos = codEntidadSinPuntos;
        this.complejidad = complejidad;
        this.registroSanitario = registroSanitario;
        this.tipoServicio = tipoServicio;
        this.estadoServicio = estadoServicio;
        this.cum = cum;
        this.obsServicio = obsServicio;
        this.formulaMagistral = formulaMagistral;
        this.vitalDisponible = vitalDisponible;
        this.descTecnologia = descTecnologia;
        this.conceptoContableEvento = conceptoContableEvento;
        this.conceptoContableCapita = conceptoContableCapita;
        this.coContratoIpsDetalleList = coContratoIpsDetalleList;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(String codGrupo) {
        this.codGrupo = codGrupo;
    }

    public String getNomServicio() {
        return nomServicio;
    }

    public void setNomServicio(String nomServicio) {
        this.nomServicio = nomServicio;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public String getCodEntidad() {
        return codEntidad;
    }

    public void setCodEntidad(String codEntidad) {
        this.codEntidad = codEntidad;
    }

    public String getClasificacionContable() {
        return clasificacionContable;
    }

    public void setClasificacionContable(String clasificacionContable) {
        this.clasificacionContable = clasificacionContable;
    }

    public Character getAplicaEspecialidad() {
        return aplicaEspecialidad;
    }

    public void setAplicaEspecialidad(Character aplicaEspecialidad) {
        this.aplicaEspecialidad = aplicaEspecialidad;
    }

    public String getCodEntidadSinPuntos() {
        return codEntidadSinPuntos;
    }

    public void setCodEntidadSinPuntos(String codEntidadSinPuntos) {
        this.codEntidadSinPuntos = codEntidadSinPuntos;
    }

    public Character getComplejidad() {
        return complejidad;
    }

    public void setComplejidad(Character complejidad) {
        this.complejidad = complejidad;
    }

    public String getRegistroSanitario() {
        return registroSanitario;
    }

    public void setRegistroSanitario(String registroSanitario) {
        this.registroSanitario = registroSanitario;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public String getEstadoServicio() {
        return estadoServicio;
    }

    public void setEstadoServicio(String estadoServicio) {
        this.estadoServicio = estadoServicio;
    }

    public String getCum() {
        return cum;
    }

    public void setCum(String cum) {
        this.cum = cum;
    }

    public String getObsServicio() {
        return obsServicio;
    }

    public void setObsServicio(String obsServicio) {
        this.obsServicio = obsServicio;
    }

    public String getFormulaMagistral() {
        return formulaMagistral;
    }

    public void setFormulaMagistral(String formulaMagistral) {
        this.formulaMagistral = formulaMagistral;
    }

    public String getVitalDisponible() {
        return vitalDisponible;
    }

    public void setVitalDisponible(String vitalDisponible) {
        this.vitalDisponible = vitalDisponible;
    }

    public String getDescTecnologia() {
        return descTecnologia;
    }

    public void setDescTecnologia(String descTecnologia) {
        this.descTecnologia = descTecnologia;
    }

    public MaConceptoContable getIdConceptoContableEvento() {
        return conceptoContableEvento;
    }

    public void setIdConceptoContableEvento(MaConceptoContable conceptoContableEvento) {
        this.conceptoContableEvento = conceptoContableEvento;
    }

    public MaConceptoContable getIdConceptoContableCapita() {
        return conceptoContableCapita;
    }

    public void setIdConceptoContableCapita(MaConceptoContable conceptoContableCapita) {
        this.conceptoContableCapita = conceptoContableCapita;
    }

    public List<CoContratoIpsDetalle> getCoContratoIpsDetalleList() {
        return coContratoIpsDetalleList;
    }

    public void setCoContratoIpsDetalleList(List<CoContratoIpsDetalle> coContratoIpsDetalleList) {
        this.coContratoIpsDetalleList = coContratoIpsDetalleList;
    }

    @Override
    public String toString() {
        return "MaServicio{" + "id=" + id + ", codServicio=" + codServicio + ", codGrupo=" + codGrupo + ", nomServicio=" + nomServicio + ", abreviatura=" + abreviatura + ", codEntidad=" + codEntidad + ", clasificacionContable=" + clasificacionContable + ", aplicaEspecialidad=" + aplicaEspecialidad + ", codEntidadSinPuntos=" + codEntidadSinPuntos + ", complejidad=" + complejidad + ", registroSanitario=" + registroSanitario + ", tipoServicio=" + tipoServicio + ", estadoServicio=" + estadoServicio + ", cum=" + cum + ", obsServicio=" + obsServicio + ", formulaMagistral=" + formulaMagistral + ", vitalDisponible=" + vitalDisponible + ", descTecnologia=" + descTecnologia + ", conceptoContableEvento=" + conceptoContableEvento + ", conceptoContableCapita=" + conceptoContableCapita + ", coContratoIpsDetalleList=" + coContratoIpsDetalleList + '}';
    }
    
}
