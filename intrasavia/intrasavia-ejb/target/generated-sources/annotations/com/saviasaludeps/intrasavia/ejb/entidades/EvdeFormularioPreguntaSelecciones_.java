package com.saviasaludeps.intrasavia.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(EvdeFormularioPreguntaSelecciones.class)
public abstract class EvdeFormularioPreguntaSelecciones_ {

	public static volatile SingularAttribute<EvdeFormularioPreguntaSelecciones, Integer> valor;
	public static volatile SingularAttribute<EvdeFormularioPreguntaSelecciones, Integer> id;
	public static volatile SingularAttribute<EvdeFormularioPreguntaSelecciones, String> nombre;
	public static volatile SingularAttribute<EvdeFormularioPreguntaSelecciones, EvdeFormularioPreguntas> evdeFormularioPreguntasId;

	public static final String VALOR = "valor";
	public static final String ID = "id";
	public static final String NOMBRE = "nombre";
	public static final String EVDE_FORMULARIO_PREGUNTAS_ID = "evdeFormularioPreguntasId";

}

