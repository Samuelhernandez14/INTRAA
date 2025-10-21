package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigInteger;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AcAuditoriasObjecionesGlosas.class)
public abstract class AcAuditoriasObjecionesGlosas_ {

	public static volatile SingularAttribute<AcAuditoriasObjecionesGlosas, AcAuditorias> idAuditoria;
	public static volatile SingularAttribute<AcAuditoriasObjecionesGlosas, Date> fecProcesoObjecion;
	public static volatile SingularAttribute<AcAuditoriasObjecionesGlosas, String> factura;
	public static volatile SingularAttribute<AcAuditoriasObjecionesGlosas, AcAuditoriasProcedimientos> idProcedimiento;
	public static volatile SingularAttribute<AcAuditoriasObjecionesGlosas, BigInteger> consecutivoProcedimiento;
	public static volatile SingularAttribute<AcAuditoriasObjecionesGlosas, String> objecion;
	public static volatile SingularAttribute<AcAuditoriasObjecionesGlosas, String> valor;
	public static volatile SingularAttribute<AcAuditoriasObjecionesGlosas, Integer> idObjecionGlosa;
	public static volatile SingularAttribute<AcAuditoriasObjecionesGlosas, BigInteger> consecutivoGlosa;
	public static volatile SingularAttribute<AcAuditoriasObjecionesGlosas, Long> numAuditoria;
	public static volatile SingularAttribute<AcAuditoriasObjecionesGlosas, String> medicoTratante;

	public static final String ID_AUDITORIA = "idAuditoria";
	public static final String FEC_PROCESO_OBJECION = "fecProcesoObjecion";
	public static final String FACTURA = "factura";
	public static final String ID_PROCEDIMIENTO = "idProcedimiento";
	public static final String CONSECUTIVO_PROCEDIMIENTO = "consecutivoProcedimiento";
	public static final String OBJECION = "objecion";
	public static final String VALOR = "valor";
	public static final String ID_OBJECION_GLOSA = "idObjecionGlosa";
	public static final String CONSECUTIVO_GLOSA = "consecutivoGlosa";
	public static final String NUM_AUDITORIA = "numAuditoria";
	public static final String MEDICO_TRATANTE = "medicoTratante";

}

