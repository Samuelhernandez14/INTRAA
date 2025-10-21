package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(GpSolicitudHistoricos.class)
public abstract class GpSolicitudHistoricos_ {

	public static volatile SingularAttribute<GpSolicitudHistoricos, String> descripcion;
	public static volatile SingularAttribute<GpSolicitudHistoricos, Integer> tipo;
	public static volatile SingularAttribute<GpSolicitudHistoricos, String> usuarioCrea;
	public static volatile SingularAttribute<GpSolicitudHistoricos, Integer> maeEstado;
	public static volatile SingularAttribute<GpSolicitudHistoricos, String> terminalCrea;
	public static volatile ListAttribute<GpSolicitudHistoricos, GpSolicitudAdjuntos> gpSolicitudAdjuntosList;
	public static volatile SingularAttribute<GpSolicitudHistoricos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<GpSolicitudHistoricos, Integer> id;
	public static volatile SingularAttribute<GpSolicitudHistoricos, IntPersonas> personasId;
	public static volatile SingularAttribute<GpSolicitudHistoricos, GpSolicitudes> gpSolicitudesId;

	public static final String DESCRIPCION = "descripcion";
	public static final String TIPO = "tipo";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String MAE_ESTADO = "maeEstado";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String GP_SOLICITUD_ADJUNTOS_LIST = "gpSolicitudAdjuntosList";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String GP_SOLICITUDES_ID = "gpSolicitudesId";

}

