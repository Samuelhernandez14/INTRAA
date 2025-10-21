package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CoContratosIpsServiciosHabilitados.class)
public abstract class CoContratosIpsServiciosHabilitados_ {

	public static volatile SingularAttribute<CoContratosIpsServiciosHabilitados, String> servHabilitadoContratado;
	public static volatile SingularAttribute<CoContratosIpsServiciosHabilitados, String> complejidad;
	public static volatile SingularAttribute<CoContratosIpsServiciosHabilitados, MaServiciosHabilitados> idMaServicioHabilitado;
	public static volatile SingularAttribute<CoContratosIpsServiciosHabilitados, Integer> modeloContratado;
	public static volatile SingularAttribute<CoContratosIpsServiciosHabilitados, String> regional;
	public static volatile SingularAttribute<CoContratosIpsServiciosHabilitados, CoContratosIps> idContratosIps;
	public static volatile SingularAttribute<CoContratosIpsServiciosHabilitados, String> numContrato;
	public static volatile SingularAttribute<CoContratosIpsServiciosHabilitados, String> codServicio;
	public static volatile SingularAttribute<CoContratosIpsServiciosHabilitados, Integer> idServiciosHabilitados;

	public static final String SERV_HABILITADO_CONTRATADO = "servHabilitadoContratado";
	public static final String COMPLEJIDAD = "complejidad";
	public static final String ID_MA_SERVICIO_HABILITADO = "idMaServicioHabilitado";
	public static final String MODELO_CONTRATADO = "modeloContratado";
	public static final String REGIONAL = "regional";
	public static final String ID_CONTRATOS_IPS = "idContratosIps";
	public static final String NUM_CONTRATO = "numContrato";
	public static final String COD_SERVICIO = "codServicio";
	public static final String ID_SERVICIOS_HABILITADOS = "idServiciosHabilitados";

}

