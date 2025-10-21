package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MsAdjuntos.class)
public abstract class MsAdjuntos_ {

	public static volatile SingularAttribute<MsAdjuntos, MsSolicitudes> msSolicitudesId;
	public static volatile SingularAttribute<MsAdjuntos, String> nombreArchivo;
	public static volatile SingularAttribute<MsAdjuntos, String> usuarioCrea;
	public static volatile SingularAttribute<MsAdjuntos, String> archivo;
	public static volatile SingularAttribute<MsAdjuntos, String> ruta;
	public static volatile SingularAttribute<MsAdjuntos, String> terminalCrea;
	public static volatile SingularAttribute<MsAdjuntos, MsGestiones> msGestionesId;
	public static volatile SingularAttribute<MsAdjuntos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<MsAdjuntos, MsAdjuntosPK> msAdjuntosPK;
	public static volatile SingularAttribute<MsAdjuntos, MsTikets> msTiketsId;

	public static final String MS_SOLICITUDES_ID = "msSolicitudesId";
	public static final String NOMBRE_ARCHIVO = "nombreArchivo";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String ARCHIVO = "archivo";
	public static final String RUTA = "ruta";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String MS_GESTIONES_ID = "msGestionesId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String MS_ADJUNTOS_PK = "msAdjuntosPK";
	public static final String MS_TIKETS_ID = "msTiketsId";

}

