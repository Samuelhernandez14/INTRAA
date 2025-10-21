package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaEntesControl.class)
public abstract class MaEntesControl_ {

	public static volatile SingularAttribute<MaEntesControl, Integer> idEnteControl;
	public static volatile SingularAttribute<MaEntesControl, String> nomEnteControl;
	public static volatile ListAttribute<MaEntesControl, PqeCasos> pqeCasosList;

	public static final String ID_ENTE_CONTROL = "idEnteControl";
	public static final String NOM_ENTE_CONTROL = "nomEnteControl";
	public static final String PQE_CASOS_LIST = "pqeCasosList";

}

