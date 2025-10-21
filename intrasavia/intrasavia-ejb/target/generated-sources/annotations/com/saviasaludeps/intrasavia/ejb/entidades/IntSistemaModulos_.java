package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(IntSistemaModulos.class)
public abstract class IntSistemaModulos_ {

	public static volatile SingularAttribute<IntSistemaModulos, String> descripcion;
	public static volatile SingularAttribute<IntSistemaModulos, String> terminalModifica;
	public static volatile SingularAttribute<IntSistemaModulos, String> usuarioCrea;
	public static volatile SingularAttribute<IntSistemaModulos, String> terminalCrea;
	public static volatile SingularAttribute<IntSistemaModulos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<IntSistemaModulos, Date> fechaHoraModifica;
	public static volatile SingularAttribute<IntSistemaModulos, Integer> id;
	public static volatile SingularAttribute<IntSistemaModulos, IntPersonas> personasId;
	public static volatile SingularAttribute<IntSistemaModulos, IntSistemas> sistemasId;
	public static volatile SingularAttribute<IntSistemaModulos, String> nombre;
	public static volatile SingularAttribute<IntSistemaModulos, String> usuarioModifica;
	public static volatile ListAttribute<IntSistemaModulos, GpSolicitudes> gpSolicitudesList;

	public static final String DESCRIPCION = "descripcion";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String SISTEMAS_ID = "sistemasId";
	public static final String NOMBRE = "nombre";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String GP_SOLICITUDES_LIST = "gpSolicitudesList";

}

