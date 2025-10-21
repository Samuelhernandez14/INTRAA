package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Actividades.class)
public abstract class Actividades_ {

	public static volatile SingularAttribute<Actividades, String> descripcion;
	public static volatile SingularAttribute<Actividades, String> terminalModifica;
	public static volatile SingularAttribute<Actividades, String> usuarioCrea;
	public static volatile SingularAttribute<Actividades, Integer> tiempo;
	public static volatile SingularAttribute<Actividades, String> terminalCrea;
	public static volatile SingularAttribute<Actividades, Date> fechaHora;
	public static volatile SingularAttribute<Actividades, Tareas> tareasId;
	public static volatile SingularAttribute<Actividades, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Actividades, Date> fechaHoraModifica;
	public static volatile SingularAttribute<Actividades, Integer> id;
	public static volatile SingularAttribute<Actividades, Personas> personasId;
	public static volatile SingularAttribute<Actividades, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TIEMPO = "tiempo";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA = "fechaHora";
	public static final String TAREAS_ID = "tareasId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

