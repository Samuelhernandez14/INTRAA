package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CoContratosIpsDetalle.class)
public abstract class CoContratosIpsDetalle_ {

	public static volatile SingularAttribute<CoContratosIpsDetalle, Long> valorContratado;
	public static volatile SingularAttribute<CoContratosIpsDetalle, String> obsServicio;
	public static volatile SingularAttribute<CoContratosIpsDetalle, String> estado;
	public static volatile SingularAttribute<CoContratosIpsDetalle, Integer> modeloContratado;
	public static volatile SingularAttribute<CoContratosIpsDetalle, String> regional;
	public static volatile SingularAttribute<CoContratosIpsDetalle, Integer> idContratoIpsDetalle;
	public static volatile SingularAttribute<CoContratosIpsDetalle, String> grupoServicio;
	public static volatile SingularAttribute<CoContratosIpsDetalle, String> numContrato;
	public static volatile SingularAttribute<CoContratosIpsDetalle, BigDecimal> porcVariacion;
	public static volatile SingularAttribute<CoContratosIpsDetalle, MaManualesTarifarios> idManualTarifario;
	public static volatile SingularAttribute<CoContratosIpsDetalle, CoContratosIps> idContratoIps;
	public static volatile SingularAttribute<CoContratosIpsDetalle, Short> periodoTarifa;
	public static volatile SingularAttribute<CoContratosIpsDetalle, Date> fecInicial;
	public static volatile SingularAttribute<CoContratosIpsDetalle, Date> fecFinal;
	public static volatile SingularAttribute<CoContratosIpsDetalle, Long> valorBase;
	public static volatile SingularAttribute<CoContratosIpsDetalle, MaServicios> idServicio;
	public static volatile SingularAttribute<CoContratosIpsDetalle, String> codServicio;

	public static final String VALOR_CONTRATADO = "valorContratado";
	public static final String OBS_SERVICIO = "obsServicio";
	public static final String ESTADO = "estado";
	public static final String MODELO_CONTRATADO = "modeloContratado";
	public static final String REGIONAL = "regional";
	public static final String ID_CONTRATO_IPS_DETALLE = "idContratoIpsDetalle";
	public static final String GRUPO_SERVICIO = "grupoServicio";
	public static final String NUM_CONTRATO = "numContrato";
	public static final String PORC_VARIACION = "porcVariacion";
	public static final String ID_MANUAL_TARIFARIO = "idManualTarifario";
	public static final String ID_CONTRATO_IPS = "idContratoIps";
	public static final String PERIODO_TARIFA = "periodoTarifa";
	public static final String FEC_INICIAL = "fecInicial";
	public static final String FEC_FINAL = "fecFinal";
	public static final String VALOR_BASE = "valorBase";
	public static final String ID_SERVICIO = "idServicio";
	public static final String COD_SERVICIO = "codServicio";

}

