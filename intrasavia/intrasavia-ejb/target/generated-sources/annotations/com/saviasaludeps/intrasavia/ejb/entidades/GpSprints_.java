package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(GpSprints.class)
public abstract class GpSprints_ {

	public static volatile SingularAttribute<GpSprints, String> descripcion;
	public static volatile SingularAttribute<GpSprints, Integer> estado;
	public static volatile SingularAttribute<GpSprints, Date> fechaFinal;
	public static volatile SingularAttribute<GpSprints, String> nombre;
	public static volatile SingularAttribute<GpSprints, String> terminalModifica;
	public static volatile SingularAttribute<GpSprints, Date> fechaFinReal;
	public static volatile SingularAttribute<GpSprints, String> usuarioCrea;
	public static volatile SingularAttribute<GpSprints, Date> fechaInicio;
	public static volatile SingularAttribute<GpSprints, String> terminalCrea;
	public static volatile SingularAttribute<GpSprints, Date> fechaInicioReal;
	public static volatile SingularAttribute<GpSprints, Date> fechaHoraCrea;
	public static volatile SingularAttribute<GpSprints, Date> fechaDespliegue;
	public static volatile SingularAttribute<GpSprints, Date> fechaHoraModifica;
	public static volatile SingularAttribute<GpSprints, Integer> id;
	public static volatile SingularAttribute<GpSprints, String> versionDespliegue;
	public static volatile SingularAttribute<GpSprints, String> usuarioModifica;
	public static volatile ListAttribute<GpSprints, GpSolicitudes> gpSolicitudesList;

	public static final String DESCRIPCION = "descripcion";
	public static final String ESTADO = "estado";
	public static final String FECHA_FINAL = "fechaFinal";
	public static final String NOMBRE = "nombre";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String FECHA_FIN_REAL = "fechaFinReal";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String FECHA_INICIO = "fechaInicio";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_INICIO_REAL = "fechaInicioReal";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_DESPLIEGUE = "fechaDespliegue";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String VERSION_DESPLIEGUE = "versionDespliegue";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String GP_SOLICITUDES_LIST = "gpSolicitudesList";

}

