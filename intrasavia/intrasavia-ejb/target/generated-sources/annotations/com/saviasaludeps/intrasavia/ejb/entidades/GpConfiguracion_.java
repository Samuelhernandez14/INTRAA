package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(GpConfiguracion.class)
public abstract class GpConfiguracion_ {

	public static volatile SingularAttribute<GpConfiguracion, Boolean> tareaVence;
	public static volatile SingularAttribute<GpConfiguracion, Boolean> tareaGestion;
	public static volatile SingularAttribute<GpConfiguracion, Boolean> reporteDiario;
	public static volatile SingularAttribute<GpConfiguracion, Boolean> proyectoGestion;
	public static volatile SingularAttribute<GpConfiguracion, Boolean> tareaAsignacion;
	public static volatile SingularAttribute<GpConfiguracion, Boolean> proyectoAsignacion;
	public static volatile SingularAttribute<GpConfiguracion, String> terminalModifica;
	public static volatile SingularAttribute<GpConfiguracion, String> usuarioCrea;
	public static volatile SingularAttribute<GpConfiguracion, String> terminalCrea;
	public static volatile SingularAttribute<GpConfiguracion, Date> fechaHoraCrea;
	public static volatile SingularAttribute<GpConfiguracion, Date> fechaHoraModifica;
	public static volatile SingularAttribute<GpConfiguracion, Integer> id;
	public static volatile SingularAttribute<GpConfiguracion, Boolean> tareaVencida;
	public static volatile SingularAttribute<GpConfiguracion, IntPersonas> personasId;
	public static volatile SingularAttribute<GpConfiguracion, String> usuarioModifica;

	public static final String TAREA_VENCE = "tareaVence";
	public static final String TAREA_GESTION = "tareaGestion";
	public static final String REPORTE_DIARIO = "reporteDiario";
	public static final String PROYECTO_GESTION = "proyectoGestion";
	public static final String TAREA_ASIGNACION = "tareaAsignacion";
	public static final String PROYECTO_ASIGNACION = "proyectoAsignacion";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String TAREA_VENCIDA = "tareaVencida";
	public static final String PERSONAS_ID = "personasId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

