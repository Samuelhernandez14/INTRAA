package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(GpSolicitudComentartios.class)
public abstract class GpSolicitudComentartios_ {

	public static volatile SingularAttribute<GpSolicitudComentartios, Integer> maeTipo;
	public static volatile SingularAttribute<GpSolicitudComentartios, String> usuarioCrea;
	public static volatile SingularAttribute<GpSolicitudComentartios, String> terminalCrear;
	public static volatile SingularAttribute<GpSolicitudComentartios, Date> fechaHoraCrea;
	public static volatile SingularAttribute<GpSolicitudComentartios, Integer> id;
	public static volatile SingularAttribute<GpSolicitudComentartios, String> comentario;
	public static volatile SingularAttribute<GpSolicitudComentartios, GpSolicitudes> gpSolicitudesId;

	public static final String MAE_TIPO = "maeTipo";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREAR = "terminalCrear";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String COMENTARIO = "comentario";
	public static final String GP_SOLICITUDES_ID = "gpSolicitudesId";

}

