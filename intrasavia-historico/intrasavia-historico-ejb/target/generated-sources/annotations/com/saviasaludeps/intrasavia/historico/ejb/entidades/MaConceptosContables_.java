package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaConceptosContables.class)
public abstract class MaConceptosContables_ {

	public static volatile ListAttribute<MaConceptosContables, CmConceptosContables> cmConceptosContablesList;
	public static volatile ListAttribute<MaConceptosContables, ReConciliacionRecobrosDetalles> reConciliacionRecobrosDetallesList;
	public static volatile SingularAttribute<MaConceptosContables, Integer> idConceptoContable;
	public static volatile ListAttribute<MaConceptosContables, MaServicios> maServiciosList;
	public static volatile ListAttribute<MaConceptosContables, MaServicios> maServiciosList1;
	public static volatile SingularAttribute<MaConceptosContables, Integer> codConceptoContable;
	public static volatile SingularAttribute<MaConceptosContables, Integer> res019A1;
	public static volatile SingularAttribute<MaConceptosContables, String> nomConceptoContable;

	public static final String CM_CONCEPTOS_CONTABLES_LIST = "cmConceptosContablesList";
	public static final String RE_CONCILIACION_RECOBROS_DETALLES_LIST = "reConciliacionRecobrosDetallesList";
	public static final String ID_CONCEPTO_CONTABLE = "idConceptoContable";
	public static final String MA_SERVICIOS_LIST = "maServiciosList";
	public static final String MA_SERVICIOS_LIST1 = "maServiciosList1";
	public static final String COD_CONCEPTO_CONTABLE = "codConceptoContable";
	public static final String RES019_A1 = "res019A1";
	public static final String NOM_CONCEPTO_CONTABLE = "nomConceptoContable";

}

