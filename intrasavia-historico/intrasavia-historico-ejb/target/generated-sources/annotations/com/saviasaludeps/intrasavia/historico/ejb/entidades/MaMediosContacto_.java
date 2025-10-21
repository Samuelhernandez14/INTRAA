package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaMediosContacto.class)
public abstract class MaMediosContacto_ {

	public static volatile SingularAttribute<MaMediosContacto, String> nomMedioContacto;
	public static volatile ListAttribute<MaMediosContacto, PqeCasos> pqeCasosList;
	public static volatile SingularAttribute<MaMediosContacto, Integer> idMedioContacto;

	public static final String NOM_MEDIO_CONTACTO = "nomMedioContacto";
	public static final String PQE_CASOS_LIST = "pqeCasosList";
	public static final String ID_MEDIO_CONTACTO = "idMedioContacto";

}

