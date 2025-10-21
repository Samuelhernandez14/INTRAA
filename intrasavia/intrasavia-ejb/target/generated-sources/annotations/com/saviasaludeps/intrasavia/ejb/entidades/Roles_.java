package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Roles.class)
public abstract class Roles_ {

	public static volatile SingularAttribute<Roles, String> descripcion;
	public static volatile ListAttribute<Roles, Usuarios> usuariosList;
	public static volatile ListAttribute<Roles, RolesPerfiles> rolesPerfilesList;
	public static volatile SingularAttribute<Roles, String> nombre;
	public static volatile ListAttribute<Roles, RolesUsuario> rolesUsuarioList;
	public static volatile SingularAttribute<Roles, String> terminalModifica;
	public static volatile SingularAttribute<Roles, String> usuarioCrea;
	public static volatile SingularAttribute<Roles, String> terminalCrea;
	public static volatile SingularAttribute<Roles, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Roles, Date> fechaHoraModifica;
	public static volatile SingularAttribute<Roles, Integer> id;
	public static volatile SingularAttribute<Roles, String> usuarioModifica;
	public static volatile SingularAttribute<Roles, Boolean> activo;

	public static final String DESCRIPCION = "descripcion";
	public static final String USUARIOS_LIST = "usuariosList";
	public static final String ROLES_PERFILES_LIST = "rolesPerfilesList";
	public static final String NOMBRE = "nombre";
	public static final String ROLES_USUARIO_LIST = "rolesUsuarioList";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";

}

