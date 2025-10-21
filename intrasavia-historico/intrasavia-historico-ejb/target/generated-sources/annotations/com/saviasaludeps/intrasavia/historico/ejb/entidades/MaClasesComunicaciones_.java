package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaClasesComunicaciones.class)
public abstract class MaClasesComunicaciones_ {

	public static volatile SingularAttribute<MaClasesComunicaciones, String> nomClaseComunicacion;
	public static volatile ListAttribute<MaClasesComunicaciones, PqeCasos> pqeCasosList;
	public static volatile SingularAttribute<MaClasesComunicaciones, Integer> idClaseComunicacion;

	public static final String NOM_CLASE_COMUNICACION = "nomClaseComunicacion";
	public static final String PQE_CASOS_LIST = "pqeCasosList";
	public static final String ID_CLASE_COMUNICACION = "idClaseComunicacion";

}

