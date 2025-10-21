package com.saviasaludeps.intrasavia.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PlmeSeguimientos.class)
public abstract class PlmeSeguimientos_ {

	public static volatile SingularAttribute<PlmeSeguimientos, Integer> id;
	public static volatile SingularAttribute<PlmeSeguimientos, PlmePlanes> plmePlanesId;
	public static volatile SingularAttribute<PlmeSeguimientos, PlmeActividades> plmeActividadesId;

	public static final String ID = "id";
	public static final String PLME_PLANES_ID = "plmePlanesId";
	public static final String PLME_ACTIVIDADES_ID = "plmeActividadesId";

}

