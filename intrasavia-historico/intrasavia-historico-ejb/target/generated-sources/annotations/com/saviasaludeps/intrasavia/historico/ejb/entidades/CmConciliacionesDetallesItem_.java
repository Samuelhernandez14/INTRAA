package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmConciliacionesDetallesItem.class)
public abstract class CmConciliacionesDetallesItem_ {

	public static volatile SingularAttribute<CmConciliacionesDetallesItem, Integer> item;
	public static volatile SingularAttribute<CmConciliacionesDetallesItem, Long> numRadica;
	public static volatile SingularAttribute<CmConciliacionesDetallesItem, CmConciliacionesDetalles> idConciliacionDetalle;
	public static volatile SingularAttribute<CmConciliacionesDetallesItem, CmDetallesGlosas> idDetalleGlosa;
	public static volatile SingularAttribute<CmConciliacionesDetallesItem, String> obserNivelItem;
	public static volatile SingularAttribute<CmConciliacionesDetallesItem, Integer> idConciliacionDetalleItem;
	public static volatile SingularAttribute<CmConciliacionesDetallesItem, Long> numConciliacion;
	public static volatile SingularAttribute<CmConciliacionesDetallesItem, Long> valGlosaAceptadaIpsItem;
	public static volatile SingularAttribute<CmConciliacionesDetallesItem, Long> valGlosaAceptadaEpsItem;

	public static final String ITEM = "item";
	public static final String NUM_RADICA = "numRadica";
	public static final String ID_CONCILIACION_DETALLE = "idConciliacionDetalle";
	public static final String ID_DETALLE_GLOSA = "idDetalleGlosa";
	public static final String OBSER_NIVEL_ITEM = "obserNivelItem";
	public static final String ID_CONCILIACION_DETALLE_ITEM = "idConciliacionDetalleItem";
	public static final String NUM_CONCILIACION = "numConciliacion";
	public static final String VAL_GLOSA_ACEPTADA_IPS_ITEM = "valGlosaAceptadaIpsItem";
	public static final String VAL_GLOSA_ACEPTADA_EPS_ITEM = "valGlosaAceptadaEpsItem";

}

