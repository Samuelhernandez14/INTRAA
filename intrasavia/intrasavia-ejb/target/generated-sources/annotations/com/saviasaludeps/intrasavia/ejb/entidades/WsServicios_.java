package com.saviasaludeps.intrasavia.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(WsServicios.class)
public abstract class WsServicios_ {

	public static volatile SingularAttribute<WsServicios, String> descripcion;
	public static volatile SingularAttribute<WsServicios, WsExternoServicios> wsExternoServiciosIdCont;
	public static volatile SingularAttribute<WsServicios, WsExternoServicios> wsExternoServiciosId;
	public static volatile SingularAttribute<WsServicios, Integer> id;
	public static volatile ListAttribute<WsServicios, WsTransacciones> wsTransaccionesList;
	public static volatile ListAttribute<WsServicios, WsConexionesServicios> wsConexionesServiciosList;
	public static volatile SingularAttribute<WsServicios, Boolean> cont;
	public static volatile SingularAttribute<WsServicios, String> nombre;
	public static volatile SingularAttribute<WsServicios, Integer> tiempoCont;
	public static volatile SingularAttribute<WsServicios, Boolean> activo;

	public static final String DESCRIPCION = "descripcion";
	public static final String WS_EXTERNO_SERVICIOS_ID_CONT = "wsExternoServiciosIdCont";
	public static final String WS_EXTERNO_SERVICIOS_ID = "wsExternoServiciosId";
	public static final String ID = "id";
	public static final String WS_TRANSACCIONES_LIST = "wsTransaccionesList";
	public static final String WS_CONEXIONES_SERVICIOS_LIST = "wsConexionesServiciosList";
	public static final String CONT = "cont";
	public static final String NOMBRE = "nombre";
	public static final String TIEMPO_CONT = "tiempoCont";
	public static final String ACTIVO = "activo";

}

