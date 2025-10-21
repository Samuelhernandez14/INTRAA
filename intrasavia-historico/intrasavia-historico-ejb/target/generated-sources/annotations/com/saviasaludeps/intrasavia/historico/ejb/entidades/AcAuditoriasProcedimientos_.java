package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AcAuditoriasProcedimientos.class)
public abstract class AcAuditoriasProcedimientos_ {

	public static volatile SingularAttribute<AcAuditoriasProcedimientos, AcAuditorias> idAuditoria;
	public static volatile ListAttribute<AcAuditoriasProcedimientos, AcAuditoriasObjecionesGlosas> acAuditoriasObjecionesGlosasList;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, Integer> idProcedimiento;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, BigInteger> consecutivoProcedimiento;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, String> procedimientoPrincipal;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, BigDecimal> valorServicio;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, Long> numAuditoria;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, String> obsProcedimiento;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, String> tratamiento;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, String> estanciaProlongada;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, Integer> idGrupoServicio;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, String> patologia;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, String> descProcedimiento;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, String> codGrupo;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, MaServicios> idServicio;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, Date> fecProcesoProcedimiento;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, String> codServicio;
	public static volatile SingularAttribute<AcAuditoriasProcedimientos, Date> fecProcedimiento;

	public static final String ID_AUDITORIA = "idAuditoria";
	public static final String AC_AUDITORIAS_OBJECIONES_GLOSAS_LIST = "acAuditoriasObjecionesGlosasList";
	public static final String ID_PROCEDIMIENTO = "idProcedimiento";
	public static final String CONSECUTIVO_PROCEDIMIENTO = "consecutivoProcedimiento";
	public static final String PROCEDIMIENTO_PRINCIPAL = "procedimientoPrincipal";
	public static final String VALOR_SERVICIO = "valorServicio";
	public static final String NUM_AUDITORIA = "numAuditoria";
	public static final String OBS_PROCEDIMIENTO = "obsProcedimiento";
	public static final String TRATAMIENTO = "tratamiento";
	public static final String ESTANCIA_PROLONGADA = "estanciaProlongada";
	public static final String ID_GRUPO_SERVICIO = "idGrupoServicio";
	public static final String PATOLOGIA = "patologia";
	public static final String DESC_PROCEDIMIENTO = "descProcedimiento";
	public static final String COD_GRUPO = "codGrupo";
	public static final String ID_SERVICIO = "idServicio";
	public static final String FEC_PROCESO_PROCEDIMIENTO = "fecProcesoProcedimiento";
	public static final String COD_SERVICIO = "codServicio";
	public static final String FEC_PROCEDIMIENTO = "fecProcedimiento";

}

