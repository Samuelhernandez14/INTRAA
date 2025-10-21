package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(SomosAccesos.class)
public abstract class SomosAccesos_ {

	public static volatile SingularAttribute<SomosAccesos, Integer> tipo;
	public static volatile SingularAttribute<SomosAccesos, SomosUsuarios> somosUsuariosId;
	public static volatile SingularAttribute<SomosAccesos, Integer> id;
	public static volatile SingularAttribute<SomosAccesos, Date> fechaHoraAcceso;

	public static final String TIPO = "tipo";
	public static final String SOMOS_USUARIOS_ID = "somosUsuariosId";
	public static final String ID = "id";
	public static final String FECHA_HORA_ACCESO = "fechaHoraAcceso";

}

