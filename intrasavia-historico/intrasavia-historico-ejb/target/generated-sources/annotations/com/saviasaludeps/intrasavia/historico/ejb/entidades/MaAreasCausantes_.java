package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaAreasCausantes.class)
public abstract class MaAreasCausantes_ {

	public static volatile SingularAttribute<MaAreasCausantes, Integer> idAreaCausante;
	public static volatile SingularAttribute<MaAreasCausantes, String> nomAreaCausante;
	public static volatile ListAttribute<MaAreasCausantes, PqeCasos> pqeCasosList;

	public static final String ID_AREA_CAUSANTE = "idAreaCausante";
	public static final String NOM_AREA_CAUSANTE = "nomAreaCausante";
	public static final String PQE_CASOS_LIST = "pqeCasosList";

}

