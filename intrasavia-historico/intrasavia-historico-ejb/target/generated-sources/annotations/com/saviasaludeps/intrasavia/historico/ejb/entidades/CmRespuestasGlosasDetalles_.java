package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmRespuestasGlosasDetalles.class)
public abstract class CmRespuestasGlosasDetalles_ {

	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, String> obsGlosaDetalle;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, Integer> cantServicio;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, Integer> item;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, String> descServicio;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, Date> fecPrestacion;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, Integer> idUsuario;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, BigInteger> numRadicaGlosa;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, String> nomUsuario;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, BigDecimal> valorAceptadoIpsRespuestaGlosa;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, String> numFactura;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, Integer> idRespuestaGlosaDetalle;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, Integer> itemGlosa;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, MaAmbitosAtencion> idAmbitoAtencion;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, String> crefi;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, AfAfiliados> idAfiliado;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, BigInteger> autorizacionDetectadaSistema;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, BigInteger> autorizacionRegistrada;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, String> contratoAfil;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, String> estadoItem;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, String> codGrupo;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, MaServicios> idServicio;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, String> codServicio;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, CmRespuestasGlosas> idRespuestaGlosa;
	public static volatile SingularAttribute<CmRespuestasGlosasDetalles, BigDecimal> valorAceptadoEpsRespuestaGlosa;

	public static final String OBS_GLOSA_DETALLE = "obsGlosaDetalle";
	public static final String CANT_SERVICIO = "cantServicio";
	public static final String ITEM = "item";
	public static final String DESC_SERVICIO = "descServicio";
	public static final String FEC_PRESTACION = "fecPrestacion";
	public static final String ID_USUARIO = "idUsuario";
	public static final String NUM_RADICA_GLOSA = "numRadicaGlosa";
	public static final String NOM_USUARIO = "nomUsuario";
	public static final String VALOR_ACEPTADO_IPS_RESPUESTA_GLOSA = "valorAceptadoIpsRespuestaGlosa";
	public static final String NUM_FACTURA = "numFactura";
	public static final String ID_RESPUESTA_GLOSA_DETALLE = "idRespuestaGlosaDetalle";
	public static final String ITEM_GLOSA = "itemGlosa";
	public static final String ID_AMBITO_ATENCION = "idAmbitoAtencion";
	public static final String CREFI = "crefi";
	public static final String ID_AFILIADO = "idAfiliado";
	public static final String AUTORIZACION_DETECTADA_SISTEMA = "autorizacionDetectadaSistema";
	public static final String AUTORIZACION_REGISTRADA = "autorizacionRegistrada";
	public static final String CONTRATO_AFIL = "contratoAfil";
	public static final String ESTADO_ITEM = "estadoItem";
	public static final String COD_GRUPO = "codGrupo";
	public static final String ID_SERVICIO = "idServicio";
	public static final String COD_SERVICIO = "codServicio";
	public static final String ID_RESPUESTA_GLOSA = "idRespuestaGlosa";
	public static final String VALOR_ACEPTADO_EPS_RESPUESTA_GLOSA = "valorAceptadoEpsRespuestaGlosa";

}

