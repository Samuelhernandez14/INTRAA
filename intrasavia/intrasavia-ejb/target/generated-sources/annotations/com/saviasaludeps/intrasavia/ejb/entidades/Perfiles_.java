package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Perfiles.class)
public abstract class Perfiles_ {

	public static volatile SingularAttribute<Perfiles, String> descripcion;
	public static volatile ListAttribute<Perfiles, Usuarios> usuariosList;
	public static volatile ListAttribute<Perfiles, RolesPerfiles> rolesPerfilesList;
	public static volatile ListAttribute<Perfiles, FeProveedores> feProveedoresList;
	public static volatile ListAttribute<Perfiles, Permisos> permisosList;
	public static volatile SingularAttribute<Perfiles, String> nombre;
	public static volatile SingularAttribute<Perfiles, String> terminalModifica;
	public static volatile SingularAttribute<Perfiles, String> usuarioCrea;
	public static volatile SingularAttribute<Perfiles, String> terminalCrea;
	public static volatile SingularAttribute<Perfiles, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Perfiles, Date> fechaHoraModifica;
	public static volatile SingularAttribute<Perfiles, Integer> id;
	public static volatile SingularAttribute<Perfiles, String> usuarioModifica;
	public static volatile SingularAttribute<Perfiles, Boolean> activo;

	public static final String DESCRIPCION = "descripcion";
	public static final String USUARIOS_LIST = "usuariosList";
	public static final String ROLES_PERFILES_LIST = "rolesPerfilesList";
	public static final String FE_PROVEEDORES_LIST = "feProveedoresList";
	public static final String PERMISOS_LIST = "permisosList";
	public static final String NOMBRE = "nombre";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";

}

