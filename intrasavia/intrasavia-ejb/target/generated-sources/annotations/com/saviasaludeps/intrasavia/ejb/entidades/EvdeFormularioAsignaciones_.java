package com.saviasaludeps.intrasavia.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(EvdeFormularioAsignaciones.class)
public abstract class EvdeFormularioAsignaciones_ {

	public static volatile SingularAttribute<EvdeFormularioAsignaciones, BigDecimal> calificacion;
	public static volatile SingularAttribute<EvdeFormularioAsignaciones, String> usuarioCrea;
	public static volatile SingularAttribute<EvdeFormularioAsignaciones, String> terminalCrea;
	public static volatile SingularAttribute<EvdeFormularioAsignaciones, Date> fechaHoraCrea;
	public static volatile SingularAttribute<EvdeFormularioAsignaciones, Integer> id;
	public static volatile SingularAttribute<EvdeFormularioAsignaciones, Personas> personasId;
	public static volatile ListAttribute<EvdeFormularioAsignaciones, EvdeFormularioPreguntas> evdeFormularioPreguntasList;
	public static volatile SingularAttribute<EvdeFormularioAsignaciones, EvdeFormularios> evdeFormulariosId;

	public static final String CALIFICACION = "calificacion";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String EVDE_FORMULARIO_PREGUNTAS_LIST = "evdeFormularioPreguntasList";
	public static final String EVDE_FORMULARIOS_ID = "evdeFormulariosId";

}

