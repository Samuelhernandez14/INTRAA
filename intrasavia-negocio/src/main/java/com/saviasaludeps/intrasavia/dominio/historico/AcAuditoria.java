/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class AcAuditoria extends Auditoria {

    private Integer id;
    private long numAuditoria;
    private String contratoAfil;
    private Date fecAuditoria;
    private String estadoAuditoria;
    private String direccionRegistradaAuditoria;
    private String telefonoRegistradoAuditoria;
    private String usuarioRegistraAuditoria;
    private String codMunicipioAuditoria;
    private String nomDepartamentoAuditoria;
    private String nomCiudadAuditoria;
    private Date fecCierreAuditoria;
    private Date fecProceso;
    private String ultimoUsuarioActualizaAuditoria;
    private Date fecEgreso;
    private String auditoriaReabierta;
    private AfAfiliado afiliado;
    private MaMunicipio municipio;
    private MaUsuarioSistema usuarioSistema;
    private MaUsuarioSistema usuarioSistemaUltreg;
    private List<AcAuditoriaAtencione> acAuditoriasAtencionesList;
    private List<AcAuditoriaEventoAdverso> acAuditoriasEventosAdversosList;
    private List<AcAuditoriaProcedimiento> acAuditoriasProcedimientosList;
    private List<AcAuditoriaObjecioneGlosa> acAuditoriasObjecionesGlosasList;
    private List<AcAuditoriaEvolucion> acAuditoriasEvolucionesList;
    private List<AcAuditoriaCambioUbicacion> acAuditoriasCambiosUbicacionesList;

    public AcAuditoria() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public long getNumAuditoria() {
        return numAuditoria;
    }

    public void setNumAuditoria(long numAuditoria) {
        this.numAuditoria = numAuditoria;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public Date getFecAuditoria() {
        return fecAuditoria;
    }

    public void setFecAuditoria(Date fecAuditoria) {
        this.fecAuditoria = fecAuditoria;
    }

    public String getEstadoAuditoria() {
        return estadoAuditoria;
    }

    public void setEstadoAuditoria(String estadoAuditoria) {
        this.estadoAuditoria = estadoAuditoria;
    }

    public String getDireccionRegistradaAuditoria() {
        return direccionRegistradaAuditoria;
    }

    public void setDireccionRegistradaAuditoria(String direccionRegistradaAuditoria) {
        this.direccionRegistradaAuditoria = direccionRegistradaAuditoria;
    }

    public String getTelefonoRegistradoAuditoria() {
        return telefonoRegistradoAuditoria;
    }

    public void setTelefonoRegistradoAuditoria(String telefonoRegistradoAuditoria) {
        this.telefonoRegistradoAuditoria = telefonoRegistradoAuditoria;
    }

    public String getUsuarioRegistraAuditoria() {
        return usuarioRegistraAuditoria;
    }

    public void setUsuarioRegistraAuditoria(String usuarioRegistraAuditoria) {
        this.usuarioRegistraAuditoria = usuarioRegistraAuditoria;
    }

    public String getCodMunicipioAuditoria() {
        return codMunicipioAuditoria;
    }

    public void setCodMunicipioAuditoria(String codMunicipioAuditoria) {
        this.codMunicipioAuditoria = codMunicipioAuditoria;
    }

    public String getNomDepartamentoAuditoria() {
        return nomDepartamentoAuditoria;
    }

    public void setNomDepartamentoAuditoria(String nomDepartamentoAuditoria) {
        this.nomDepartamentoAuditoria = nomDepartamentoAuditoria;
    }

    public String getNomCiudadAuditoria() {
        return nomCiudadAuditoria;
    }

    public void setNomCiudadAuditoria(String nomCiudadAuditoria) {
        this.nomCiudadAuditoria = nomCiudadAuditoria;
    }

    public Date getFecCierreAuditoria() {
        return fecCierreAuditoria;
    }

    public void setFecCierreAuditoria(Date fecCierreAuditoria) {
        this.fecCierreAuditoria = fecCierreAuditoria;
    }

    public Date getFecProceso() {
        return fecProceso;
    }

    public void setFecProceso(Date fecProceso) {
        this.fecProceso = fecProceso;
    }

    public String getUltimoUsuarioActualizaAuditoria() {
        return ultimoUsuarioActualizaAuditoria;
    }

    public void setUltimoUsuarioActualizaAuditoria(String ultimoUsuarioActualizaAuditoria) {
        this.ultimoUsuarioActualizaAuditoria = ultimoUsuarioActualizaAuditoria;
    }

    public Date getFecEgreso() {
        return fecEgreso;
    }

    public void setFecEgreso(Date fecEgreso) {
        this.fecEgreso = fecEgreso;
    }

    public String getAuditoriaReabierta() {
        return auditoriaReabierta;
    }

    public void setAuditoriaReabierta(String auditoriaReabierta) {
        this.auditoriaReabierta = auditoriaReabierta;
    }

    public AfAfiliado getAfiliado() {
        return afiliado;
    }

    public void setAfiliado(AfAfiliado afiliado) {
        this.afiliado = afiliado;
    }

    public MaMunicipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(MaMunicipio municipio) {
        this.municipio = municipio;
    }

    public MaUsuarioSistema getUsuarioSistema() {
        return usuarioSistema;
    }

    public void setUsuarioSistema(MaUsuarioSistema usuarioSistema) {
        this.usuarioSistema = usuarioSistema;
    }

    public MaUsuarioSistema getUsuarioSistemaUltreg() {
        return usuarioSistemaUltreg;
    }

    public void setUsuarioSistemaUltreg(MaUsuarioSistema usuarioSistemaUltreg) {
        this.usuarioSistemaUltreg = usuarioSistemaUltreg;
    }

    public List<AcAuditoriaAtencione> getAcAuditoriasAtencionesList() {
        return acAuditoriasAtencionesList;
    }

    public void setAcAuditoriasAtencionesList(List<AcAuditoriaAtencione> acAuditoriasAtencionesList) {
        this.acAuditoriasAtencionesList = acAuditoriasAtencionesList;
    }

    public List<AcAuditoriaEventoAdverso> getAcAuditoriasEventosAdversosList() {
        return acAuditoriasEventosAdversosList;
    }

    public void setAcAuditoriasEventosAdversosList(List<AcAuditoriaEventoAdverso> acAuditoriasEventosAdversosList) {
        this.acAuditoriasEventosAdversosList = acAuditoriasEventosAdversosList;
    }

    public List<AcAuditoriaProcedimiento> getAcAuditoriasProcedimientosList() {
        return acAuditoriasProcedimientosList;
    }

    public void setAcAuditoriasProcedimientosList(List<AcAuditoriaProcedimiento> acAuditoriasProcedimientosList) {
        this.acAuditoriasProcedimientosList = acAuditoriasProcedimientosList;
    }

    public List<AcAuditoriaObjecioneGlosa> getAcAuditoriasObjecionesGlosasList() {
        return acAuditoriasObjecionesGlosasList;
    }

    public void setAcAuditoriasObjecionesGlosasList(List<AcAuditoriaObjecioneGlosa> acAuditoriasObjecionesGlosasList) {
        this.acAuditoriasObjecionesGlosasList = acAuditoriasObjecionesGlosasList;
    }

    public List<AcAuditoriaEvolucion> getAcAuditoriasEvolucionesList() {
        return acAuditoriasEvolucionesList;
    }

    public void setAcAuditoriasEvolucionesList(List<AcAuditoriaEvolucion> acAuditoriasEvolucionesList) {
        this.acAuditoriasEvolucionesList = acAuditoriasEvolucionesList;
    }

    public List<AcAuditoriaCambioUbicacion> getAcAuditoriasCambiosUbicacionesList() {
        return acAuditoriasCambiosUbicacionesList;
    }

    public void setAcAuditoriasCambiosUbicacionesList(List<AcAuditoriaCambioUbicacion> acAuditoriasCambiosUbicacionesList) {
        this.acAuditoriasCambiosUbicacionesList = acAuditoriasCambiosUbicacionesList;
    }

    
    @Override
    public String toString() {
        return "AcAuditorias{" + "id=" + id + ", numAuditoria=" + numAuditoria + ", contratoAfil=" + contratoAfil + ", fecAuditoria=" + fecAuditoria + ", estadoAuditoria=" + estadoAuditoria + ", direccionRegistradaAuditoria=" + direccionRegistradaAuditoria + ", telefonoRegistradoAuditoria=" + telefonoRegistradoAuditoria + ", usuarioRegistraAuditoria=" + usuarioRegistraAuditoria + ", codMunicipioAuditoria=" + codMunicipioAuditoria + ", nomDepartamentoAuditoria=" + nomDepartamentoAuditoria + ", nomCiudadAuditoria=" + nomCiudadAuditoria + ", fecCierreAuditoria=" + fecCierreAuditoria + ", fecProceso=" + fecProceso + ", ultimoUsuarioActualizaAuditoria=" + ultimoUsuarioActualizaAuditoria + ", fecEgreso=" + fecEgreso + ", auditoriaReabierta=" + auditoriaReabierta + ", afiliado=" + afiliado + ", municipio=" + municipio + ", usuarioSistema=" + usuarioSistema + ", usuarioSistemaUltreg=" + usuarioSistemaUltreg + ", acAuditoriasAtencionesList=" + acAuditoriasAtencionesList + ", acAuditoriasEventosAdversosList=" + acAuditoriasEventosAdversosList + ", acAuditoriasProcedimientosList=" + acAuditoriasProcedimientosList + ", acAuditoriasObjecionesGlosasList=" + acAuditoriasObjecionesGlosasList + ", acAuditoriasEvolucionesList=" + acAuditoriasEvolucionesList + ", acAuditoriasCambiosUbicacionesList=" + acAuditoriasCambiosUbicacionesList + '}';
    }
    
}
