/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.rest.objeto.afiliado;

/**
 *
 * @author yjimenez
 */
public class RespuestaAfiliadoSystemSavia {

    private int registros;
    private int codigo;
    private String mensaje;
    private String fechaTransaccion;
    private RespuestaAfiliadoInformacionSystemSavia[] afiliados;

    public int getRegistros() {
        return registros;
    }

    public void setRegistros(int registros) {
        this.registros = registros;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getFechaTransaccion() {
        return fechaTransaccion;
    }

    public void setFechaTransaccion(String fechaTransaccion) {
        this.fechaTransaccion = fechaTransaccion;
    }

    public RespuestaAfiliadoInformacionSystemSavia[] getAfiliados() {
        return afiliados;
    }

    public void setAfiliados(RespuestaAfiliadoInformacionSystemSavia[] afiliados) {
        this.afiliados = afiliados;
    }

}
