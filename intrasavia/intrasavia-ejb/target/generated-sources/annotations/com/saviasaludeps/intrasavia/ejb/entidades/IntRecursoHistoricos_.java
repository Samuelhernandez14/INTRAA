package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(IntRecursoHistoricos.class)
public abstract class IntRecursoHistoricos_ {

	public static volatile SingularAttribute<IntRecursoHistoricos, Date> fecha;
	public static volatile SingularAttribute<IntRecursoHistoricos, String> usuarioCrea;
	public static volatile SingularAttribute<IntRecursoHistoricos, String> terminalCrea;
	public static volatile SingularAttribute<IntRecursoHistoricos, String> usuario;
	public static volatile SingularAttribute<IntRecursoHistoricos, Date> fechaHoaraCrea;
	public static volatile SingularAttribute<IntRecursoHistoricos, Integer> id;
	public static volatile SingularAttribute<IntRecursoHistoricos, IntRecursos> intRecursosId;
	public static volatile SingularAttribute<IntRecursoHistoricos, IntTareas> intTareasId;
	public static volatile SingularAttribute<IntRecursoHistoricos, String> activo;

	public static final String FECHA = "fecha";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String USUARIO = "usuario";
	public static final String FECHA_HOARA_CREA = "fechaHoaraCrea";
	public static final String ID = "id";
	public static final String INT_RECURSOS_ID = "intRecursosId";
	public static final String INT_TAREAS_ID = "intTareasId";
	public static final String ACTIVO = "activo";

}

