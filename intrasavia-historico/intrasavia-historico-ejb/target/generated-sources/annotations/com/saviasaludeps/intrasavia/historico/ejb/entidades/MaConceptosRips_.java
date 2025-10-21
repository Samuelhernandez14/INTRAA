package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaConceptosRips.class)
public abstract class MaConceptosRips_ {

	public static volatile SingularAttribute<MaConceptosRips, String> nomConceptoRips;
	public static volatile SingularAttribute<MaConceptosRips, Integer> idConceptoRips;
	public static volatile ListAttribute<MaConceptosRips, CmRipsServiciosAgrupados> cmRipsServiciosAgrupadosList;
	public static volatile SingularAttribute<MaConceptosRips, String> codConceptoRips;

	public static final String NOM_CONCEPTO_RIPS = "nomConceptoRips";
	public static final String ID_CONCEPTO_RIPS = "idConceptoRips";
	public static final String CM_RIPS_SERVICIOS_AGRUPADOS_LIST = "cmRipsServiciosAgrupadosList";
	public static final String COD_CONCEPTO_RIPS = "codConceptoRips";

}

