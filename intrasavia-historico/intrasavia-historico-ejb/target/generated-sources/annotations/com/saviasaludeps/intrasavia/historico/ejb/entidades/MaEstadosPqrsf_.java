package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaEstadosPqrsf.class)
public abstract class MaEstadosPqrsf_ {

	public static volatile ListAttribute<MaEstadosPqrsf, PqeCasosSeguimiento> pqeCasosSeguimientoList;
	public static volatile SingularAttribute<MaEstadosPqrsf, String> nomEstadoPqrsf;
	public static volatile ListAttribute<MaEstadosPqrsf, PqeCasos> pqeCasosList;
	public static volatile SingularAttribute<MaEstadosPqrsf, Integer> idEstadoPqrsf;

	public static final String PQE_CASOS_SEGUIMIENTO_LIST = "pqeCasosSeguimientoList";
	public static final String NOM_ESTADO_PQRSF = "nomEstadoPqrsf";
	public static final String PQE_CASOS_LIST = "pqeCasosList";
	public static final String ID_ESTADO_PQRSF = "idEstadoPqrsf";

}

