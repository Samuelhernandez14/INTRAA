package com.saviasaludeps.intrasavia.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(WsExternoServicios.class)
public abstract class WsExternoServicios_ {

	public static volatile SingularAttribute<WsExternoServicios, WsExternoUsuarios> wsExternoUsuariosId;
	public static volatile ListAttribute<WsExternoServicios, WsServicios> wsServiciosList1;
	public static volatile SingularAttribute<WsExternoServicios, Integer> tipo;
	public static volatile SingularAttribute<WsExternoServicios, BasesDatos> basesDatosId;
	public static volatile ListAttribute<WsExternoServicios, WsServicios> wsServiciosList;
	public static volatile SingularAttribute<WsExternoServicios, Integer> id;
	public static volatile SingularAttribute<WsExternoServicios, String> nombre;

	public static final String WS_EXTERNO_USUARIOS_ID = "wsExternoUsuariosId";
	public static final String WS_SERVICIOS_LIST1 = "wsServiciosList1";
	public static final String TIPO = "tipo";
	public static final String BASES_DATOS_ID = "basesDatosId";
	public static final String WS_SERVICIOS_LIST = "wsServiciosList";
	public static final String ID = "id";
	public static final String NOMBRE = "nombre";

}

