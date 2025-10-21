package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Logs.class)
public abstract class Logs_ {

	public static volatile SingularAttribute<Logs, String> accion;
	public static volatile SingularAttribute<Logs, String> descripcion;
	public static volatile SingularAttribute<Logs, String> empresaUsuario;
	public static volatile SingularAttribute<Logs, Date> fechaHora;
	public static volatile SingularAttribute<Logs, String> ipPrivada;
	public static volatile SingularAttribute<Logs, String> ipPublica;
	public static volatile SingularAttribute<Logs, String> usuario;
	public static volatile SingularAttribute<Logs, Integer> id;
	public static volatile SingularAttribute<Logs, String> modulo;
	public static volatile SingularAttribute<Logs, String> empresaEjecucion;

	public static final String ACCION = "accion";
	public static final String DESCRIPCION = "descripcion";
	public static final String EMPRESA_USUARIO = "empresaUsuario";
	public static final String FECHA_HORA = "fechaHora";
	public static final String IP_PRIVADA = "ipPrivada";
	public static final String IP_PUBLICA = "ipPublica";
	public static final String USUARIO = "usuario";
	public static final String ID = "id";
	public static final String MODULO = "modulo";
	public static final String EMPRESA_EJECUCION = "empresaEjecucion";

}

