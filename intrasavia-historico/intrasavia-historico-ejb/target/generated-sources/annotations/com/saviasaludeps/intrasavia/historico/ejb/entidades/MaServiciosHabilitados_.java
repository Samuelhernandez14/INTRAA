package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaServiciosHabilitados.class)
public abstract class MaServiciosHabilitados_ {

	public static volatile SingularAttribute<MaServiciosHabilitados, Integer> codServicioHabilitado;
	public static volatile ListAttribute<MaServiciosHabilitados, CoContratosIpsServiciosHabilitados> coContratosIpsServiciosHabilitadosList;
	public static volatile SingularAttribute<MaServiciosHabilitados, String> nomServicioHabilitado;
	public static volatile SingularAttribute<MaServiciosHabilitados, Integer> idServicioHabilitado;
	public static volatile SingularAttribute<MaServiciosHabilitados, Integer> somServicioHabilitado;

	public static final String COD_SERVICIO_HABILITADO = "codServicioHabilitado";
	public static final String CO_CONTRATOS_IPS_SERVICIOS_HABILITADOS_LIST = "coContratosIpsServiciosHabilitadosList";
	public static final String NOM_SERVICIO_HABILITADO = "nomServicioHabilitado";
	public static final String ID_SERVICIO_HABILITADO = "idServicioHabilitado";
	public static final String SOM_SERVICIO_HABILITADO = "somServicioHabilitado";

}

