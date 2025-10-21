package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CtMipresEvaluacionMedicamentos.class)
public abstract class CtMipresEvaluacionMedicamentos_ {

	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, String> numPrescripcionAsociada;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, String> analisis;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, String> consecutivoOrdenAsociada;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, String> nombreUsuario;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, String> numPrescripcion;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, String> causaNoEntrega;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Boolean> requiereCantidadDiferida;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> idEvaluacionMipresMedicamento;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, String> grupoTerapeutico;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, String> conceptoEvaluacion;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> canAutorizada8;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, CtMipresPrescripcion> idMipresPrescripcion;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> canAutorizada9;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> canAutorizada6;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Date> fecEvaluacion;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> canAutorizada7;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> canAutorizada4;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> canAutorizada5;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> canAutorizada2;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> canAutorizada3;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> canAutorizada1;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> numOrden;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> idGrupoServicio;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, String> consecutivoOrden;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> canAutorizada10;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> cantidadAutorizar;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> canAutorizada12;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, Integer> canAutorizada11;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, String> codGrupo;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, String> codEvaluacion;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, MaServicios> idServicio;
	public static volatile SingularAttribute<CtMipresEvaluacionMedicamentos, String> codServicio;

	public static final String NUM_PRESCRIPCION_ASOCIADA = "numPrescripcionAsociada";
	public static final String ANALISIS = "analisis";
	public static final String CONSECUTIVO_ORDEN_ASOCIADA = "consecutivoOrdenAsociada";
	public static final String NOMBRE_USUARIO = "nombreUsuario";
	public static final String NUM_PRESCRIPCION = "numPrescripcion";
	public static final String CAUSA_NO_ENTREGA = "causaNoEntrega";
	public static final String REQUIERE_CANTIDAD_DIFERIDA = "requiereCantidadDiferida";
	public static final String ID_EVALUACION_MIPRES_MEDICAMENTO = "idEvaluacionMipresMedicamento";
	public static final String GRUPO_TERAPEUTICO = "grupoTerapeutico";
	public static final String CONCEPTO_EVALUACION = "conceptoEvaluacion";
	public static final String CAN_AUTORIZADA8 = "canAutorizada8";
	public static final String ID_MIPRES_PRESCRIPCION = "idMipresPrescripcion";
	public static final String CAN_AUTORIZADA9 = "canAutorizada9";
	public static final String CAN_AUTORIZADA6 = "canAutorizada6";
	public static final String FEC_EVALUACION = "fecEvaluacion";
	public static final String CAN_AUTORIZADA7 = "canAutorizada7";
	public static final String CAN_AUTORIZADA4 = "canAutorizada4";
	public static final String CAN_AUTORIZADA5 = "canAutorizada5";
	public static final String CAN_AUTORIZADA2 = "canAutorizada2";
	public static final String CAN_AUTORIZADA3 = "canAutorizada3";
	public static final String CAN_AUTORIZADA1 = "canAutorizada1";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String NUM_ORDEN = "numOrden";
	public static final String ID_GRUPO_SERVICIO = "idGrupoServicio";
	public static final String CONSECUTIVO_ORDEN = "consecutivoOrden";
	public static final String CAN_AUTORIZADA10 = "canAutorizada10";
	public static final String CANTIDAD_AUTORIZAR = "cantidadAutorizar";
	public static final String CAN_AUTORIZADA12 = "canAutorizada12";
	public static final String CAN_AUTORIZADA11 = "canAutorizada11";
	public static final String COD_GRUPO = "codGrupo";
	public static final String COD_EVALUACION = "codEvaluacion";
	public static final String ID_SERVICIO = "idServicio";
	public static final String COD_SERVICIO = "codServicio";

}

