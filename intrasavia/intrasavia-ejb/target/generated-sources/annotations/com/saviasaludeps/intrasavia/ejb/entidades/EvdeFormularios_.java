package com.saviasaludeps.intrasavia.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(EvdeFormularios.class)
public abstract class EvdeFormularios_ {

	public static volatile SingularAttribute<EvdeFormularios, String> descripcion;
	public static volatile ListAttribute<EvdeFormularios, EvdeFormularioAsignaciones> evdeFormularioAsignacionesList;
	public static volatile SingularAttribute<EvdeFormularios, Integer> tipo;
	public static volatile SingularAttribute<EvdeFormularios, BigDecimal> calificacion;
	public static volatile SingularAttribute<EvdeFormularios, EvdeCampanas> evdeCampanasId;
	public static volatile SingularAttribute<EvdeFormularios, String> nombre;
	public static volatile SingularAttribute<EvdeFormularios, String> terminalModifica;
	public static volatile SingularAttribute<EvdeFormularios, String> usuarioCrea;
	public static volatile ListAttribute<EvdeFormularios, PlmePlanCompetencias> plmePlanCompetenciasList;
	public static volatile SingularAttribute<EvdeFormularios, String> maeTipoCompetencia;
	public static volatile SingularAttribute<EvdeFormularios, EvdeCompetencias> evdeCompetenciasId;
	public static volatile SingularAttribute<EvdeFormularios, String> terminalCrea;
	public static volatile SingularAttribute<EvdeFormularios, Date> fechaHoraCrea;
	public static volatile SingularAttribute<EvdeFormularios, Date> fechaHoraModifica;
	public static volatile SingularAttribute<EvdeFormularios, Integer> id;
	public static volatile SingularAttribute<EvdeFormularios, Personas> personasId;
	public static volatile SingularAttribute<EvdeFormularios, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String EVDE_FORMULARIO_ASIGNACIONES_LIST = "evdeFormularioAsignacionesList";
	public static final String TIPO = "tipo";
	public static final String CALIFICACION = "calificacion";
	public static final String EVDE_CAMPANAS_ID = "evdeCampanasId";
	public static final String NOMBRE = "nombre";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PLME_PLAN_COMPETENCIAS_LIST = "plmePlanCompetenciasList";
	public static final String MAE_TIPO_COMPETENCIA = "maeTipoCompetencia";
	public static final String EVDE_COMPETENCIAS_ID = "evdeCompetenciasId";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

