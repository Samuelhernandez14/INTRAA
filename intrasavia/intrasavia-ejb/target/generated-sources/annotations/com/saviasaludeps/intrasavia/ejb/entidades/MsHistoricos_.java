package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MsHistoricos.class)
public abstract class MsHistoricos_ {

	public static volatile SingularAttribute<MsHistoricos, String> descripcion;
	public static volatile SingularAttribute<MsHistoricos, MsSolicitudes> msSolicitudesId;
	public static volatile SingularAttribute<MsHistoricos, String> usuarioCrea;
	public static volatile SingularAttribute<MsHistoricos, String> terminalCrea;
	public static volatile SingularAttribute<MsHistoricos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<MsHistoricos, Integer> id;
	public static volatile SingularAttribute<MsHistoricos, MsTikets> msTiketsId;

	public static final String DESCRIPCION = "descripcion";
	public static final String MS_SOLICITUDES_ID = "msSolicitudesId";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String MS_TIKETS_ID = "msTiketsId";

}

