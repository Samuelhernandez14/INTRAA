package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MsCategorias.class)
public abstract class MsCategorias_ {

	public static volatile SingularAttribute<MsCategorias, String> descripcion;
	public static volatile ListAttribute<MsCategorias, MsSolicitudes> msSolicitudesList;
	public static volatile SingularAttribute<MsCategorias, MsServicios> msServiciosId;
	public static volatile SingularAttribute<MsCategorias, String> nombre;
	public static volatile SingularAttribute<MsCategorias, String> terminalModifica;
	public static volatile SingularAttribute<MsCategorias, String> usuarioCrea;
	public static volatile SingularAttribute<MsCategorias, String> terminalCrea;
	public static volatile SingularAttribute<MsCategorias, Date> fechaHoraCrea;
	public static volatile SingularAttribute<MsCategorias, Date> fechaHoraModifica;
	public static volatile ListAttribute<MsCategorias, MsTikets> msTiketsList;
	public static volatile SingularAttribute<MsCategorias, Integer> id;
	public static volatile SingularAttribute<MsCategorias, String> usuarioModifica;
	public static volatile SingularAttribute<MsCategorias, Boolean> activo;

	public static final String DESCRIPCION = "descripcion";
	public static final String MS_SOLICITUDES_LIST = "msSolicitudesList";
	public static final String MS_SERVICIOS_ID = "msServiciosId";
	public static final String NOMBRE = "nombre";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String MS_TIKETS_LIST = "msTiketsList";
	public static final String ID = "id";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";

}

