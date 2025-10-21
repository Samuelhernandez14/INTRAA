package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(SomosUsuariosOperaciones.class)
public abstract class SomosUsuariosOperaciones_ {

	public static volatile SingularAttribute<SomosUsuariosOperaciones, Date> fechaHoraInactivo;
	public static volatile SingularAttribute<SomosUsuariosOperaciones, SomosOperaciones> somosOperacionesId;
	public static volatile SingularAttribute<SomosUsuariosOperaciones, Date> fechaHoraActivo;
	public static volatile SingularAttribute<SomosUsuariosOperaciones, SomosUsuarios> somosUsuariosId;
	public static volatile SingularAttribute<SomosUsuariosOperaciones, Integer> id;
	public static volatile SingularAttribute<SomosUsuariosOperaciones, Boolean> activo;

	public static final String FECHA_HORA_INACTIVO = "fechaHoraInactivo";
	public static final String SOMOS_OPERACIONES_ID = "somosOperacionesId";
	public static final String FECHA_HORA_ACTIVO = "fechaHoraActivo";
	public static final String SOMOS_USUARIOS_ID = "somosUsuariosId";
	public static final String ID = "id";
	public static final String ACTIVO = "activo";

}

