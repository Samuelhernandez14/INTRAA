package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmRespuestasGlosas.class)
public abstract class CmRespuestasGlosas_ {

	public static volatile SingularAttribute<CmRespuestasGlosas, String> estadoRespuestaGlosa;
	public static volatile SingularAttribute<CmRespuestasGlosas, BigInteger> numRadicaGlosa;
	public static volatile SingularAttribute<CmRespuestasGlosas, String> obsRespuestaGlosa;
	public static volatile SingularAttribute<CmRespuestasGlosas, BigDecimal> valorAceptadoIpsRespuestaGlosa;
	public static volatile SingularAttribute<CmRespuestasGlosas, BigDecimal> valorRespuestaGlosa;
	public static volatile SingularAttribute<CmRespuestasGlosas, CmCuentasMedicas> idCuentaMedica;
	public static volatile SingularAttribute<CmRespuestasGlosas, Date> fecContableRespuestaGlosa;
	public static volatile SingularAttribute<CmRespuestasGlosas, Integer> idRespuestasGlosas;
	public static volatile SingularAttribute<CmRespuestasGlosas, Date> fecRadicacionRespuestaGlosa;
	public static volatile SingularAttribute<CmRespuestasGlosas, BigInteger> numRadica;
	public static volatile SingularAttribute<CmRespuestasGlosas, Date> fecCobroGlosa;
	public static volatile ListAttribute<CmRespuestasGlosas, CmRespuestasGlosasDetalles> cmRespuestasGlosasDetallesList;
	public static volatile SingularAttribute<CmRespuestasGlosas, String> documentoRespuestaGlosa;
	public static volatile SingularAttribute<CmRespuestasGlosas, Date> fecProcesoRespuestaGlosa;
	public static volatile SingularAttribute<CmRespuestasGlosas, BigDecimal> valorAceptadoEpsRespuestaGlosa;

	public static final String ESTADO_RESPUESTA_GLOSA = "estadoRespuestaGlosa";
	public static final String NUM_RADICA_GLOSA = "numRadicaGlosa";
	public static final String OBS_RESPUESTA_GLOSA = "obsRespuestaGlosa";
	public static final String VALOR_ACEPTADO_IPS_RESPUESTA_GLOSA = "valorAceptadoIpsRespuestaGlosa";
	public static final String VALOR_RESPUESTA_GLOSA = "valorRespuestaGlosa";
	public static final String ID_CUENTA_MEDICA = "idCuentaMedica";
	public static final String FEC_CONTABLE_RESPUESTA_GLOSA = "fecContableRespuestaGlosa";
	public static final String ID_RESPUESTAS_GLOSAS = "idRespuestasGlosas";
	public static final String FEC_RADICACION_RESPUESTA_GLOSA = "fecRadicacionRespuestaGlosa";
	public static final String NUM_RADICA = "numRadica";
	public static final String FEC_COBRO_GLOSA = "fecCobroGlosa";
	public static final String CM_RESPUESTAS_GLOSAS_DETALLES_LIST = "cmRespuestasGlosasDetallesList";
	public static final String DOCUMENTO_RESPUESTA_GLOSA = "documentoRespuestaGlosa";
	public static final String FEC_PROCESO_RESPUESTA_GLOSA = "fecProcesoRespuestaGlosa";
	public static final String VALOR_ACEPTADO_EPS_RESPUESTA_GLOSA = "valorAceptadoEpsRespuestaGlosa";

}

