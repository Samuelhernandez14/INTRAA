package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaMotivosPqrsf.class)
public abstract class MaMotivosPqrsf_ {

	public static volatile ListAttribute<MaMotivosPqrsf, PqeCasosSeguimiento> pqeCasosSeguimientoList;
	public static volatile ListAttribute<MaMotivosPqrsf, PqeCasos> pqeCasosList;
	public static volatile SingularAttribute<MaMotivosPqrsf, String> nomMotivoPqrsf;
	public static volatile SingularAttribute<MaMotivosPqrsf, Integer> idMotivoPqrsf;

	public static final String PQE_CASOS_SEGUIMIENTO_LIST = "pqeCasosSeguimientoList";
	public static final String PQE_CASOS_LIST = "pqeCasosList";
	public static final String NOM_MOTIVO_PQRSF = "nomMotivoPqrsf";
	public static final String ID_MOTIVO_PQRSF = "idMotivoPqrsf";

}

