package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(DailyTareas.class)
public abstract class DailyTareas_ {

	public static volatile SingularAttribute<DailyTareas, String> descripcion;
	public static volatile SingularAttribute<DailyTareas, Integer> estado;
	public static volatile SingularAttribute<DailyTareas, Integer> maeEstado;
	public static volatile SingularAttribute<DailyTareas, String> nombre;
	public static volatile SingularAttribute<DailyTareas, Integer> recurrenciaDuracionTarea;
	public static volatile SingularAttribute<DailyTareas, Date> fechaFin;
	public static volatile SingularAttribute<DailyTareas, Integer> recurrencia;
	public static volatile SingularAttribute<DailyTareas, IntPersonas> personasIdCrea;
	public static volatile SingularAttribute<DailyTareas, Integer> priorizacion;
	public static volatile SingularAttribute<DailyTareas, String> terminalModifica;
	public static volatile SingularAttribute<DailyTareas, Date> fechaFinReal;
	public static volatile SingularAttribute<DailyTareas, String> usuarioCrea;
	public static volatile SingularAttribute<DailyTareas, Date> fechaInicio;
	public static volatile SingularAttribute<DailyTareas, String> terminalCrea;
	public static volatile SingularAttribute<DailyTareas, Integer> avance;
	public static volatile SingularAttribute<DailyTareas, Date> fechaInicioReal;
	public static volatile SingularAttribute<DailyTareas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<DailyTareas, Integer> id;
	public static volatile SingularAttribute<DailyTareas, IntPersonas> personasId;
	public static volatile SingularAttribute<DailyTareas, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String ESTADO = "estado";
	public static final String MAE_ESTADO = "maeEstado";
	public static final String NOMBRE = "nombre";
	public static final String RECURRENCIA_DURACION_TAREA = "recurrenciaDuracionTarea";
	public static final String FECHA_FIN = "fechaFin";
	public static final String RECURRENCIA = "recurrencia";
	public static final String PERSONAS_ID_CREA = "personasIdCrea";
	public static final String PRIORIZACION = "priorizacion";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String FECHA_FIN_REAL = "fechaFinReal";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String FECHA_INICIO = "fechaInicio";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String AVANCE = "avance";
	public static final String FECHA_INICIO_REAL = "fechaInicioReal";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

