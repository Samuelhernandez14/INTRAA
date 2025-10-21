package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmRadicados.class)
public abstract class CmRadicados_ {

	public static volatile SingularAttribute<CmRadicados, Integer> radicado;
	public static volatile SingularAttribute<CmRadicados, CmGlosaRespuestas> cmGlosaRespuestasId;
	public static volatile SingularAttribute<CmRadicados, String> usuarioCrea;
	public static volatile ListAttribute<CmRadicados, CmSincronizacionEncabezados> cmSincronizacionEncabezadosList;
	public static volatile SingularAttribute<CmRadicados, CmConciliaciones> cmConciliacionesId;
	public static volatile SingularAttribute<CmRadicados, Boolean> estadoRadicado;
	public static volatile SingularAttribute<CmRadicados, String> terminalCrea;
	public static volatile SingularAttribute<CmRadicados, Date> fechaHoraCrea;
	public static volatile ListAttribute<CmRadicados, CmSincronizaciones> cmSincronizacionesList;
	public static volatile SingularAttribute<CmRadicados, Integer> id;

	public static final String RADICADO = "radicado";
	public static final String CM_GLOSA_RESPUESTAS_ID = "cmGlosaRespuestasId";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String CM_SINCRONIZACION_ENCABEZADOS_LIST = "cmSincronizacionEncabezadosList";
	public static final String CM_CONCILIACIONES_ID = "cmConciliacionesId";
	public static final String ESTADO_RADICADO = "estadoRadicado";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String CM_SINCRONIZACIONES_LIST = "cmSincronizacionesList";
	public static final String ID = "id";

}

