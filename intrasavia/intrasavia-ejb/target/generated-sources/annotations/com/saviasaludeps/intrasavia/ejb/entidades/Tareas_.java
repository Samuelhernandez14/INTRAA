package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Tareas.class)
public abstract class Tareas_ {

	public static volatile SingularAttribute<Tareas, String> descripcion;
	public static volatile SingularAttribute<Tareas, Integer> estado;
	public static volatile SingularAttribute<Tareas, Integer> maeEstado;
	public static volatile SingularAttribute<Tareas, Tareas> tareasId;
	public static volatile SingularAttribute<Tareas, String> nombre;
	public static volatile SingularAttribute<Tareas, Date> fechaFin;
	public static volatile SingularAttribute<Tareas, Integer> recurrencia;
	public static volatile SingularAttribute<Tareas, Integer> priorizacion;
	public static volatile SingularAttribute<Tareas, String> terminalModifica;
	public static volatile SingularAttribute<Tareas, Proyectos> proyectosId;
	public static volatile SingularAttribute<Tareas, Integer> tipoElemento;
	public static volatile SingularAttribute<Tareas, Date> fechaFinReal;
	public static volatile SingularAttribute<Tareas, String> usuarioCrea;
	public static volatile SingularAttribute<Tareas, Date> fechaInicio;
	public static volatile SingularAttribute<Tareas, String> terminalCrea;
	public static volatile ListAttribute<Tareas, Actividades> actividadesList;
	public static volatile SingularAttribute<Tareas, Integer> avance;
	public static volatile SingularAttribute<Tareas, Date> fechaInicioReal;
	public static volatile SingularAttribute<Tareas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Tareas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<Tareas, Integer> id;
	public static volatile SingularAttribute<Tareas, Personas> personasId;
	public static volatile SingularAttribute<Tareas, String> usuarioModifica;
	public static volatile ListAttribute<Tareas, Tareas> tareasList;

	public static final String DESCRIPCION = "descripcion";
	public static final String ESTADO = "estado";
	public static final String MAE_ESTADO = "maeEstado";
	public static final String TAREAS_ID = "tareasId";
	public static final String NOMBRE = "nombre";
	public static final String FECHA_FIN = "fechaFin";
	public static final String RECURRENCIA = "recurrencia";
	public static final String PRIORIZACION = "priorizacion";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String PROYECTOS_ID = "proyectosId";
	public static final String TIPO_ELEMENTO = "tipoElemento";
	public static final String FECHA_FIN_REAL = "fechaFinReal";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String FECHA_INICIO = "fechaInicio";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String ACTIVIDADES_LIST = "actividadesList";
	public static final String AVANCE = "avance";
	public static final String FECHA_INICIO_REAL = "fechaInicioReal";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String TAREAS_LIST = "tareasList";

}

