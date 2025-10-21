package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MsGestiones.class)
public abstract class MsGestiones_ {

	public static volatile SingularAttribute<MsGestiones, Boolean> publica;
	public static volatile SingularAttribute<MsGestiones, String> descripcion;
	public static volatile SingularAttribute<MsGestiones, MsSolicitudes> msSolicitudesId;
	public static volatile SingularAttribute<MsGestiones, String> usuarioCrea;
	public static volatile SingularAttribute<MsGestiones, String> terminalCrea;
	public static volatile SingularAttribute<MsGestiones, Date> fechaHoraCrea;
	public static volatile SingularAttribute<MsGestiones, Integer> id;
	public static volatile ListAttribute<MsGestiones, MsAdjuntos> msAdjuntosList;
	public static volatile SingularAttribute<MsGestiones, MsTikets> msTiketsId;

	public static final String PUBLICA = "publica";
	public static final String DESCRIPCION = "descripcion";
	public static final String MS_SOLICITUDES_ID = "msSolicitudesId";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String MS_ADJUNTOS_LIST = "msAdjuntosList";
	public static final String MS_TIKETS_ID = "msTiketsId";

}

