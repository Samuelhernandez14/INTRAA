package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(EvdePreguntas.class)
public abstract class EvdePreguntas_ {

	public static volatile SingularAttribute<EvdePreguntas, String> terminalModifica;
	public static volatile SingularAttribute<EvdePreguntas, Integer> tipo;
	public static volatile SingularAttribute<EvdePreguntas, String> usuarioCrea;
	public static volatile ListAttribute<EvdePreguntas, EvdePreguntaSelecciones> evdePreguntaSeleccionesList;
	public static volatile SingularAttribute<EvdePreguntas, EvdeCompetencias> evdeCompetenciasId;
	public static volatile SingularAttribute<EvdePreguntas, String> ayuda;
	public static volatile SingularAttribute<EvdePreguntas, String> terminalCrea;
	public static volatile SingularAttribute<EvdePreguntas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<EvdePreguntas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<EvdePreguntas, Integer> id;
	public static volatile SingularAttribute<EvdePreguntas, String> usuarioModifica;
	public static volatile SingularAttribute<EvdePreguntas, String> pregunta;

	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String TIPO = "tipo";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String EVDE_PREGUNTA_SELECCIONES_LIST = "evdePreguntaSeleccionesList";
	public static final String EVDE_COMPETENCIAS_ID = "evdeCompetenciasId";
	public static final String AYUDA = "ayuda";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String PREGUNTA = "pregunta";

}

