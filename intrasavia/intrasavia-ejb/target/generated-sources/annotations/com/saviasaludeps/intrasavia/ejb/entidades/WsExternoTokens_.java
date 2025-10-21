package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(WsExternoTokens.class)
public abstract class WsExternoTokens_ {

	public static volatile SingularAttribute<WsExternoTokens, String> descripcion;
	public static volatile SingularAttribute<WsExternoTokens, String> ip;
	public static volatile SingularAttribute<WsExternoTokens, Date> fechaHoraInicio;
	public static volatile SingularAttribute<WsExternoTokens, String> nombre;
	public static volatile SingularAttribute<WsExternoTokens, String> url;
	public static volatile SingularAttribute<WsExternoTokens, String> token;
	public static volatile SingularAttribute<WsExternoTokens, String> llave;
	public static volatile SingularAttribute<WsExternoTokens, Integer> tiempo;
	public static volatile ListAttribute<WsExternoTokens, WsExternoUsuarios> wsExternoUsuariosList;
	public static volatile SingularAttribute<WsExternoTokens, String> usuario;
	public static volatile SingularAttribute<WsExternoTokens, String> contrasena;
	public static volatile SingularAttribute<WsExternoTokens, Integer> id;
	public static volatile SingularAttribute<WsExternoTokens, Date> fechaHoraFin;

	public static final String DESCRIPCION = "descripcion";
	public static final String IP = "ip";
	public static final String FECHA_HORA_INICIO = "fechaHoraInicio";
	public static final String NOMBRE = "nombre";
	public static final String URL = "url";
	public static final String TOKEN = "token";
	public static final String LLAVE = "llave";
	public static final String TIEMPO = "tiempo";
	public static final String WS_EXTERNO_USUARIOS_LIST = "wsExternoUsuariosList";
	public static final String USUARIO = "usuario";
	public static final String CONTRASENA = "contrasena";
	public static final String ID = "id";
	public static final String FECHA_HORA_FIN = "fechaHoraFin";

}

