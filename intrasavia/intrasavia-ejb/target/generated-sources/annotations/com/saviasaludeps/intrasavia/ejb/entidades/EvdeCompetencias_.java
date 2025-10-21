package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(EvdeCompetencias.class)
public abstract class EvdeCompetencias_ {

	public static volatile SingularAttribute<EvdeCompetencias, String> descripcion;
	public static volatile ListAttribute<EvdeCompetencias, EvdeCargoCompetencias> evdeCargoCompetenciasList;
	public static volatile SingularAttribute<EvdeCompetencias, Integer> tipo;
	public static volatile ListAttribute<EvdeCompetencias, EvdeFormularios> evdeFormulariosList;
	public static volatile SingularAttribute<EvdeCompetencias, String> nombre;
	public static volatile ListAttribute<EvdeCompetencias, EvdePreguntas> evdePreguntasList;
	public static volatile SingularAttribute<EvdeCompetencias, String> terminalModifica;
	public static volatile SingularAttribute<EvdeCompetencias, String> usuarioCrea;
	public static volatile SingularAttribute<EvdeCompetencias, Integer> maeTipoCompetencia;
	public static volatile SingularAttribute<EvdeCompetencias, String> terminalCrea;
	public static volatile SingularAttribute<EvdeCompetencias, Date> fechaHoraCrea;
	public static volatile SingularAttribute<EvdeCompetencias, Date> fechaHoraModifica;
	public static volatile SingularAttribute<EvdeCompetencias, Integer> id;
	public static volatile SingularAttribute<EvdeCompetencias, String> usuarioModifica;
	public static volatile SingularAttribute<EvdeCompetencias, Boolean> activo;

	public static final String DESCRIPCION = "descripcion";
	public static final String EVDE_CARGO_COMPETENCIAS_LIST = "evdeCargoCompetenciasList";
	public static final String TIPO = "tipo";
	public static final String EVDE_FORMULARIOS_LIST = "evdeFormulariosList";
	public static final String NOMBRE = "nombre";
	public static final String EVDE_PREGUNTAS_LIST = "evdePreguntasList";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String MAE_TIPO_COMPETENCIA = "maeTipoCompetencia";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";

}

