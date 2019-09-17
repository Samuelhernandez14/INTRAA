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
public class CrContacto extends Auditoria{

    private Integer id;
    private long numContacto;
    private String contratoAfil;
    private String codHabilitacionSede;
    private String numAutorizacion;
    private String otraIps;
    private String nomQuienReporta;
    private String codMunicipioReporte;
    private String telefono;
    private String vinculo;
    private Date fecEvento;
    private String estadoRemision;
    private String nomUsuario;
    private Date fecLlamada;
    private String remisionPertinente;
    private String remisionElectiva;
    private String remisionOportuna;
    private String remisionCompleta;
    private List<CrContactoAnexo> crContactosAnexosList;
    private List<CrContactoFallido> crContactosFallidosList;
    private List<CrContactoDatoClinico> crDatosClinicosList;
    private List<CrAccion> crAccionesList;
    private AfAfiliado afiliado;
//    private AuAnexo4 idAnexo4;
    private CoIpsSede ipsSede;
    private MaMunicipio municipio;

    public CrContacto() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public long getNumContacto() {
        return numContacto;
    }

    public void setNumContacto(long numContacto) {
        this.numContacto = numContacto;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getCodHabilitacionSede() {
        return codHabilitacionSede;
    }

    public void setCodHabilitacionSede(String codHabilitacionSede) {
        this.codHabilitacionSede = codHabilitacionSede;
    }

    public String getNumAutorizacion() {
        return numAutorizacion;
    }

    public void setNumAutorizacion(String numAutorizacion) {
        this.numAutorizacion = numAutorizacion;
    }

    public String getOtraIps() {
        return otraIps;
    }

    public void setOtraIps(String otraIps) {
        this.otraIps = otraIps;
    }

    public String getNomQuienReporta() {
        return nomQuienReporta;
    }

    public void setNomQuienReporta(String nomQuienReporta) {
        this.nomQuienReporta = nomQuienReporta;
    }

    public String getCodMunicipioReporte() {
        return codMunicipioReporte;
    }

    public void setCodMunicipioReporte(String codMunicipioReporte) {
        this.codMunicipioReporte = codMunicipioReporte;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getVinculo() {
        return vinculo;
    }

    public void setVinculo(String vinculo) {
        this.vinculo = vinculo;
    }

    public Date getFecEvento() {
        return fecEvento;
    }

    public void setFecEvento(Date fecEvento) {
        this.fecEvento = fecEvento;
    }

    public String getEstadoRemision() {
        return estadoRemision;
    }

    public void setEstadoRemision(String estadoRemision) {
        this.estadoRemision = estadoRemision;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public Date getFecLlamada() {
        return fecLlamada;
    }

    public void setFecLlamada(Date fecLlamada) {
        this.fecLlamada = fecLlamada;
    }

    public String getRemisionPertinente() {
        return remisionPertinente;
    }

    public void setRemisionPertinente(String remisionPertinente) {
        this.remisionPertinente = remisionPertinente;
    }

    public String getRemisionElectiva() {
        return remisionElectiva;
    }

    public void setRemisionElectiva(String remisionElectiva) {
        this.remisionElectiva = remisionElectiva;
    }

    public String getRemisionOportuna() {
        return remisionOportuna;
    }

    public void setRemisionOportuna(String remisionOportuna) {
        this.remisionOportuna = remisionOportuna;
    }

    public String getRemisionCompleta() {
        return remisionCompleta;
    }

    public void setRemisionCompleta(String remisionCompleta) {
        this.remisionCompleta = remisionCompleta;
    }

    public List<CrContactoAnexo> getCrContactosAnexosList() {
        return crContactosAnexosList;
    }

    public void setCrContactosAnexosList(List<CrContactoAnexo> crContactosAnexosList) {
        this.crContactosAnexosList = crContactosAnexosList;
    }

    public List<CrContactoFallido> getCrContactosFallidosList() {
        return crContactosFallidosList;
    }

    public void setCrContactosFallidosList(List<CrContactoFallido> crContactosFallidosList) {
        this.crContactosFallidosList = crContactosFallidosList;
    }

    public List<CrContactoDatoClinico> getCrDatosClinicosList() {
        return crDatosClinicosList;
    }

    public void setCrDatosClinicosList(List<CrContactoDatoClinico> crDatosClinicosList) {
        this.crDatosClinicosList = crDatosClinicosList;
    }

    public List<CrAccion> getCrAccionesList() {
        return crAccionesList;
    }

    public void setCrAccionesList(List<CrAccion> crAccionesList) {
        this.crAccionesList = crAccionesList;
    }

    public AfAfiliado getAfiliado() {
        return afiliado;
    }

    public void setAfiliado(AfAfiliado afiliado) {
        this.afiliado = afiliado;
    }

    public CoIpsSede getIpsSede() {
        return ipsSede;
    }

    public void setIpsSede(CoIpsSede ipsSede) {
        this.ipsSede = ipsSede;
    }

    public MaMunicipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(MaMunicipio municipio) {
        this.municipio = municipio;
    }

    
    @Override
    public String toString() {
        return "CrContacto{" + "id=" + id + ", numContacto=" + numContacto + ", contratoAfil=" + contratoAfil + ", codHabilitacionSede=" + codHabilitacionSede + ", numAutorizacion=" + numAutorizacion + ", otraIps=" + otraIps + ", nomQuienReporta=" + nomQuienReporta + ", codMunicipioReporte=" + codMunicipioReporte + ", telefono=" + telefono + ", vinculo=" + vinculo + ", fecEvento=" + fecEvento + ", estadoRemision=" + estadoRemision + ", nomUsuario=" + nomUsuario + ", fecLlamada=" + fecLlamada + ", remisionPertinente=" + remisionPertinente + ", remisionElectiva=" + remisionElectiva + ", remisionOportuna=" + remisionOportuna + ", remisionCompleta=" + remisionCompleta + ", crContactosAnexosList=" + crContactosAnexosList + ", crContactosFallidosList=" + crContactosFallidosList + ", crDatosClinicosList=" + crDatosClinicosList + ", crAccionesList=" + crAccionesList + ", afiliado=" + afiliado + ", ipsSede=" + ipsSede + ", municipio=" + municipio + '}';
    }

    
}
