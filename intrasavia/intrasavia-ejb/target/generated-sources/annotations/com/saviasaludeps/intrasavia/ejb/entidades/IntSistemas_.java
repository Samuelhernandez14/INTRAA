package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(IntSistemas.class)
public abstract class IntSistemas_ {

	public static volatile SingularAttribute<IntSistemas, String> descripcion;
	public static volatile ListAttribute<IntSistemas, IntSistemaModulos> intSistemaModulosList;
	public static volatile ListAttribute<IntSistemas, GpProyectos> gpProyectosList;
	public static volatile SingularAttribute<IntSistemas, GnEmpresas> empresasId;
	public static volatile SingularAttribute<IntSistemas, String> nombre;
	public static volatile SingularAttribute<IntSistemas, String> terminalModifica;
	public static volatile SingularAttribute<IntSistemas, String> usuarioCrea;
	public static volatile SingularAttribute<IntSistemas, String> terminalCrea;
	public static volatile SingularAttribute<IntSistemas, Integer> maeTipoSistema;
	public static volatile SingularAttribute<IntSistemas, Date> fechaHoraCrea;
	public static volatile ListAttribute<IntSistemas, IntRecursos> intRecursosList;
	public static volatile SingularAttribute<IntSistemas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<IntSistemas, Integer> id;
	public static volatile SingularAttribute<IntSistemas, IntPersonas> personasId;
	public static volatile SingularAttribute<IntSistemas, String> usuarioModifica;
	public static volatile ListAttribute<IntSistemas, GpSolicitudes> gpSolicitudesList;

	public static final String DESCRIPCION = "descripcion";
	public static final String INT_SISTEMA_MODULOS_LIST = "intSistemaModulosList";
	public static final String GP_PROYECTOS_LIST = "gpProyectosList";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String NOMBRE = "nombre";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String MAE_TIPO_SISTEMA = "maeTipoSistema";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String INT_RECURSOS_LIST = "intRecursosList";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String GP_SOLICITUDES_LIST = "gpSolicitudesList";

}

