package com.saviasaludeps.intrasavia.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PlmeActividades.class)
public abstract class PlmeActividades_ {

	public static volatile ListAttribute<PlmeActividades, PlmeSeguimientos> plmeSeguimientosList;
	public static volatile ListAttribute<PlmeActividades, PlmeAdjuntos> plmeAdjuntosList;
	public static volatile SingularAttribute<PlmeActividades, Integer> id;
	public static volatile SingularAttribute<PlmeActividades, PlmePlanes> plmePlanesId;
	public static volatile SingularAttribute<PlmeActividades, PlmePlanCompetencias> plmePlanCompetenciasId;

	public static final String PLME_SEGUIMIENTOS_LIST = "plmeSeguimientosList";
	public static final String PLME_ADJUNTOS_LIST = "plmeAdjuntosList";
	public static final String ID = "id";
	public static final String PLME_PLANES_ID = "plmePlanesId";
	public static final String PLME_PLAN_COMPETENCIAS_ID = "plmePlanCompetenciasId";

}

