package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(HistDescargas.class)
public abstract class HistDescargas_ {

	public static volatile SingularAttribute<HistDescargas, Integer> registrosProceso;
	public static volatile SingularAttribute<HistDescargas, Integer> tipo;
	public static volatile SingularAttribute<HistDescargas, Integer> estado;
	public static volatile SingularAttribute<HistDescargas, Integer> resgistrosTotal;
	public static volatile SingularAttribute<HistDescargas, String> ruta;
	public static volatile SingularAttribute<HistDescargas, Date> fechaHoraInicio;
	public static volatile SingularAttribute<HistDescargas, Integer> id;
	public static volatile SingularAttribute<HistDescargas, String> fechaHoraSolicitud;
	public static volatile SingularAttribute<HistDescargas, String> mensaje;
	public static volatile SingularAttribute<HistDescargas, String> filtros;
	public static volatile SingularAttribute<HistDescargas, String> nombre;
	public static volatile SingularAttribute<HistDescargas, Integer> gnUsuariosId;

	public static final String REGISTROS_PROCESO = "registrosProceso";
	public static final String TIPO = "tipo";
	public static final String ESTADO = "estado";
	public static final String RESGISTROS_TOTAL = "resgistrosTotal";
	public static final String RUTA = "ruta";
	public static final String FECHA_HORA_INICIO = "fechaHoraInicio";
	public static final String ID = "id";
	public static final String FECHA_HORA_SOLICITUD = "fechaHoraSolicitud";
	public static final String MENSAJE = "mensaje";
	public static final String FILTROS = "filtros";
	public static final String NOMBRE = "nombre";
	public static final String GN_USUARIOS_ID = "gnUsuariosId";

}

