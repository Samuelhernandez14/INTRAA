package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(IntRecursos.class)
public abstract class IntRecursos_ {

	public static volatile ListAttribute<IntRecursos, IntTareas> intTareasList;
	public static volatile SingularAttribute<IntRecursos, String> terminalModifica;
	public static volatile SingularAttribute<IntRecursos, String> usuarioCrea;
	public static volatile ListAttribute<IntRecursos, IntRecursoHistoricos> intRecursoHistoricosList;
	public static volatile SingularAttribute<IntRecursos, Date> fechaInicio;
	public static volatile SingularAttribute<IntRecursos, String> terminalCrea;
	public static volatile SingularAttribute<IntRecursos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<IntRecursos, String> usuario;
	public static volatile SingularAttribute<IntRecursos, Date> fechaHoraModifica;
	public static volatile SingularAttribute<IntRecursos, Integer> id;
	public static volatile SingularAttribute<IntRecursos, IntPersonas> personasId;
	public static volatile SingularAttribute<IntRecursos, IntSistemas> sistemasId;
	public static volatile SingularAttribute<IntRecursos, String> usuarioModifica;
	public static volatile SingularAttribute<IntRecursos, Boolean> activo;

	public static final String INT_TAREAS_LIST = "intTareasList";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String INT_RECURSO_HISTORICOS_LIST = "intRecursoHistoricosList";
	public static final String FECHA_INICIO = "fechaInicio";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String USUARIO = "usuario";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String SISTEMAS_ID = "sistemasId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";

}

