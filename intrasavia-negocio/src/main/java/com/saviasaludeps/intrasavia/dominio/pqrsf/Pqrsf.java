/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.pqrsf;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.List;

/**
 *
 * @author rpalacios
 */
public class Pqrsf extends Auditoria{
    
    private Integer id;
    private Afiliado afiliado;
    private int numeroTutela;
    private String numeroRadicado;
    private String proceso;
    private String responasbleActual;
    private String abogadoActual;
    private int estadoId;
    private String estadoNombre;
    private int procesoId;
    private String procesoNombre;
    private String departamento;
    private String municipio;
    private String responsableActual;
    private String abogadoAsignado;
    private String usuarioCrea;
    private boolean integralidad;
    private boolean entregaSucesiva;
    private boolean exoneracion;
    private List<Seguimiento> listaSeguimientos;
    private List<Anexo> listaAnexos;

    public Pqrsf() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Afiliado getAfiliado() {
        return afiliado;
    }

    public void setAfiliado(Afiliado afiliado) {
        this.afiliado = afiliado;
    }

    public int getNumeroTutela() {
        return numeroTutela;
    }

    public void setNumeroTutela(int numeroTutela) {
        this.numeroTutela = numeroTutela;
    }

    public String getNumeroRadicado() {
        return numeroRadicado;
    }

    public void setNumeroRadicado(String numeroRadicado) {
        this.numeroRadicado = numeroRadicado;
    }

    public String getProceso() {
        return proceso;
    }

    public void setProceso(String proceso) {
        this.proceso = proceso;
    }

    public String getResponasbleActual() {
        return responasbleActual;
    }

    public void setResponasbleActual(String responasbleActual) {
        this.responasbleActual = responasbleActual;
    }

    public String getAbogadoActual() {
        return abogadoActual;
    }

    public void setAbogadoActual(String abogadoActual) {
        this.abogadoActual = abogadoActual;
    }

    public int getEstadoId() {
        return estadoId;
    }

    public void setEstadoId(int estadoId) {
        this.estadoId = estadoId;
    }

    public String getEstadoNombre() {
        return estadoNombre;
    }

    public void setEstadoNombre(String estadoNombre) {
        this.estadoNombre = estadoNombre;
    }

    public int getProcesoId() {
        return procesoId;
    }

    public void setProcesoId(int procesoId) {
        this.procesoId = procesoId;
    }

    public String getProcesoNombre() {
        return procesoNombre;
    }

    public void setProcesoNombre(String procesoNombre) {
        this.procesoNombre = procesoNombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getResponsableActual() {
        return responsableActual;
    }

    public void setResponsableActual(String responsableActual) {
        this.responsableActual = responsableActual;
    }

    public String getAbogadoAsignado() {
        return abogadoAsignado;
    }

    public void setAbogadoAsignado(String abogadoAsignado) {
        this.abogadoAsignado = abogadoAsignado;
    }

    public boolean isIntegralidad() {
        return integralidad;
    }

    public void setIntegralidad(boolean integralidad) {
        this.integralidad = integralidad;
    }

    public boolean isEntregaSucesiva() {
        return entregaSucesiva;
    }

    public void setEntregaSucesiva(boolean entregaSucesiva) {
        this.entregaSucesiva = entregaSucesiva;
    }

    public boolean isExoneracion() {
        return exoneracion;
    }

    public void setExoneracion(boolean exoneracion) {
        this.exoneracion = exoneracion;
    }

    public List<Seguimiento> getListaSeguimientos() {
        return listaSeguimientos;
    }

    public void setListaSeguimientos(List<Seguimiento> listaSeguimientos) {
        this.listaSeguimientos = listaSeguimientos;
    }

    public List<Anexo> getListaAnexos() {
        return listaAnexos;
    }

    public void setListaAnexos(List<Anexo> listaAnexos) {
        this.listaAnexos = listaAnexos;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }
    
    

    @Override
    public String toString() {
        return "Tutela{" + "id=" + id + ", afiliado=" + afiliado + ", numeroTutela=" + numeroTutela + ", numeroRadicado=" + numeroRadicado + ", proceso=" + proceso + ", responasbleActual=" + responasbleActual + ", abogadoActual=" + abogadoActual + ", estadoId=" + estadoId + ", estadoNombre=" + estadoNombre + ", procesoId=" + procesoId + ", procesoNombre=" + procesoNombre + ", departamento=" + departamento + ", municipio=" + municipio + ", responsableActual=" + responsableActual + ", abogadoAsignado=" + abogadoAsignado + ", integralidad=" + integralidad + ", entregaSucesiva=" + entregaSucesiva + ", exoneracion=" + exoneracion + ", listaGestiones=" + listaSeguimientos + '}';
    }
    
}
