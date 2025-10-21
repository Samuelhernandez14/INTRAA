package com.saviasaludeps.intrasavia.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Permisos.class)
public abstract class Permisos_ {

	public static volatile SingularAttribute<Permisos, String> privilegios;
	public static volatile SingularAttribute<Permisos, Modulos> modulos;
	public static volatile SingularAttribute<Permisos, Perfiles> perfiles;
	public static volatile SingularAttribute<Permisos, PermisosPK> permisosPK;

	public static final String PRIVILEGIOS = "privilegios";
	public static final String MODULOS = "modulos";
	public static final String PERFILES = "perfiles";
	public static final String PERMISOS_PK = "permisosPK";

}

