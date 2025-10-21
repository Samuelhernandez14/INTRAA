package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CtMipresEvaluacionProcedimientos.class)
public abstract class CtMipresEvaluacionProcedimientos_ {

	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, CtMipresPrescripcion> idMipresPrescripcion;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, String> numPrescripcionAsociada;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, Date> fecEvaluacion;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, String> analisis;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, Integer> cantAutorizar;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, String> consecutivoOrdenAsociada;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, Integer> idEvaluacionMipresProcedimiento;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, String> nombreUsuario;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, Integer> numOrden;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, String> numPrescripcion;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, String> causaNoEntrega;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, Integer> idGrupoServicio;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, String> consecutivoOrden;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, String> codGrupo;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, String> codEvaluacion;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, MaServicios> idServicio;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, String> codServicio;
	public static volatile SingularAttribute<CtMipresEvaluacionProcedimientos, String> conceptoEvaluacion;

	public static final String ID_MIPRES_PRESCRIPCION = "idMipresPrescripcion";
	public static final String NUM_PRESCRIPCION_ASOCIADA = "numPrescripcionAsociada";
	public static final String FEC_EVALUACION = "fecEvaluacion";
	public static final String ANALISIS = "analisis";
	public static final String CANT_AUTORIZAR = "cantAutorizar";
	public static final String CONSECUTIVO_ORDEN_ASOCIADA = "consecutivoOrdenAsociada";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String ID_EVALUACION_MIPRES_PROCEDIMIENTO = "idEvaluacionMipresProcedimiento";
	public static final String NOMBRE_USUARIO = "nombreUsuario";
	public static final String NUM_ORDEN = "numOrden";
	public static final String NUM_PRESCRIPCION = "numPrescripcion";
	public static final String CAUSA_NO_ENTREGA = "causaNoEntrega";
	public static final String ID_GRUPO_SERVICIO = "idGrupoServicio";
	public static final String CONSECUTIVO_ORDEN = "consecutivoOrden";
	public static final String COD_GRUPO = "codGrupo";
	public static final String COD_EVALUACION = "codEvaluacion";
	public static final String ID_SERVICIO = "idServicio";
	public static final String COD_SERVICIO = "codServicio";
	public static final String CONCEPTO_EVALUACION = "conceptoEvaluacion";

}

