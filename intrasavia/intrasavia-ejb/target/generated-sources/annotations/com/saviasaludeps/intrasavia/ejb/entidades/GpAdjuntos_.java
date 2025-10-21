package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(GpAdjuntos.class)
public abstract class GpAdjuntos_ {

	public static volatile SingularAttribute<GpAdjuntos, Integer> tipo;
	public static volatile SingularAttribute<GpAdjuntos, String> usuarioCrea;
	public static volatile SingularAttribute<GpAdjuntos, String> archivo;
	public static volatile SingularAttribute<GpAdjuntos, String> ruta;
	public static volatile SingularAttribute<GpAdjuntos, String> terminalCrea;
	public static volatile SingularAttribute<GpAdjuntos, GpTareas> gpTareasId;
	public static volatile SingularAttribute<GpAdjuntos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<GpAdjuntos, Integer> id;
	public static volatile SingularAttribute<GpAdjuntos, String> nombre;

	public static final String TIPO = "tipo";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String ARCHIVO = "archivo";
	public static final String RUTA = "ruta";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String GP_TAREAS_ID = "gpTareasId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String NOMBRE = "nombre";

}

