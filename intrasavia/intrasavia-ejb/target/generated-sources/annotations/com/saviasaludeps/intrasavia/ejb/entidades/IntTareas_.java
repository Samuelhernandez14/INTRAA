package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(IntTareas.class)
public abstract class IntTareas_ {

	public static volatile SingularAttribute<IntTareas, Date> fechaHoraActividad;
	public static volatile SingularAttribute<IntTareas, Integer> accion;
	public static volatile SingularAttribute<IntTareas, Integer> estado;
	public static volatile SingularAttribute<IntTareas, IntRecursos> intRecursosId;
	public static volatile SingularAttribute<IntTareas, String> terminalModifica;
	public static volatile SingularAttribute<IntTareas, String> usuarioCrea;
	public static volatile SingularAttribute<IntTareas, Integer> notificaciones;
	public static volatile ListAttribute<IntTareas, IntRecursoHistoricos> intRecursoHistoricosList;
	public static volatile SingularAttribute<IntTareas, String> terminalCrea;
	public static volatile SingularAttribute<IntTareas, Date> fechaHoraMaxima;
	public static volatile SingularAttribute<IntTareas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<IntTareas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<IntTareas, Integer> id;
	public static volatile SingularAttribute<IntTareas, IntPersonas> personasId;
	public static volatile SingularAttribute<IntTareas, String> usuarioModifica;

	public static final String FECHA_HORA_ACTIVIDAD = "fechaHoraActividad";
	public static final String ACCION = "accion";
	public static final String ESTADO = "estado";
	public static final String INT_RECURSOS_ID = "intRecursosId";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String NOTIFICACIONES = "notificaciones";
	public static final String INT_RECURSO_HISTORICOS_LIST = "intRecursoHistoricosList";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_MAXIMA = "fechaHoraMaxima";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

