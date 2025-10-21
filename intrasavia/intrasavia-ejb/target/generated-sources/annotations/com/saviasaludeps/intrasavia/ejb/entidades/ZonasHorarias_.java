package com.saviasaludeps.intrasavia.ejb.entidades;

import java.math.BigDecimal;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ZonasHorarias.class)
public abstract class ZonasHorarias_ {

	public static volatile ListAttribute<ZonasHorarias, Usuarios> usuariosList;
	public static volatile SingularAttribute<ZonasHorarias, String> codigo;
	public static volatile SingularAttribute<ZonasHorarias, BigDecimal> utc;
	public static volatile ListAttribute<ZonasHorarias, Ubicaciones> ubicacionesList;
	public static volatile SingularAttribute<ZonasHorarias, Integer> id;
	public static volatile SingularAttribute<ZonasHorarias, String> nombre;

	public static final String USUARIOS_LIST = "usuariosList";
	public static final String CODIGO = "codigo";
	public static final String UTC = "utc";
	public static final String UBICACIONES_LIST = "ubicacionesList";
	public static final String ID = "id";
	public static final String NOMBRE = "nombre";

}

