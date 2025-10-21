package com.saviasaludeps.intrasavia.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmRevTecnologias.class)
public abstract class CmRevTecnologias_ {

	public static volatile SingularAttribute<CmRevTecnologias, String> servicioCodigo;
	public static volatile SingularAttribute<CmRevTecnologias, String> tecnologiaCodigo;
	public static volatile SingularAttribute<CmRevTecnologias, Integer> cantidadSolicitada;
	public static volatile SingularAttribute<CmRevTecnologias, Integer> cantidadAprobada;
	public static volatile SingularAttribute<CmRevTecnologias, String> ambito;
	public static volatile SingularAttribute<CmRevTecnologias, CmRevAutorizaciones> cmRevAutorizacionesId;
	public static volatile SingularAttribute<CmRevTecnologias, Integer> id;
	public static volatile SingularAttribute<CmRevTecnologias, String> serviciosNombre;
	public static volatile SingularAttribute<CmRevTecnologias, String> tecnologiaNombre;
	public static volatile SingularAttribute<CmRevTecnologias, Integer> duracionTratamiento;

	public static final String SERVICIO_CODIGO = "servicioCodigo";
	public static final String TECNOLOGIA_CODIGO = "tecnologiaCodigo";
	public static final String CANTIDAD_SOLICITADA = "cantidadSolicitada";
	public static final String CANTIDAD_APROBADA = "cantidadAprobada";
	public static final String AMBITO = "ambito";
	public static final String CM_REV_AUTORIZACIONES_ID = "cmRevAutorizacionesId";
	public static final String ID = "id";
	public static final String SERVICIOS_NOMBRE = "serviciosNombre";
	public static final String TECNOLOGIA_NOMBRE = "tecnologiaNombre";
	public static final String DURACION_TRATAMIENTO = "duracionTratamiento";

}

