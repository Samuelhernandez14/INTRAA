package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(SomosOperaciones.class)
public abstract class SomosOperaciones_ {

	public static volatile SingularAttribute<SomosOperaciones, String> padre;
	public static volatile ListAttribute<SomosOperaciones, SomosUsuariosOperaciones> somosUsuariosOperacionesList;
	public static volatile SingularAttribute<SomosOperaciones, Date> fechaHoraCrea;
	public static volatile SingularAttribute<SomosOperaciones, Integer> id;
	public static volatile SingularAttribute<SomosOperaciones, String> operacion;
	public static volatile SingularAttribute<SomosOperaciones, String> menu;
	public static volatile SingularAttribute<SomosOperaciones, String> rol;

	public static final String PADRE = "padre";
	public static final String SOMOS_USUARIOS_OPERACIONES_LIST = "somosUsuariosOperacionesList";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String OPERACION = "operacion";
	public static final String MENU = "menu";
	public static final String ROL = "rol";

}

