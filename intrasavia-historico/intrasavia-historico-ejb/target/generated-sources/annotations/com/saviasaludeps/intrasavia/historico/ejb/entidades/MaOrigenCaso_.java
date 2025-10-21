package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaOrigenCaso.class)
public abstract class MaOrigenCaso_ {

	public static volatile SingularAttribute<MaOrigenCaso, Integer> idOrigenCaso;
	public static volatile SingularAttribute<MaOrigenCaso, String> nomOrigenCaso;
	public static volatile ListAttribute<MaOrigenCaso, PqeCasos> pqeCasosList;

	public static final String ID_ORIGEN_CASO = "idOrigenCaso";
	public static final String NOM_ORIGEN_CASO = "nomOrigenCaso";
	public static final String PQE_CASOS_LIST = "pqeCasosList";

}

