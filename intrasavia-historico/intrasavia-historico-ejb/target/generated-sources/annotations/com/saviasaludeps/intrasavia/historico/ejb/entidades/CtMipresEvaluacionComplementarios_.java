package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CtMipresEvaluacionComplementarios.class)
public abstract class CtMipresEvaluacionComplementarios_ {

	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, CtMipresPrescripcion> idMipresPrescripcion;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, String> numPrescripcionAsociada;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, Date> fecEvaluacion;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, String> analisis;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, String> consecutivoOrdenAsociada;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, String> nombreUsuario;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, Integer> numOrden;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, String> numPrescripcion;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, String> causaNoEntrega;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, Integer> idGrupoServicio;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, Integer> canAutorizar;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, String> consecutivoOrden;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, String> codGrupo;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, String> codEvaluacion;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, MaServicios> idServicio;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, Integer> idEvaluacionMipresComplementario;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, String> codServicio;
	public static volatile SingularAttribute<CtMipresEvaluacionComplementarios, String> conceptoEvaluacion;

	public static final String ID_MIPRES_PRESCRIPCION = "idMipresPrescripcion";
	public static final String NUM_PRESCRIPCION_ASOCIADA = "numPrescripcionAsociada";
	public static final String FEC_EVALUACION = "fecEvaluacion";
	public static final String ANALISIS = "analisis";
	public static final String CONSECUTIVO_ORDEN_ASOCIADA = "consecutivoOrdenAsociada";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String NOMBRE_USUARIO = "nombreUsuario";
	public static final String NUM_ORDEN = "numOrden";
	public static final String NUM_PRESCRIPCION = "numPrescripcion";
	public static final String CAUSA_NO_ENTREGA = "causaNoEntrega";
	public static final String ID_GRUPO_SERVICIO = "idGrupoServicio";
	public static final String CAN_AUTORIZAR = "canAutorizar";
	public static final String CONSECUTIVO_ORDEN = "consecutivoOrden";
	public static final String COD_GRUPO = "codGrupo";
	public static final String COD_EVALUACION = "codEvaluacion";
	public static final String ID_SERVICIO = "idServicio";
	public static final String ID_EVALUACION_MIPRES_COMPLEMENTARIO = "idEvaluacionMipresComplementario";
	public static final String COD_SERVICIO = "codServicio";
	public static final String CONCEPTO_EVALUACION = "conceptoEvaluacion";

}

