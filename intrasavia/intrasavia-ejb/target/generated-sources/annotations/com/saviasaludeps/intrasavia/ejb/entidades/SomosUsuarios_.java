package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(SomosUsuarios.class)
public abstract class SomosUsuarios_ {

	public static volatile SingularAttribute<SomosUsuarios, Date> fechaHoraInactivo;
	public static volatile ListAttribute<SomosUsuarios, SomosUsuariosOperaciones> somosUsuariosOperacionesList;
	public static volatile SingularAttribute<SomosUsuarios, String> documento;
	public static volatile SingularAttribute<SomosUsuarios, Date> fechaHoraRegistro;
	public static volatile SingularAttribute<SomosUsuarios, String> nombre;
	public static volatile SingularAttribute<SomosUsuarios, String> tipoDocumento;
	public static volatile SingularAttribute<SomosUsuarios, Date> fechaHoraUltimoAcceso;
	public static volatile SingularAttribute<SomosUsuarios, Date> fechaHoraActivo;
	public static volatile ListAttribute<SomosUsuarios, SomosAccesos> somosAccesosList;
	public static volatile SingularAttribute<SomosUsuarios, String> usuario;
	public static volatile SingularAttribute<SomosUsuarios, String> tipoUsuario;
	public static volatile SingularAttribute<SomosUsuarios, Integer> id;
	public static volatile SingularAttribute<SomosUsuarios, Boolean> activo;

	public static final String FECHA_HORA_INACTIVO = "fechaHoraInactivo";
	public static final String SOMOS_USUARIOS_OPERACIONES_LIST = "somosUsuariosOperacionesList";
	public static final String DOCUMENTO = "documento";
	public static final String FECHA_HORA_REGISTRO = "fechaHoraRegistro";
	public static final String NOMBRE = "nombre";
	public static final String TIPO_DOCUMENTO = "tipoDocumento";
	public static final String FECHA_HORA_ULTIMO_ACCESO = "fechaHoraUltimoAcceso";
	public static final String FECHA_HORA_ACTIVO = "fechaHoraActivo";
	public static final String SOMOS_ACCESOS_LIST = "somosAccesosList";
	public static final String USUARIO = "usuario";
	public static final String TIPO_USUARIO = "tipoUsuario";
	public static final String ID = "id";
	public static final String ACTIVO = "activo";

}

