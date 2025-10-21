package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(GpAgrupadores.class)
public abstract class GpAgrupadores_ {

	public static volatile SingularAttribute<GpAgrupadores, String> descripcion;
	public static volatile SingularAttribute<GpAgrupadores, GpAgrupadores> gpAgrupadoresId;
	public static volatile SingularAttribute<GpAgrupadores, String> nombre;
	public static volatile ListAttribute<GpAgrupadores, GpAgrupadores> gpAgrupadoresList;
	public static volatile ListAttribute<GpAgrupadores, GpTareas> gpTareasList;
	public static volatile SingularAttribute<GpAgrupadores, String> terminalModifica;
	public static volatile SingularAttribute<GpAgrupadores, String> usuarioCrea;
	public static volatile SingularAttribute<GpAgrupadores, GpProyectos> gpProyectosId;
	public static volatile SingularAttribute<GpAgrupadores, String> terminalCrea;
	public static volatile SingularAttribute<GpAgrupadores, Date> fechaHoraCrea;
	public static volatile SingularAttribute<GpAgrupadores, Date> fechaHoraModifica;
	public static volatile SingularAttribute<GpAgrupadores, Integer> id;
	public static volatile SingularAttribute<GpAgrupadores, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String GP_AGRUPADORES_ID = "gpAgrupadoresId";
	public static final String NOMBRE = "nombre";
	public static final String GP_AGRUPADORES_LIST = "gpAgrupadoresList";
	public static final String GP_TAREAS_LIST = "gpTareasList";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String GP_PROYECTOS_ID = "gpProyectosId";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

