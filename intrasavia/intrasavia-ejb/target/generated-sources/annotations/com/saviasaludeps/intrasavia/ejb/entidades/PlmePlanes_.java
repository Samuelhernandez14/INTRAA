package com.saviasaludeps.intrasavia.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PlmePlanes.class)
public abstract class PlmePlanes_ {

	public static volatile ListAttribute<PlmePlanes, PlmeActividades> plmeActividadesList;
	public static volatile ListAttribute<PlmePlanes, PlmeSeguimientos> plmeSeguimientosList;
	public static volatile ListAttribute<PlmePlanes, PlmePlanCompetencias> plmePlanCompetenciasList;
	public static volatile ListAttribute<PlmePlanes, PlmeAdjuntos> plmeAdjuntosList;
	public static volatile SingularAttribute<PlmePlanes, Integer> id;

	public static final String PLME_ACTIVIDADES_LIST = "plmeActividadesList";
	public static final String PLME_SEGUIMIENTOS_LIST = "plmeSeguimientosList";
	public static final String PLME_PLAN_COMPETENCIAS_LIST = "plmePlanCompetenciasList";
	public static final String PLME_ADJUNTOS_LIST = "plmeAdjuntosList";
	public static final String ID = "id";

}

