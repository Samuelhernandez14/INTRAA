/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.administracion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author rpalacic
 */
public class Maestro extends Auditoria {

    public static final String NINGUNO = "00";
    public static final String SEXO = "01";
    public static final String TIPO_DOCUMENTO = "02";
    public static final String CARGO = "03";
    public static final String TIPO_PERSONA = "04";
    public static final String TIPO_SISTEMA = "05";
    public static final String TIPO_HISTORICO_PERSONA = "06";

    public static final String FI_TIPO_ORDEN = "07";
    public static final String FI_TIPO_ACTA = "08";
    public static final String FI_UNIDAD_MEDIDA = "09";

    public static final String TIPO_AREA = "10";

    public static final String AMBITO = "11";
    public static final String TECNOLOGIA = "12";
    public static final String FALLO_PLATAFORMA = "13";
    public static final String ESTADO_TECNOLOGIA = "14";
    public static final String DECICISION_EVALUADOR_INTEGRA = "15";
    public static final String GRUPO_RIESGO_PACIENTE = "16";
    public static final String TECNOLOGIA_CUBIERTA_FALLO = "17";
    public static final String DECISION_RECOBRO = "18";
    public static final String PRESCRIPCION_FORMULA = "19";
    public static final String TIPO_ESTADO_SOLICITUD = "20";
    
    //2020-04-13 jyperez Aseguramiento
    public static final String ASEG_ESTADO_AFILIACION = "21";
    public static final String ASEG_GRUPO_POBLACIONAL = "22";
    public static final String ASEG_ORIGEN_AFILIADO = "23";//23
    public static final String ASEG_CAUSA_NOVEDAD_ACTIVACION = "24";//24
    public static final String ASEG_CAJA_COMPENSACION = "25";//25
    public static final String ASEG_ARL = "26";//26
    public static final String ASEG_AFP = "27";//27
    public static final String ASEG_ACTIVIDAD_ECONOMICA = "28";//28
    public static final String ASEG_CAUSA_NOVEDAD_RETIRO = "29";//29
    public static final String ASEG_CAUSA_NOVEDAD_SUSPENSION = "30";//30
    public static final String ASEG_CAUSA_NOVEDAD_FALLECIDO = "31";//31
    public static final String ASEG_CAUSA_NOVEDAD_PENDIENTE_SOPORTE = "32";//31

private Integer id;
    private String tipo = "";
    private String valor = "";
    private String nombre = "";
    private String descripcion = "";
    private boolean activo = true;
    private MaestroAccion maestroAccion;

    public Maestro() {
    }

    public Maestro(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public String getTipoStr() {
        return Maestro.getTipoStr(getTipo());
    }

    public static String getTipoStr(String tipo) {
        String _str;
        switch (tipo) {
            case SEXO:
                _str = "Sexo";
                break;
            case TIPO_DOCUMENTO:
                _str = "Tipo Documento";
                break;
            case CARGO:
                _str = "Cargo";
                break;
            case TIPO_PERSONA:
                _str = "Tipo Persona";
                break;
            case TIPO_SISTEMA:
                _str = "Tipo Sistema";
                break;
            case TIPO_HISTORICO_PERSONA:
                _str = "Tipo Historico Persona";
                break;
            case FI_TIPO_ORDEN:
                _str = "Financiero Tipo Orden";
                break;
            case FI_TIPO_ACTA:
                _str = "Financiera Tipo Acta";
                break;
            case FI_UNIDAD_MEDIDA:
                _str = "Financiero Unidad Medida";
                break;
            case TIPO_AREA:
                _str = "Tipo Área";
                break;
            case AMBITO:
                _str = "Ambito";
                break;
            case TECNOLOGIA:
                _str = "Tecnología";
                break;
            case FALLO_PLATAFORMA:
                _str = "Fallo Plataforma";
                break;
            case ESTADO_TECNOLOGIA:
                _str = "Estado Tecnología";
                break;
            case DECICISION_EVALUADOR_INTEGRA:
                _str = "Decisión Evaluador Integra";
                break;
            case GRUPO_RIESGO_PACIENTE:
                _str = "Grupo Riesgo Paciente";
                break;
            case TECNOLOGIA_CUBIERTA_FALLO:
                _str = "Tecnología Cubierta por Fallo";
                break;
            case DECISION_RECOBRO:
                _str = "Decisión Recobro";
                break;     
            case PRESCRIPCION_FORMULA:
                _str = "Prescripción Formula";
                break;
            case TIPO_ESTADO_SOLICITUD:
                _str = "Tipo Estado Solicitud";
                break;
            case ASEG_ESTADO_AFILIACION:
                _str = "Estado Afiliación";
                break;
            case ASEG_GRUPO_POBLACIONAL:
                _str = "Grupo Poblacional";
                break;
            case ASEG_ORIGEN_AFILIADO:
                _str = "Origen Afiliado";
                break;
            case ASEG_CAUSA_NOVEDAD_ACTIVACION:
                _str = "Causa Novedad";
                break;
            case ASEG_CAUSA_NOVEDAD_RETIRO:
                _str = "Causa Novedad";
                break;
            case ASEG_CAUSA_NOVEDAD_SUSPENSION:
                _str = "Causa Novedad";
                break;
            case ASEG_CAUSA_NOVEDAD_FALLECIDO:
                _str = "Causa Novedad";
                break;
            case ASEG_CAJA_COMPENSACION:
                _str = "Caja de Compensación";
                break;
            case ASEG_ARL:
                _str = "ARL";
                break;
            case ASEG_AFP:
                _str = "AFP";
                break;
            case ASEG_ACTIVIDAD_ECONOMICA:
                _str = "Actividad Económica";
                break;
            case ASEG_CAUSA_NOVEDAD_PENDIENTE_SOPORTE:
                _str = "Causa Novedad";
                break;    
            default:
                _str = "Ninguno";
                break;
        }
        return _str;
    }

    public static Map<String, String> getTipos() {
        Map<String, String> tipos = new HashMap<>();
        tipos.put(Maestro.getTipoStr(Maestro.TIPO_DOCUMENTO), Maestro.TIPO_DOCUMENTO);
        tipos.put(Maestro.getTipoStr(Maestro.SEXO), Maestro.SEXO);
        tipos.put(Maestro.getTipoStr(Maestro.CARGO), Maestro.CARGO);
        tipos.put(Maestro.getTipoStr(Maestro.TIPO_PERSONA), Maestro.TIPO_PERSONA);
        tipos.put(Maestro.getTipoStr(Maestro.TIPO_SISTEMA), Maestro.TIPO_SISTEMA);
        tipos.put(Maestro.getTipoStr(Maestro.TIPO_HISTORICO_PERSONA), Maestro.TIPO_HISTORICO_PERSONA);

        tipos.put(Maestro.getTipoStr(Maestro.FI_TIPO_ORDEN), Maestro.FI_TIPO_ORDEN);
        tipos.put(Maestro.getTipoStr(Maestro.FI_TIPO_ACTA), Maestro.FI_TIPO_ACTA);
        tipos.put(Maestro.getTipoStr(Maestro.FI_UNIDAD_MEDIDA), Maestro.FI_UNIDAD_MEDIDA);

        tipos.put(Maestro.getTipoStr(Maestro.TIPO_AREA), Maestro.TIPO_AREA);

        tipos.put(Maestro.getTipoStr(Maestro.AMBITO), Maestro.AMBITO);
        tipos.put(Maestro.getTipoStr(Maestro.TECNOLOGIA), Maestro.TECNOLOGIA);
        tipos.put(Maestro.getTipoStr(Maestro.FALLO_PLATAFORMA), Maestro.FALLO_PLATAFORMA);
        tipos.put(Maestro.getTipoStr(Maestro.ESTADO_TECNOLOGIA), Maestro.ESTADO_TECNOLOGIA);
        tipos.put(Maestro.getTipoStr(Maestro.DECICISION_EVALUADOR_INTEGRA), Maestro.DECICISION_EVALUADOR_INTEGRA);
        tipos.put(Maestro.getTipoStr(Maestro.GRUPO_RIESGO_PACIENTE), Maestro.GRUPO_RIESGO_PACIENTE);
        tipos.put(Maestro.getTipoStr(Maestro.TECNOLOGIA_CUBIERTA_FALLO), Maestro.TECNOLOGIA_CUBIERTA_FALLO);
        tipos.put(Maestro.getTipoStr(Maestro.DECISION_RECOBRO), Maestro.DECISION_RECOBRO);
        tipos.put(Maestro.getTipoStr(Maestro.PRESCRIPCION_FORMULA), Maestro.PRESCRIPCION_FORMULA);
        tipos.put(Maestro.getTipoStr(Maestro.TIPO_ESTADO_SOLICITUD), Maestro.TIPO_ESTADO_SOLICITUD);
        // 2020-04-16 jyperez Aseguramiento
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_ESTADO_AFILIACION), Maestro.ASEG_ESTADO_AFILIACION);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_GRUPO_POBLACIONAL), Maestro.ASEG_GRUPO_POBLACIONAL);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_ORIGEN_AFILIADO), Maestro.ASEG_ORIGEN_AFILIADO);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_CAUSA_NOVEDAD_ACTIVACION), Maestro.ASEG_CAUSA_NOVEDAD_ACTIVACION);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_CAUSA_NOVEDAD_RETIRO), Maestro.ASEG_CAUSA_NOVEDAD_RETIRO);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_CAUSA_NOVEDAD_SUSPENSION), Maestro.ASEG_CAUSA_NOVEDAD_SUSPENSION);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_CAUSA_NOVEDAD_FALLECIDO), Maestro.ASEG_CAUSA_NOVEDAD_FALLECIDO);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_CAJA_COMPENSACION), Maestro.ASEG_CAJA_COMPENSACION);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_ARL), Maestro.ASEG_ARL);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_AFP), Maestro.ASEG_AFP);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_ACTIVIDAD_ECONOMICA), Maestro.ASEG_ACTIVIDAD_ECONOMICA);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_CAUSA_NOVEDAD_PENDIENTE_SOPORTE), Maestro.ASEG_CAUSA_NOVEDAD_PENDIENTE_SOPORTE);
        
        return tipos;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getDescripcionCorta() {
        if (descripcion != null && descripcion.length() > 32) {
            return descripcion.substring(0, 32);
        } else {
            return descripcion;
        }
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isActivo() {
        return activo;
    }

    public String getActivoStr() {
        return (isActivo()) ? "SI" : "NO";
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public MaestroAccion getMaestroAccion() {
        if (maestroAccion == null) {
            maestroAccion = new MaestroAccion();
        }
        return maestroAccion;
    }

    public void setMaestroAccion(MaestroAccion maestroAccion) {
        this.maestroAccion = maestroAccion;
    }

    @Override
    public String toString() {
        return "Maestro{" + "id=" + id + ", tipo=" + getTipoStr() + ", valor=" + valor + ", nombre=" + nombre + ", descripcion=" + descripcion + ", activo=" + getActivoStr() + ", maestroAccion=" + maestroAccion + '}';
    }

}
