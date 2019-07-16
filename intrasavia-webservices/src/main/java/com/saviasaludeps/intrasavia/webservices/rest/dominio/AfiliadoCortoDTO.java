/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.rest.dominio;

/**
 *
 * @author rpalacic
 */
public class AfiliadoCortoDTO {

    public static final int CODIGO_RESPUESTA_AFILIADO_NO_ENCONTRADO = 0;
    public static final int CODIGO_RESPUESTA_AFILIADO_ENCONTRADO = 1;
    public static final int CODIGO_RESPUESTA_ERROR_AUTENTICACION = 2;
    public static final int CODIGO_RESPUESTA_ERROR_COMUNICACION = 3;

    private int codigoRespuesta;
    private String mensaje;

    public void setRespuesta(int codigo) {
        setCodigoRespuesta(codigo);
        switch (codigo) {
            case CODIGO_RESPUESTA_AFILIADO_NO_ENCONTRADO:
                setMensaje("Afiliado no encontrado");
                break;
            case CODIGO_RESPUESTA_AFILIADO_ENCONTRADO:
                setMensaje("Afiliado encontrado");
                break;
            case CODIGO_RESPUESTA_ERROR_AUTENTICACION:
                setMensaje("Error de autenticacion");
                break;
            case CODIGO_RESPUESTA_ERROR_COMUNICACION:
                setMensaje("ERROR interno del sistema, comuniquese con el administrador");
                break;
        }
    }
    
    public void setRespuesta(int codigo, String mensaje) {
        setCodigoRespuesta(codigo);
        setMensaje(mensaje);
    }

    private String tipoDocumento;
    private String documento;
    private String contrato;
    private String primerNombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    private String codigoSexo;
    private String fechaNacimiento;
    private String direccion;
    private String telefono;
    private int codigoDepartamento;
    private int codigoCiudad;
    private int codigoBarrio;
    private String codigoZona;
    private int estadoCodigo;
    private String estado;

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getContrato() {
        return contrato;
    }

    public void setContrato(String contrato) {
        this.contrato = contrato;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCodigoSexo() {
        return codigoSexo;
    }

    public void setCodigoSexo(String codigoSexo) {
        this.codigoSexo = codigoSexo;
    }

    public int getCodigoDepartamento() {
        return codigoDepartamento;
    }

    public void setCodigoDepartamento(int codigoDepartamento) {
        this.codigoDepartamento = codigoDepartamento;
    }

    public int getCodigoCiudad() {
        return codigoCiudad;
    }

    public void setCodigoCiudad(int codigoCiudad) {
        this.codigoCiudad = codigoCiudad;
    }

    public int getCodigoBarrio() {
        return codigoBarrio;
    }

    public void setCodigoBarrio(int codigoBarrio) {
        this.codigoBarrio = codigoBarrio;
    }

    public String getCodigoZona() {
        return codigoZona;
    }

    public void setCodigoZona(String codigoZona) {
        this.codigoZona = codigoZona;
    }

    public int getEstadoCodigo() {
        return estadoCodigo;
    }

    public void setEstadoCodigo(int estadoCodigo) {
        this.estadoCodigo = estadoCodigo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getCodigoRespuesta() {
        return codigoRespuesta;
    }

    public void setCodigoRespuesta(int codigoRespuesta) {
        this.codigoRespuesta = codigoRespuesta;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

}
