package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(WsExternoUsuarios.class)
public abstract class WsExternoUsuarios_ {

	public static volatile SingularAttribute<WsExternoUsuarios, String> descripcion;
	public static volatile SingularAttribute<WsExternoUsuarios, String> usuarioCrea;
	public static volatile ListAttribute<WsExternoUsuarios, WsExternoServicios> wsExternoServiciosList;
	public static volatile SingularAttribute<WsExternoUsuarios, String> terminalCrea;
	public static volatile SingularAttribute<WsExternoUsuarios, WsExternoTokens> wsExternoTokensId;
	public static volatile SingularAttribute<WsExternoUsuarios, Date> fechaHoraCrea;
	public static volatile SingularAttribute<WsExternoUsuarios, Date> fechaHoraModifica;
	public static volatile SingularAttribute<WsExternoUsuarios, Integer> id;
	public static volatile SingularAttribute<WsExternoUsuarios, String> nombre;
	public static volatile SingularAttribute<WsExternoUsuarios, String> url;
	public static volatile SingularAttribute<WsExternoUsuarios, String> usuarioModifica;
	public static volatile SingularAttribute<WsExternoUsuarios, String> terminalModdifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String WS_EXTERNO_SERVICIOS_LIST = "wsExternoServiciosList";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String WS_EXTERNO_TOKENS_ID = "wsExternoTokensId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String NOMBRE = "nombre";
	public static final String URL = "url";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String TERMINAL_MODDIFICA = "terminalModdifica";

}

