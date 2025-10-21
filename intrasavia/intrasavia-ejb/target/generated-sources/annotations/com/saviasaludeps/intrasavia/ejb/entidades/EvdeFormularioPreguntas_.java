package com.saviasaludeps.intrasavia.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(EvdeFormularioPreguntas.class)
public abstract class EvdeFormularioPreguntas_ {

	public static volatile SingularAttribute<EvdeFormularioPreguntas, Integer> tipo;
	public static volatile SingularAttribute<EvdeFormularioPreguntas, String> ayuda;
	public static volatile ListAttribute<EvdeFormularioPreguntas, EvdeFormularioPreguntaSelecciones> evdeFormularioPreguntaSeleccionesList;
	public static volatile SingularAttribute<EvdeFormularioPreguntas, EvdeFormularioAsignaciones> evdeFormularioAsignacionesId;
	public static volatile SingularAttribute<EvdeFormularioPreguntas, Integer> id;
	public static volatile SingularAttribute<EvdeFormularioPreguntas, String> respuestaNombre;
	public static volatile SingularAttribute<EvdeFormularioPreguntas, String> pregunta;
	public static volatile SingularAttribute<EvdeFormularioPreguntas, Integer> respuestaValor;

	public static final String TIPO = "tipo";
	public static final String AYUDA = "ayuda";
	public static final String EVDE_FORMULARIO_PREGUNTA_SELECCIONES_LIST = "evdeFormularioPreguntaSeleccionesList";
	public static final String EVDE_FORMULARIO_ASIGNACIONES_ID = "evdeFormularioAsignacionesId";
	public static final String ID = "id";
	public static final String RESPUESTA_NOMBRE = "respuestaNombre";
	public static final String PREGUNTA = "pregunta";
	public static final String RESPUESTA_VALOR = "respuestaValor";

}

