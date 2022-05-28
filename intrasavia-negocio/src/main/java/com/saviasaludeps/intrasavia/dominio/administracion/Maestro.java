/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.administracion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author rpalacic
 */
public class Maestro extends Auditoria {

    //General
    public static final String GN_NINGUNO = "00";
    public static final String GN_SEXO = "01";
    public static final String GN_TIPO_DOCUMENTO = "02";

    //Registros
    public static final String REG_CARGO = "03";
    public static final String REG_TIPO_PERSONA = "04";
    public static final String REG_TIPO_SISTEMA = "05";
    public static final String REG_TIPO_HISTORICO_PERSONA = "06";
    public static final String REG_TIPO_AREA = "10";
    public static final String REG_SEDES = "35";
    public static final String REG_ESTADO_PERSONA = "36";

    //Financiero
    public static final String FI_TIPO_ORDEN = "07";
    public static final String FI_TIPO_ACTA = "08";
    public static final String FI_UNIDAD_MEDIDA = "09";

    //Recobros tutelas
    public static final String REC_TUT_AMBITO = "11";
    public static final String REC_TUT_TECNOLOGIA = "12";
    public static final String REC_TUT_FALLO_PLATAFORMA = "13";
    public static final String REC_TUT_ESTADO_TECNOLOGIA = "14";
    public static final String REC_TUT_DECICISION_EVALUADOR_INTEGRA = "15";
    public static final String REC_TUT_GRUPO_RIESGO_PACIENTE = "16";
    public static final String REC_TUT_TECNOLOGIA_CUBIERTA_FALLO = "17";
    public static final String REC_TUT_DECISION_RECOBRO = "18";
    public static final String REC_TUT_PRESCRIPCION_FORMULA = "19";

    //Gestón de solicitudes
    public static final String GES_SOL_TIPO_ESTADO_SOLICITUD = "20";

    //2020-04-13 jyperez Aseguramiento
    public static final String ASEG_ESTADO_AFILIACION = "21";
    public static final String ASEG_GRUPO_POBLACIONAL = "22";
    public static final String ASEG_ORIGEN_AFILIADO = "23";
    public static final String ASEG_CAUSA_NOVEDAD_ACTIVACION = "24";
    public static final String ASEG_CAJA_COMPENSACION = "25";
    public static final String ASEG_ARL = "26";
    public static final String ASEG_AFP = "27";
    public static final String ASEG_ACTIVIDAD_ECONOMICA = "28";
    public static final String ASEG_CAUSA_NOVEDAD_RETIRO = "29";
    public static final String ASEG_CAUSA_NOVEDAD_SUSPENSION = "30";
    public static final String ASEG_CAUSA_NOVEDAD_FALLECIDO = "31";
    public static final String ASEG_CAUSA_NOVEDAD_PENDIENTE_SOPORTE = "32";
    public static final String ASEG_TIPO_DOCUMENTO = "33";
    public static final String ASEG_EPS = "34";

    //Programas Especiales
    public static final String PE_DIAGNOSTICO = "39";
    public static final String PE_REGION_CORPORAL = "37";
    public static final String PE_MEDIO_DIAGNOSTICO = "38";
    public static final String PE_CAUSA_ESTADO_ACTIVO = "40";
    public static final String PE_CAUSA_ESTADO_INACTIVO = "41";

    private Integer id;
    private String tipo = "";
    private MaestroTipo maestroTipo;
    private String valor = "";
    private String nombre = "";
    private String descripcion = "";
    private boolean activo = true;
    private static LinkedHashMap<String, String> tipos = new LinkedHashMap<>();
    private List<Maestro> maestroPadres;
    private List<MaestroAccion> maestroAcciones;

    public Maestro() {
    }

    public Maestro(Integer id) {
        this.id = id;
    }

    public Maestro(Integer id, String nombre, String tipo, String valor, String descripcion, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.valor = valor;
        this.descripcion = descripcion;
        this.activo = activo;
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

    public static String getTipoStr(String tipo) {
        return tipos.get(tipo);
    }

    public MaestroTipo getMaestroTipo() {
        if (maestroTipo == null) {
            maestroTipo = new MaestroTipo();
        }
        return maestroTipo;
    }

    public void setMaestroTipo(MaestroTipo maestroTipo) {
        this.maestroTipo = maestroTipo;
    }

    public static LinkedHashMap<String, String> getTipos() {
        return tipos;
    }

    public static LinkedHashMap<String, String> getTiposListar() {
        LinkedHashMap<String, String> tiposLista = new LinkedHashMap();
        for (Map.Entry<String, String> entry : tipos.entrySet()) {
            tiposLista.put(entry.getValue(), entry.getKey());
        }
        return tiposLista;
    }

    public static Map<String, String> getTipoDependencia() {
        Map<String, String> tipos = new LinkedHashMap<>();
        return tipos;
    }

    public static Map<String, Integer> getTipoAcciones() {
        Map<String, Integer> tiposAcciones = new LinkedHashMap<>();
        return tiposAcciones;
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

    /**
     * Valida si este maestro contiene una accion
     *
     * @param id (int) id de la accion a validar
     * @return (boolean) indica si la eccion está contenida o no
     */
    public boolean contieneAccion(int id) {
        boolean contiene = false;
        if (maestroAcciones != null) {
            for (MaestroAccion accion : maestroAcciones) {
                if (accion.getId() == id) {
                    contiene = true;
                    break;
                }
            }
        }
        return contiene;
    }

    public List<MaestroAccion> getMaestroAcciones() {
        return maestroAcciones;
    }

    public void setMaestroAcciones(List<MaestroAccion> maestroAcciones) {
        this.maestroAcciones = maestroAcciones;
    }

    public List<Maestro> getMaestroPadres() {
        return maestroPadres;
    }

    public void setMaestroPadres(List<Maestro> maestroPadres) {
        this.maestroPadres = maestroPadres;
    }

    @Override
    public String toString() {
//        return "Maestro{" + "id=" + id + ", tipo=" + getTipo() + ", valor=" + valor + ", nombre=" + nombre + ", descripcion=" + descripcion + ", activo=" + getActivoStr() + ", maestroAccion=" + maestroAccion + '}';
        return "Maestro{" + "id=" + id + ", tipo=" + getTipo() + ", valor=" + valor + ", nombre=" + nombre + ", descripcion=" + descripcion + ", activo=" + getActivoStr() + '}';
    }

}
