/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.registro;

import com.saviasaludeps.intrasavia.dominio.administracion.GnEmpresa;
import com.saviasaludeps.intrasavia.dominio.administracion.Perfil;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

public class Persona extends Auditoria implements Serializable{
    
    public static int ESTADO_MAE_ACTIVO = 418;

    public static final int TIPO_EMPLEADO = 0;
    public static final int TIPO_MISION = 1;
    public static final int TIPO_PROVEEDOR = 2;
    public static final int TIPO_CLIENTE = 3;
    public static final int TIPO_OTROS = 4;
    
    public static final int MODULO_PROYECTOS = 1;
    public static final int MODULO_SOLICITUDES_DESARROLLO = 2;
    public static final int MODULO_CONTRATOS = 3;
    public static final int MODULO_SISTEMAS = 4;
//    public static final int MODULO_EVALUACION_DESEMPENO = 5;

    private Integer id;
    private GnEmpresa empresa;
    private Area area;
    private Area areaCargo;
    private boolean usuarioAsignado;
    private String usuarioNombre;
    private Usuario usuario;
    private Perfil perfil;
    private Zona zona;
    private int maeTipo;
    private int maeTipoDocumento;
    private Integer maeEstado;
    private boolean modProyectos;
    private boolean modContratos;
    private boolean modSistemas; 
    private boolean modSolicitudesDllo; 
    private String documento;
    private String nombres;
    private String apellidos;
    private String nombreCompleto;
    private int maeCargo;
    private Integer maeSede;
    private String correoElectronico;
    private String telefono;
    private String celular;
    private Date fechaNacimiento;
    private List<Proyecto> listaProyectos;
    private List<Tarea> listaTareas;
    private List<GpConfiguracion> listaGpConfiguracion;
    private GpConfiguracion gpConfiguracion;

    public Persona() {
    }

    public Persona(Integer id) {
        this.id = id;
    }

    public Persona(Integer id, String nombreCompleto) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
    }
    
    public Persona(Integer id, String nombreCompleto, int maeEstado) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.maeEstado = maeEstado;
    }

    public Persona(Integer id, int maeTipoDocumento, String documento, String nombreCompleto) {
        this.id = id;
        this.maeTipoDocumento = maeTipoDocumento;
        this.documento = documento;
        this.nombreCompleto = nombreCompleto;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public GnEmpresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(GnEmpresa empresa) {
        this.empresa = empresa;
    }

    public Area getArea() {
        return area;
    }

    public void setArea(Area area) {
        this.area = area;
    }

    public Area getAreaCargo() {
        return areaCargo;
    }

    public void setAreaCargo(Area areaCargo) {
        this.areaCargo = areaCargo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    public Zona getZona() {
        return zona;
    }

    public void setZona(Zona zona) {
        this.zona = zona;
    }

    public int getMaeTipo() {
        return maeTipo;
    }

    public void setMaeTipo(int maeTipo) {
        this.maeTipo = maeTipo;
    }

    public boolean isUsuarioAsignado() {
        return usuarioAsignado;
    }

    public void setUsuarioAsignado(boolean usuarioAsignado) {
        this.usuarioAsignado = usuarioAsignado;
    }

    public String getUsuarioNombre() {
        return usuarioNombre;
    }

    public void setUsuarioNombre(String usuarioNombre) {
        this.usuarioNombre = usuarioNombre;
    }

    public int getMaeTipoDocumento() {
        return maeTipoDocumento;
    }

    public void setMaeTipoDocumento(int maeTipoDocumento) {
        this.maeTipoDocumento = maeTipoDocumento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public int getMaeCargo() {
        return maeCargo;
    }

    public void setMaeCargo(int maeCargo) {
        this.maeCargo = maeCargo;
    }

    public Integer getMaeSede() {
        return maeSede;
    }

    public void setMaeSede(Integer maeSede) {
        this.maeSede = maeSede;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public List<Proyecto> getListaProyectos() {
        return listaProyectos;
    }

    public void setListaProyectos(List<Proyecto> listaProyectos) {
        this.listaProyectos = listaProyectos;
    }

    public List<Tarea> getListaTareas() {
        return listaTareas;
    }

    public void setListaTareas(List<Tarea> listaTareas) {
        this.listaTareas = listaTareas;
    }

    public Integer getMaeEstado() {
        return maeEstado;
    }

    public void setMaeEstado(Integer maeEstado) {
        this.maeEstado = maeEstado;
    }

    public boolean isModProyectos() {
        return modProyectos;
    }

    public void setModProyectos(boolean modProyectos) {
        this.modProyectos = modProyectos;
    }

    public boolean isModContratos() {
        return modContratos;
    }

    public void setModContratos(boolean modContratos) {
        this.modContratos = modContratos;
    }

    public boolean isModSistemas() {
        return modSistemas;
    }

    public void setModSistemas(boolean modSistemas) {
        this.modSistemas = modSistemas;
    }

    public boolean isModSolicitudesDllo() {
        return modSolicitudesDllo;
    }

    public void setModSolicitudesDllo(boolean modSolicitudesDllo) {
        this.modSolicitudesDllo = modSolicitudesDllo;
    }

    public List<GpConfiguracion> getListaGpConfiguracion() {
        return listaGpConfiguracion;
    }

    public void setListaGpConfiguracion(List<GpConfiguracion> listaGpConfiguracion) {
        this.listaGpConfiguracion = listaGpConfiguracion;
    }

    public GpConfiguracion getGpConfiguracion() {
        return gpConfiguracion;
    }

    public void setGpConfiguracion(GpConfiguracion gpConfiguracion) {
        this.gpConfiguracion = gpConfiguracion;
    }

    @Override
    public String toString() {
        return "Persona{" + "id=" + id + ", empresa=" + empresa + ", area=" + area + ", usuarioAsignado=" + usuarioAsignado + ", usuarioNombre=" + usuarioNombre + ", usuario=" + usuario + ", perfil=" + perfil + ", zona=" + zona + ", maeTipo=" + maeTipo + ", maeTipoDocumento=" + maeTipoDocumento + ", maeEstado=" + maeEstado + ", modProyectos=" + modProyectos + ", modContratos=" + modContratos + ", modSistemas=" + modSistemas + ", documento=" + documento + ", nombres=" + nombres + ", apellidos=" + apellidos + ", nombreCompleto=" + nombreCompleto + ", maeCargo=" + maeCargo + ", correoElectronico=" + correoElectronico + ", telefono=" + telefono + ", celular=" + celular + ", fechaNacimiento=" + fechaNacimiento + ", listaProyectos=" + listaProyectos + ", listaTareas=" + listaTareas + '}';
    }
    
}
