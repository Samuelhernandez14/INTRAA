/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.registro;

import com.saviasaludeps.intrasavia.dominio.administracion.GnEmpresa;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import java.util.List;

public class Proveedor extends Auditoria {

    private Integer id;
    private GnEmpresa empresa;
    private Ubicacion ubicacion;
    private int maeTipoDocumento;
    private String documento;
    private String razonSocial;
    private String nombreComercial;
    private String telefono;
    private String direccion;
    private int maeTipoDocumentoRepresentante;
    private String documentoRepresentante;
    private String nombreRepresentante;
    private String contactoNombre;
    private String contactoCorreoElectronico;
    private String contactoTelefono;
    private List<Proyecto> listaProyectos;

    public Proveedor() {
    }

    public Proveedor(Integer id) {
        this.id = id;
    }

    public Proveedor(Integer id, String razonSocial, String nombreComercial) {
        this.id = id;
        this.razonSocial = razonSocial;
        this.nombreComercial = nombreComercial;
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

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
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

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getMaeTipoDocumentoRepresentante() {
        return maeTipoDocumentoRepresentante;
    }

    public void setMaeTipoDocumentoRepresentante(int maeTipoDocumentoRepresentante) {
        this.maeTipoDocumentoRepresentante = maeTipoDocumentoRepresentante;
    }

    public String getDocumentoRepresentante() {
        return documentoRepresentante;
    }

    public void setDocumentoRepresentante(String documentoRepresentante) {
        this.documentoRepresentante = documentoRepresentante;
    }

    public String getNombreRepresentante() {
        return nombreRepresentante;
    }

    public void setNombreRepresentante(String nombreRepresentante) {
        this.nombreRepresentante = nombreRepresentante;
    }

    public String getContactoNombre() {
        return contactoNombre;
    }

    public void setContactoNombre(String contactoNombre) {
        this.contactoNombre = contactoNombre;
    }

    public String getContactoCorreoElectronico() {
        return contactoCorreoElectronico;
    }

    public void setContactoCorreoElectronico(String contactoCorreoElectronico) {
        this.contactoCorreoElectronico = contactoCorreoElectronico;
    }

    public String getContactoTelefono() {
        return contactoTelefono;
    }

    public void setContactoTelefono(String contactoTelefono) {
        this.contactoTelefono = contactoTelefono;
    }

    public List<Proyecto> getListaProyectos() {
        return listaProyectos;
    }

    public void setListaProyectos(List<Proyecto> listaProyectos) {
        this.listaProyectos = listaProyectos;
    }

    @Override
    public String toString() {
        return "Proveedor{" + "id=" + id + ", empresa=" + empresa + ", ubicacion=" + ubicacion + ", maeTipoDocumento=" + maeTipoDocumento + ", documento=" + documento + ", razonSocial=" + razonSocial + ", nombreComercial=" + nombreComercial + ", telefono=" + telefono + ", direccion=" + direccion + ", maeTipoDocumentoRepresentante=" + maeTipoDocumentoRepresentante + ", documentoRepresentante=" + documentoRepresentante + ", nombreRepresentante=" + nombreRepresentante + ", contactoNombre=" + contactoNombre + ", contactoCorreoElectronico=" + contactoCorreoElectronico + ", contactoTelefono=" + contactoTelefono + '}';
    }
    
}
