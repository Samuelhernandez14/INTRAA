package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(GpSolicitudes.class)
public abstract class GpSolicitudes_ {

	public static volatile SingularAttribute<GpSolicitudes, String> que;
	public static volatile SingularAttribute<GpSolicitudes, Integer> tipo;
	public static volatile SingularAttribute<GpSolicitudes, Integer> maeEstado;
	public static volatile SingularAttribute<GpSolicitudes, IntPersonas> asignadoPersonasId;
	public static volatile SingularAttribute<GpSolicitudes, String> nombre;
	public static volatile SingularAttribute<GpSolicitudes, Integer> prioridad;
	public static volatile SingularAttribute<GpSolicitudes, String> procesosAfectados;
	public static volatile SingularAttribute<GpSolicitudes, String> terminalModifica;
	public static volatile ListAttribute<GpSolicitudes, GpSolicitudHistoricos> gpSolicitudHistoricosList;
	public static volatile SingularAttribute<GpSolicitudes, String> para;
	public static volatile SingularAttribute<GpSolicitudes, String> terminalCrea;
	public static volatile SingularAttribute<GpSolicitudes, String> usuarioCrear;
	public static volatile SingularAttribute<GpSolicitudes, Date> fechaHoraCrea;
	public static volatile SingularAttribute<GpSolicitudes, Integer> id;
	public static volatile SingularAttribute<GpSolicitudes, Integer> orden;
	public static volatile SingularAttribute<GpSolicitudes, String> criteriosAceptacion;
	public static volatile SingularAttribute<GpSolicitudes, IntSistemas> sistemasId;
	public static volatile SingularAttribute<GpSolicitudes, String> como;
	public static volatile ListAttribute<GpSolicitudes, GpTareas> gpTareasList;
	public static volatile SingularAttribute<GpSolicitudes, IntPersonas> solicitantePersonasId;
	public static volatile SingularAttribute<GpSolicitudes, IntSistemaModulos> sistemaModulosId;
	public static volatile ListAttribute<GpSolicitudes, GpSolicitudComentartios> gpSolicitudComentartiosList;
	public static volatile ListAttribute<GpSolicitudes, GpSolicitudAdjuntos> gpSolicitudAdjuntosList;
	public static volatile SingularAttribute<GpSolicitudes, IntPersonas> directivoPersonasId;
	public static volatile SingularAttribute<GpSolicitudes, Date> fechaHoraModifica;
	public static volatile SingularAttribute<GpSolicitudes, GpSprints> gpSprintsId;
	public static volatile SingularAttribute<GpSolicitudes, String> usuarioModifica;
	public static volatile SingularAttribute<GpSolicitudes, IntPersonas> sistemaPersonasId;

	public static final String QUE = "que";
	public static final String TIPO = "tipo";
	public static final String MAE_ESTADO = "maeEstado";
	public static final String ASIGNADO_PERSONAS_ID = "asignadoPersonasId";
	public static final String NOMBRE = "nombre";
	public static final String PRIORIDAD = "prioridad";
	public static final String PROCESOS_AFECTADOS = "procesosAfectados";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String GP_SOLICITUD_HISTORICOS_LIST = "gpSolicitudHistoricosList";
	public static final String PARA = "para";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String USUARIO_CREAR = "usuarioCrear";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String ORDEN = "orden";
	public static final String CRITERIOS_ACEPTACION = "criteriosAceptacion";
	public static final String SISTEMAS_ID = "sistemasId";
	public static final String COMO = "como";
	public static final String GP_TAREAS_LIST = "gpTareasList";
	public static final String SOLICITANTE_PERSONAS_ID = "solicitantePersonasId";
	public static final String SISTEMA_MODULOS_ID = "sistemaModulosId";
	public static final String GP_SOLICITUD_COMENTARTIOS_LIST = "gpSolicitudComentartiosList";
	public static final String GP_SOLICITUD_ADJUNTOS_LIST = "gpSolicitudAdjuntosList";
	public static final String DIRECTIVO_PERSONAS_ID = "directivoPersonasId";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String GP_SPRINTS_ID = "gpSprintsId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String SISTEMA_PERSONAS_ID = "sistemaPersonasId";

}

