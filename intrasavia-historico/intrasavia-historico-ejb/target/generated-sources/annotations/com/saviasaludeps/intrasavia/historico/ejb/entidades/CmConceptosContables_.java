package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigDecimal;
import java.math.BigInteger;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmConceptosContables.class)
public abstract class CmConceptosContables_ {

	public static volatile SingularAttribute<CmConceptosContables, Integer> codConcepto;
	public static volatile SingularAttribute<CmConceptosContables, Integer> item;
	public static volatile SingularAttribute<CmConceptosContables, BigInteger> numRadica;
	public static volatile SingularAttribute<CmConceptosContables, Integer> idConceptoContable;
	public static volatile SingularAttribute<CmConceptosContables, MaConceptosContables> idMaConceptoContable;
	public static volatile ListAttribute<CmConceptosContables, CmCuentasMedicasDetalles> cmCuentasMedicasDetallesList;
	public static volatile SingularAttribute<CmConceptosContables, BigDecimal> porcentaje;

	public static final String COD_CONCEPTO = "codConcepto";
	public static final String ITEM = "item";
	public static final String NUM_RADICA = "numRadica";
	public static final String ID_CONCEPTO_CONTABLE = "idConceptoContable";
	public static final String ID_MA_CONCEPTO_CONTABLE = "idMaConceptoContable";
	public static final String CM_CUENTAS_MEDICAS_DETALLES_LIST = "cmCuentasMedicasDetallesList";
	public static final String PORCENTAJE = "porcentaje";

}

