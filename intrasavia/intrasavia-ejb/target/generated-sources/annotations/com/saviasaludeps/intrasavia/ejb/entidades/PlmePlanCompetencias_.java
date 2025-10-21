package com.saviasaludeps.intrasavia.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PlmePlanCompetencias.class)
public abstract class PlmePlanCompetencias_ {

	public static volatile ListAttribute<PlmePlanCompetencias, PlmeActividades> plmeActividadesList;
	public static volatile SingularAttribute<PlmePlanCompetencias, Integer> id;
	public static volatile SingularAttribute<PlmePlanCompetencias, PlmePlanes> plmePlanesId;
	public static volatile SingularAttribute<PlmePlanCompetencias, EvdeFormularios> evdeFormulariosId;

	public static final String PLME_ACTIVIDADES_LIST = "plmeActividadesList";
	public static final String ID = "id";
	public static final String PLME_PLANES_ID = "plmePlanesId";
	public static final String EVDE_FORMULARIOS_ID = "evdeFormulariosId";

}

