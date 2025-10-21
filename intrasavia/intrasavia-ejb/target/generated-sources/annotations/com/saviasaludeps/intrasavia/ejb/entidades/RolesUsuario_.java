package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(RolesUsuario.class)
public abstract class RolesUsuario_ {

	public static volatile SingularAttribute<RolesUsuario, String> usuarioCrea;
	public static volatile SingularAttribute<RolesUsuario, String> terminalCrea;
	public static volatile SingularAttribute<RolesUsuario, Usuarios> usuariosId;
	public static volatile SingularAttribute<RolesUsuario, Date> fechaHoraCrea;
	public static volatile SingularAttribute<RolesUsuario, Roles> rolesId;
	public static volatile SingularAttribute<RolesUsuario, Integer> id;

	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String USUARIOS_ID = "usuariosId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ROLES_ID = "rolesId";
	public static final String ID = "id";

}

