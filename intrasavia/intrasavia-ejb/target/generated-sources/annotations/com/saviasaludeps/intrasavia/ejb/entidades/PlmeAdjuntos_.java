package com.saviasaludeps.intrasavia.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PlmeAdjuntos.class)
public abstract class PlmeAdjuntos_ {

	public static volatile SingularAttribute<PlmeAdjuntos, Integer> id;
	public static volatile SingularAttribute<PlmeAdjuntos, PlmePlanes> plmePlanesId;
	public static volatile SingularAttribute<PlmeAdjuntos, PlmeActividades> plmeActividadesId;

	public static final String ID = "id";
	public static final String PLME_PLANES_ID = "plmePlanesId";
	public static final String PLME_ACTIVIDADES_ID = "plmeActividadesId";

}

