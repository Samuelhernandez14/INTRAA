package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaAmbitosAtencion.class)
public abstract class MaAmbitosAtencion_ {

	public static volatile SingularAttribute<MaAmbitosAtencion, Integer> idAmbitoAtencion;
	public static volatile SingularAttribute<MaAmbitosAtencion, Integer> codAmbitoAtencion;
	public static volatile SingularAttribute<MaAmbitosAtencion, String> nomAmbitoAtencion;
	public static volatile SingularAttribute<MaAmbitosAtencion, String> nomAbreviatura;
	public static volatile ListAttribute<MaAmbitosAtencion, CmRespuestasGlosasDetalles> cmRespuestasGlosasDetallesList;

	public static final String ID_AMBITO_ATENCION = "idAmbitoAtencion";
	public static final String COD_AMBITO_ATENCION = "codAmbitoAtencion";
	public static final String NOM_AMBITO_ATENCION = "nomAmbitoAtencion";
	public static final String NOM_ABREVIATURA = "nomAbreviatura";
	public static final String CM_RESPUESTAS_GLOSAS_DETALLES_LIST = "cmRespuestasGlosasDetallesList";

}

