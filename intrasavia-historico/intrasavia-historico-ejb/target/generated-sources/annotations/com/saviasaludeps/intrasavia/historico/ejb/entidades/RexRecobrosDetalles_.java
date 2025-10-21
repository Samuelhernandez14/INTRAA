package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(RexRecobrosDetalles.class)
public abstract class RexRecobrosDetalles_ {

	public static volatile SingularAttribute<RexRecobrosDetalles, String> nitIps;
	public static volatile SingularAttribute<RexRecobrosDetalles, MaPatologias> idPatologia;
	public static volatile SingularAttribute<RexRecobrosDetalles, Integer> item;
	public static volatile SingularAttribute<RexRecobrosDetalles, String> razonSocial;
	public static volatile SingularAttribute<RexRecobrosDetalles, Long> numRadica;
	public static volatile SingularAttribute<RexRecobrosDetalles, String> origenRecobro;
	public static volatile SingularAttribute<RexRecobrosDetalles, Long> porcRecobro;
	public static volatile SingularAttribute<RexRecobrosDetalles, RexRecobros> idRecobro;
	public static volatile SingularAttribute<RexRecobrosDetalles, Integer> idIps;
	public static volatile SingularAttribute<RexRecobrosDetalles, String> patologiaAltoCosto;
	public static volatile SingularAttribute<RexRecobrosDetalles, Integer> idRecobroDetalle;
	public static volatile SingularAttribute<RexRecobrosDetalles, String> tipoRecobro;

	public static final String NIT_IPS = "nitIps";
	public static final String ID_PATOLOGIA = "idPatologia";
	public static final String ITEM = "item";
	public static final String RAZON_SOCIAL = "razonSocial";
	public static final String NUM_RADICA = "numRadica";
	public static final String ORIGEN_RECOBRO = "origenRecobro";
	public static final String PORC_RECOBRO = "porcRecobro";
	public static final String ID_RECOBRO = "idRecobro";
	public static final String ID_IPS = "idIps";
	public static final String PATOLOGIA_ALTO_COSTO = "patologiaAltoCosto";
	public static final String ID_RECOBRO_DETALLE = "idRecobroDetalle";
	public static final String TIPO_RECOBRO = "tipoRecobro";

}

