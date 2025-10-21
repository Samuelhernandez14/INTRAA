package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaServicios.class)
public abstract class MaServicios_ {

	public static volatile SingularAttribute<MaServicios, String> clasificacionContable;
	public static volatile ListAttribute<MaServicios, CtCtcProcedimientos> ctCtcProcedimientosList;
	public static volatile ListAttribute<MaServicios, CtMipresEvaluacionNutricionales> ctMipresEvaluacionNutricionalesList;
	public static volatile SingularAttribute<MaServicios, String> tipoServicio;
	public static volatile SingularAttribute<MaServicios, String> abreviatura;
	public static volatile ListAttribute<MaServicios, AcAuditoriasProcedimientos> acAuditoriasProcedimientosList;
	public static volatile SingularAttribute<MaServicios, String> registroSanitario;
	public static volatile ListAttribute<MaServicios, AuAnexo4> auAnexo4List;
	public static volatile SingularAttribute<MaServicios, String> nomServicio;
	public static volatile SingularAttribute<MaServicios, Integer> codConceptoContableCapita;
	public static volatile SingularAttribute<MaServicios, String> codEntidad;
	public static volatile ListAttribute<MaServicios, CoContratosIpsDetalle> coContratosIpsDetalleList;
	public static volatile SingularAttribute<MaServicios, Character> complejidad;
	public static volatile ListAttribute<MaServicios, CtMipresEvaluacionMedicamentos> ctMipresEvaluacionMedicamentosList;
	public static volatile SingularAttribute<MaServicios, MaConceptosContables> idConceptoContableEvento;
	public static volatile ListAttribute<MaServicios, AuAnexo3> auAnexo3List;
	public static volatile ListAttribute<MaServicios, CmHomoloMedicamentos> cmHomoloMedicamentosList;
	public static volatile SingularAttribute<MaServicios, String> vitalDisponible;
	public static volatile SingularAttribute<MaServicios, String> obsServicio;
	public static volatile SingularAttribute<MaServicios, String> codEntidadSinPuntos;
	public static volatile SingularAttribute<MaServicios, String> descTecnologia;
	public static volatile ListAttribute<MaServicios, RexRecobros> rexRecobrosList;
	public static volatile ListAttribute<MaServicios, CtMipresEvaluacionComplementarios> ctMipresEvaluacionComplementariosList;
	public static volatile ListAttribute<MaServicios, CtCtcProcedimientos> ctCtcProcedimientosList1;
	public static volatile SingularAttribute<MaServicios, Character> aplicaEspecialidad;
	public static volatile ListAttribute<MaServicios, CtMipresEvaluacionDispositivos> ctMipresEvaluacionDispositivosList;
	public static volatile SingularAttribute<MaServicios, Integer> codConceptoContableEvento;
	public static volatile SingularAttribute<MaServicios, String> formulaMagistral;
	public static volatile ListAttribute<MaServicios, CtMipresEvaluacionProcedimientos> ctMipresEvaluacionProcedimientosList;
	public static volatile SingularAttribute<MaServicios, String> estadoServicio;
	public static volatile ListAttribute<MaServicios, RexConciliacionesRecobrosDetalles> rexConciliacionesRecobrosDetallesList;
	public static volatile ListAttribute<MaServicios, AcAuditoriasEvoluciones> acAuditoriasEvolucionesList;
	public static volatile ListAttribute<MaServicios, CmRipsProcedimientos> cmRipsProcedimientosList;
	public static volatile ListAttribute<MaServicios, AuAnexo4LogAutorizaciones> auAnexo4LogAutorizacionesList;
	public static volatile SingularAttribute<MaServicios, MaConceptosContables> idConceptoContableCapita;
	public static volatile SingularAttribute<MaServicios, String> cum;
	public static volatile ListAttribute<MaServicios, CtCtcMedicamentos> ctCtcMedicamentosList;
	public static volatile SingularAttribute<MaServicios, Integer> idServicio;
	public static volatile SingularAttribute<MaServicios, String> codGrupo;
	public static volatile ListAttribute<MaServicios, CmRespuestasGlosasDetalles> cmRespuestasGlosasDetallesList;
	public static volatile SingularAttribute<MaServicios, String> codServicio;
	public static volatile ListAttribute<MaServicios, CtCtcMedicamentos> ctCtcMedicamentosList1;
	public static volatile ListAttribute<MaServicios, AuAnexo4LogAnulaciones> auAnexo4LogAnulacionesList;

	public static final String CLASIFICACION_CONTABLE = "clasificacionContable";
	public static final String CT_CTC_PROCEDIMIENTOS_LIST = "ctCtcProcedimientosList";
	public static final String CT_MIPRES_EVALUACION_NUTRICIONALES_LIST = "ctMipresEvaluacionNutricionalesList";
	public static final String TIPO_SERVICIO = "tipoServicio";
	public static final String ABREVIATURA = "abreviatura";
	public static final String AC_AUDITORIAS_PROCEDIMIENTOS_LIST = "acAuditoriasProcedimientosList";
	public static final String REGISTRO_SANITARIO = "registroSanitario";
	public static final String AU_ANEXO4_LIST = "auAnexo4List";
	public static final String NOM_SERVICIO = "nomServicio";
	public static final String COD_CONCEPTO_CONTABLE_CAPITA = "codConceptoContableCapita";
	public static final String COD_ENTIDAD = "codEntidad";
	public static final String CO_CONTRATOS_IPS_DETALLE_LIST = "coContratosIpsDetalleList";
	public static final String COMPLEJIDAD = "complejidad";
	public static final String CT_MIPRES_EVALUACION_MEDICAMENTOS_LIST = "ctMipresEvaluacionMedicamentosList";
	public static final String ID_CONCEPTO_CONTABLE_EVENTO = "idConceptoContableEvento";
	public static final String AU_ANEXO3_LIST = "auAnexo3List";
	public static final String CM_HOMOLO_MEDICAMENTOS_LIST = "cmHomoloMedicamentosList";
	public static final String VITAL_DISPONIBLE = "vitalDisponible";
	public static final String OBS_SERVICIO = "obsServicio";
	public static final String COD_ENTIDAD_SIN_PUNTOS = "codEntidadSinPuntos";
	public static final String DESC_TECNOLOGIA = "descTecnologia";
	public static final String REX_RECOBROS_LIST = "rexRecobrosList";
	public static final String CT_MIPRES_EVALUACION_COMPLEMENTARIOS_LIST = "ctMipresEvaluacionComplementariosList";
	public static final String CT_CTC_PROCEDIMIENTOS_LIST1 = "ctCtcProcedimientosList1";
	public static final String APLICA_ESPECIALIDAD = "aplicaEspecialidad";
	public static final String CT_MIPRES_EVALUACION_DISPOSITIVOS_LIST = "ctMipresEvaluacionDispositivosList";
	public static final String COD_CONCEPTO_CONTABLE_EVENTO = "codConceptoContableEvento";
	public static final String FORMULA_MAGISTRAL = "formulaMagistral";
	public static final String CT_MIPRES_EVALUACION_PROCEDIMIENTOS_LIST = "ctMipresEvaluacionProcedimientosList";
	public static final String ESTADO_SERVICIO = "estadoServicio";
	public static final String REX_CONCILIACIONES_RECOBROS_DETALLES_LIST = "rexConciliacionesRecobrosDetallesList";
	public static final String AC_AUDITORIAS_EVOLUCIONES_LIST = "acAuditoriasEvolucionesList";
	public static final String CM_RIPS_PROCEDIMIENTOS_LIST = "cmRipsProcedimientosList";
	public static final String AU_ANEXO4_LOG_AUTORIZACIONES_LIST = "auAnexo4LogAutorizacionesList";
	public static final String ID_CONCEPTO_CONTABLE_CAPITA = "idConceptoContableCapita";
	public static final String CUM = "cum";
	public static final String CT_CTC_MEDICAMENTOS_LIST = "ctCtcMedicamentosList";
	public static final String ID_SERVICIO = "idServicio";
	public static final String COD_GRUPO = "codGrupo";
	public static final String CM_RESPUESTAS_GLOSAS_DETALLES_LIST = "cmRespuestasGlosasDetallesList";
	public static final String COD_SERVICIO = "codServicio";
	public static final String CT_CTC_MEDICAMENTOS_LIST1 = "ctCtcMedicamentosList1";
	public static final String AU_ANEXO4_LOG_ANULACIONES_LIST = "auAnexo4LogAnulacionesList";

}

