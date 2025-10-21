package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaActividadesEconomicas.class)
public abstract class MaActividadesEconomicas_ {

	public static volatile SingularAttribute<MaActividadesEconomicas, String> codActividadEconomica;
	public static volatile ListAttribute<MaActividadesEconomicas, CoIps> coIpsList;
	public static volatile SingularAttribute<MaActividadesEconomicas, String> nomActividadEconomica;
	public static volatile SingularAttribute<MaActividadesEconomicas, Integer> idActividadEconomica;

	public static final String COD_ACTIVIDAD_ECONOMICA = "codActividadEconomica";
	public static final String CO_IPS_LIST = "coIpsList";
	public static final String NOM_ACTIVIDAD_ECONOMICA = "nomActividadEconomica";
	public static final String ID_ACTIVIDAD_ECONOMICA = "idActividadEconomica";

}

