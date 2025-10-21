package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(GpTareas.class)
public abstract class GpTareas_ {

	public static volatile SingularAttribute<GpTareas, String> descripcion;
	public static volatile SingularAttribute<GpTareas, Integer> estado;
	public static volatile SingularAttribute<GpTareas, Integer> maeEstado;
	public static volatile SingularAttribute<GpTareas, String> nombre;
	public static volatile SingularAttribute<GpTareas, GpSolicitudes> gpSolicitudesId;
	public static volatile SingularAttribute<GpTareas, Integer> priorizacion;
	public static volatile SingularAttribute<GpTareas, String> terminalModifica;
	public static volatile SingularAttribute<GpTareas, Date> fechaFinReal;
	public static volatile SingularAttribute<GpTareas, String> usuarioCrea;
	public static volatile SingularAttribute<GpTareas, Date> fechaInicio;
	public static volatile SingularAttribute<GpTareas, String> terminalCrea;
	public static volatile SingularAttribute<GpTareas, Date> fechaInicioReal;
	public static volatile SingularAttribute<GpTareas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<GpTareas, Integer> gpTareaPlantillasId;
	public static volatile SingularAttribute<GpTareas, Integer> id;
	public static volatile SingularAttribute<GpTareas, Date> fechaLanzamiento;
	public static volatile ListAttribute<GpTareas, GpTareaDependencias> gpTareaDependenciasList1;
	public static volatile SingularAttribute<GpTareas, GpAgrupadores> gpAgrupadoresId;
	public static volatile ListAttribute<GpTareas, GpItems> gpItemsList;
	public static volatile SingularAttribute<GpTareas, Integer> recurrenciaDuracionTarea;
	public static volatile SingularAttribute<GpTareas, Date> fechaFin;
	public static volatile SingularAttribute<GpTareas, Integer> recurrencia;
	public static volatile SingularAttribute<GpTareas, IntPersonas> personasIdCrea;
	public static volatile SingularAttribute<GpTareas, Integer> tipoElemento;
	public static volatile SingularAttribute<GpTareas, Integer> avance;
	public static volatile ListAttribute<GpTareas, GpTareaDependencias> gpTareaDependenciasList;
	public static volatile ListAttribute<GpTareas, GpActividades> gpActividadesList;
	public static volatile ListAttribute<GpTareas, GpAdjuntos> gpAdjuntosList;
	public static volatile SingularAttribute<GpTareas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<GpTareas, IntPersonas> personasId;
	public static volatile SingularAttribute<GpTareas, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String ESTADO = "estado";
	public static final String MAE_ESTADO = "maeEstado";
	public static final String NOMBRE = "nombre";
	public static final String GP_SOLICITUDES_ID = "gpSolicitudesId";
	public static final String PRIORIZACION = "priorizacion";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String FECHA_FIN_REAL = "fechaFinReal";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String FECHA_INICIO = "fechaInicio";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_INICIO_REAL = "fechaInicioReal";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String GP_TAREA_PLANTILLAS_ID = "gpTareaPlantillasId";
	public static final String ID = "id";
	public static final String FECHA_LANZAMIENTO = "fechaLanzamiento";
	public static final String GP_TAREA_DEPENDENCIAS_LIST1 = "gpTareaDependenciasList1";
	public static final String GP_AGRUPADORES_ID = "gpAgrupadoresId";
	public static final String GP_ITEMS_LIST = "gpItemsList";
	public static final String RECURRENCIA_DURACION_TAREA = "recurrenciaDuracionTarea";
	public static final String FECHA_FIN = "fechaFin";
	public static final String RECURRENCIA = "recurrencia";
	public static final String PERSONAS_ID_CREA = "personasIdCrea";
	public static final String TIPO_ELEMENTO = "tipoElemento";
	public static final String AVANCE = "avance";
	public static final String GP_TAREA_DEPENDENCIAS_LIST = "gpTareaDependenciasList";
	public static final String GP_ACTIVIDADES_LIST = "gpActividadesList";
	public static final String GP_ADJUNTOS_LIST = "gpAdjuntosList";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String PERSONAS_ID = "personasId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

