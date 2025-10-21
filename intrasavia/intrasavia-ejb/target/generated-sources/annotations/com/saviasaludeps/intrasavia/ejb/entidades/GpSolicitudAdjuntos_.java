package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(GpSolicitudAdjuntos.class)
public abstract class GpSolicitudAdjuntos_ {

	public static volatile SingularAttribute<GpSolicitudAdjuntos, String> usuarioCrea;
	public static volatile SingularAttribute<GpSolicitudAdjuntos, String> archivo;
	public static volatile SingularAttribute<GpSolicitudAdjuntos, String> ruta;
	public static volatile SingularAttribute<GpSolicitudAdjuntos, String> terminalCrea;
	public static volatile SingularAttribute<GpSolicitudAdjuntos, GpSolicitudHistoricos> gpSolicitudHistoricosId;
	public static volatile SingularAttribute<GpSolicitudAdjuntos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<GpSolicitudAdjuntos, Integer> id;
	public static volatile SingularAttribute<GpSolicitudAdjuntos, Integer> maeTipoAdjunto;
	public static volatile SingularAttribute<GpSolicitudAdjuntos, String> nombre;
	public static volatile SingularAttribute<GpSolicitudAdjuntos, GpSolicitudes> gpSolicitudesId;

	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String ARCHIVO = "archivo";
	public static final String RUTA = "ruta";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String GP_SOLICITUD_HISTORICOS_ID = "gpSolicitudHistoricosId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String MAE_TIPO_ADJUNTO = "maeTipoAdjunto";
	public static final String NOMBRE = "nombre";
	public static final String GP_SOLICITUDES_ID = "gpSolicitudesId";

}

