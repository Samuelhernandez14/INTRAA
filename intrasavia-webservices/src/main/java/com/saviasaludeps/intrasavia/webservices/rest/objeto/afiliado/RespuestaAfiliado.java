/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.rest.objeto.afiliado;

/**
 *
 * @author rpalacic
 */
public class RespuestaAfiliado {

    public static final int CODIGO_RESPUESTA_AFILIADO_NO_ENCONTRADO = 0;
    public static final int CODIGO_RESPUESTA_AFILIADO_ENCONTRADO = 1;
    public static final int CODIGO_RESPUESTA_ERROR_AUTENTICACION = 2;
    public static final int CODIGO_RESPUESTA_ERROR_COMUNICACION = 3;

    private int codigoRespuesta;
    private String mensaje;
    private RespuestaListaAfiliados[] afiliados;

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

    public RespuestaListaAfiliados[] getAfiliados() {
        return afiliados;
    }

    public void setAfiliados(RespuestaListaAfiliados[] afiliados) {
        this.afiliados = afiliados;
    }

}
