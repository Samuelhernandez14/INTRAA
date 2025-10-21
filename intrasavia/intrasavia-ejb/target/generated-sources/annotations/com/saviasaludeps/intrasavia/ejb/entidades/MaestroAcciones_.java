package com.saviasaludeps.intrasavia.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaestroAcciones.class)
public abstract class MaestroAcciones_ {

	public static volatile SingularAttribute<MaestroAcciones, String> descripcion;
	public static volatile ListAttribute<MaestroAcciones, Maestros> maestrosList;
	public static volatile SingularAttribute<MaestroAcciones, Integer> id;
	public static volatile SingularAttribute<MaestroAcciones, Integer> grupoId;
	public static volatile SingularAttribute<MaestroAcciones, String> nombre;
	public static volatile SingularAttribute<MaestroAcciones, String> maestrosTipo;

	public static final String DESCRIPCION = "descripcion";
	public static final String MAESTROS_LIST = "maestrosList";
	public static final String ID = "id";
	public static final String GRUPO_ID = "grupoId";
	public static final String NOMBRE = "nombre";
	public static final String MAESTROS_TIPO = "maestrosTipo";

}

