package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(GpItems.class)
public abstract class GpItems_ {

	public static volatile SingularAttribute<GpItems, String> descripcion;
	public static volatile SingularAttribute<GpItems, String> terminalModifica;
	public static volatile SingularAttribute<GpItems, String> usuarioCrea;
	public static volatile SingularAttribute<GpItems, String> terminalCrea;
	public static volatile SingularAttribute<GpItems, GpTareas> gpTareasId;
	public static volatile SingularAttribute<GpItems, Integer> valor;
	public static volatile SingularAttribute<GpItems, Date> fechaHoraCrea;
	public static volatile SingularAttribute<GpItems, Date> fechaHoraModifica;
	public static volatile SingularAttribute<GpItems, Integer> id;
	public static volatile SingularAttribute<GpItems, String> nombre;
	public static volatile SingularAttribute<GpItems, String> usuarioModifica;
	public static volatile SingularAttribute<GpItems, Boolean> completada;

	public static final String DESCRIPCION = "descripcion";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String GP_TAREAS_ID = "gpTareasId";
	public static final String VALOR = "valor";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String NOMBRE = "nombre";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String COMPLETADA = "completada";

}

