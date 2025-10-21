package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CtMipresEvaluacionNutricionales.class)
public abstract class CtMipresEvaluacionNutricionales_ {

	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, CtMipresPrescripcion> idMipresPrescripcion;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, String> numPrescripcionAsociada;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, Integer> idEvaluacionMipresNutricional;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, Date> fecEvaluacion;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, String> analisis;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, String> consecutivoOrdenAsociada;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, String> nomUsuario;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, Integer> numOrden;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, String> numPrescripcion;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, String> causaNoEntrega;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, Integer> idGrupoServicio;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, Integer> canAutorizar;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, String> consecutivoOrden;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, String> codGrupo;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, String> codEvaluacion;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, MaServicios> idServicio;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, String> codServicio;
	public static volatile SingularAttribute<CtMipresEvaluacionNutricionales, String> conceptoEvaluacion;

	public static final String ID_MIPRES_PRESCRIPCION = "idMipresPrescripcion";
	public static final String NUM_PRESCRIPCION_ASOCIADA = "numPrescripcionAsociada";
	public static final String ID_EVALUACION_MIPRES_NUTRICIONAL = "idEvaluacionMipresNutricional";
	public static final String FEC_EVALUACION = "fecEvaluacion";
	public static final String ANALISIS = "analisis";
	public static final String CONSECUTIVO_ORDEN_ASOCIADA = "consecutivoOrdenAsociada";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String NOM_USUARIO = "nomUsuario";
	public static final String NUM_ORDEN = "numOrden";
	public static final String NUM_PRESCRIPCION = "numPrescripcion";
	public static final String CAUSA_NO_ENTREGA = "causaNoEntrega";
	public static final String ID_GRUPO_SERVICIO = "idGrupoServicio";
	public static final String CAN_AUTORIZAR = "canAutorizar";
	public static final String CONSECUTIVO_ORDEN = "consecutivoOrden";
	public static final String COD_GRUPO = "codGrupo";
	public static final String COD_EVALUACION = "codEvaluacion";
	public static final String ID_SERVICIO = "idServicio";
	public static final String COD_SERVICIO = "codServicio";
	public static final String CONCEPTO_EVALUACION = "conceptoEvaluacion";

}

