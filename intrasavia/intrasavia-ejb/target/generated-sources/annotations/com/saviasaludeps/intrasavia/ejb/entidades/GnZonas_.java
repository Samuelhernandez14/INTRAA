package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(GnZonas.class)
public abstract class GnZonas_ {

	public static volatile SingularAttribute<GnZonas, String> descripcion;
	public static volatile SingularAttribute<GnZonas, String> terminalModifica;
	public static volatile SingularAttribute<GnZonas, String> usuarioCrea;
	public static volatile SingularAttribute<GnZonas, String> terminalCrea;
	public static volatile SingularAttribute<GnZonas, String> usuariosId;
	public static volatile SingularAttribute<GnZonas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<GnZonas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<GnZonas, Integer> id;
	public static volatile SingularAttribute<GnZonas, String> nombre;
	public static volatile ListAttribute<GnZonas, GnSedes> gnSedesList;
	public static volatile SingularAttribute<GnZonas, String> usuarioModifica;
	public static volatile SingularAttribute<GnZonas, GnEmpresas> gnEmpresasId;

	public static final String DESCRIPCION = "descripcion";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String USUARIOS_ID = "usuariosId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String NOMBRE = "nombre";
	public static final String GN_SEDES_LIST = "gnSedesList";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String GN_EMPRESAS_ID = "gnEmpresasId";

}

