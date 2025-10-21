package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ReRecobrosDetalle.class)
public abstract class ReRecobrosDetalle_ {

	public static volatile SingularAttribute<ReRecobrosDetalle, String> nitIps;
	public static volatile SingularAttribute<ReRecobrosDetalle, Integer> item;
	public static volatile SingularAttribute<ReRecobrosDetalle, String> razonSocial;
	public static volatile SingularAttribute<ReRecobrosDetalle, Long> numRadica;
	public static volatile SingularAttribute<ReRecobrosDetalle, String> origenRecobro;
	public static volatile SingularAttribute<ReRecobrosDetalle, Long> porcRecobro;
	public static volatile SingularAttribute<ReRecobrosDetalle, ReRecobros> idReRecobros;
	public static volatile SingularAttribute<ReRecobrosDetalle, String> patologiaAltoCosto;
	public static volatile SingularAttribute<ReRecobrosDetalle, Integer> idReDetalleRecobros;
	public static volatile SingularAttribute<ReRecobrosDetalle, String> tipoRecobro;

	public static final String NIT_IPS = "nitIps";
	public static final String ITEM = "item";
	public static final String RAZON_SOCIAL = "razonSocial";
	public static final String NUM_RADICA = "numRadica";
	public static final String ORIGEN_RECOBRO = "origenRecobro";
	public static final String PORC_RECOBRO = "porcRecobro";
	public static final String ID_RE_RECOBROS = "idReRecobros";
	public static final String PATOLOGIA_ALTO_COSTO = "patologiaAltoCosto";
	public static final String ID_RE_DETALLE_RECOBROS = "idReDetalleRecobros";
	public static final String TIPO_RECOBRO = "tipoRecobro";

}

