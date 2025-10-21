package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(GpActividades.class)
public abstract class GpActividades_ {

	public static volatile SingularAttribute<GpActividades, String> descripcion;
	public static volatile SingularAttribute<GpActividades, Integer> tipo;
	public static volatile SingularAttribute<GpActividades, Date> fechaHora;
	public static volatile SingularAttribute<GpActividades, String> terminalModifica;
	public static volatile SingularAttribute<GpActividades, String> usuarioCrea;
	public static volatile SingularAttribute<GpActividades, Integer> tiempo;
	public static volatile SingularAttribute<GpActividades, String> terminalCrea;
	public static volatile SingularAttribute<GpActividades, GpTareas> gpTareasId;
	public static volatile SingularAttribute<GpActividades, Date> fechaHoraCrea;
	public static volatile SingularAttribute<GpActividades, Date> fechaHoraModifica;
	public static volatile SingularAttribute<GpActividades, Integer> id;
	public static volatile SingularAttribute<GpActividades, IntPersonas> personasId;
	public static volatile SingularAttribute<GpActividades, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String TIPO = "tipo";
	public static final String FECHA_HORA = "fechaHora";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TIEMPO = "tiempo";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String GP_TAREAS_ID = "gpTareasId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

