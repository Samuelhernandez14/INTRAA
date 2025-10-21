package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(GpTareaDependencias.class)
public abstract class GpTareaDependencias_ {

	public static volatile SingularAttribute<GpTareaDependencias, String> terminalModifica;
	public static volatile SingularAttribute<GpTareaDependencias, String> usuarioCrea;
	public static volatile SingularAttribute<GpTareaDependencias, Boolean> dependenciaHorizontal;
	public static volatile SingularAttribute<GpTareaDependencias, String> terminalCrea;
	public static volatile SingularAttribute<GpTareaDependencias, GpTareas> gpTareasPadreId;
	public static volatile SingularAttribute<GpTareaDependencias, GpTareas> gpTareasHijoId;
	public static volatile SingularAttribute<GpTareaDependencias, Boolean> bloqueante;
	public static volatile SingularAttribute<GpTareaDependencias, Date> fechaHoraCrea;
	public static volatile SingularAttribute<GpTareaDependencias, Date> fechaHoraModifica;
	public static volatile SingularAttribute<GpTareaDependencias, Integer> id;
	public static volatile SingularAttribute<GpTareaDependencias, String> usuarioModifica;

	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String DEPENDENCIA_HORIZONTAL = "dependenciaHorizontal";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String GP_TAREAS_PADRE_ID = "gpTareasPadreId";
	public static final String GP_TAREAS_HIJO_ID = "gpTareasHijoId";
	public static final String BLOQUEANTE = "bloqueante";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

