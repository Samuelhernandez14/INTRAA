package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmConciliacionesDetalles.class)
public abstract class CmConciliacionesDetalles_ {

	public static volatile SingularAttribute<CmConciliacionesDetalles, Integer> idCmConciliacionDetalle;
	public static volatile SingularAttribute<CmConciliacionesDetalles, Double> valorConciliar;
	public static volatile SingularAttribute<CmConciliacionesDetalles, String> notaCredito;
	public static volatile SingularAttribute<CmConciliacionesDetalles, Long> numRadica;
	public static volatile SingularAttribute<CmConciliacionesDetalles, String> estadoFacturaConciliacion;
	public static volatile SingularAttribute<CmConciliacionesDetalles, Date> fecContable;
	public static volatile SingularAttribute<CmConciliacionesDetalles, Double> valorAFavorEps;
	public static volatile ListAttribute<CmConciliacionesDetalles, CmConciliacionesDetallesItem> cmConciliacionesDetallesItemList;
	public static volatile SingularAttribute<CmConciliacionesDetalles, Long> numConciliacion;
	public static volatile SingularAttribute<CmConciliacionesDetalles, String> obsFactura;
	public static volatile SingularAttribute<CmConciliacionesDetalles, CmConciliaciones> idCmConciliacion;
	public static volatile SingularAttribute<CmConciliacionesDetalles, Double> valorAceptadaIps;

	public static final String ID_CM_CONCILIACION_DETALLE = "idCmConciliacionDetalle";
	public static final String VALOR_CONCILIAR = "valorConciliar";
	public static final String NOTA_CREDITO = "notaCredito";
	public static final String NUM_RADICA = "numRadica";
	public static final String ESTADO_FACTURA_CONCILIACION = "estadoFacturaConciliacion";
	public static final String FEC_CONTABLE = "fecContable";
	public static final String VALOR_AFAVOR_EPS = "valorAFavorEps";
	public static final String CM_CONCILIACIONES_DETALLES_ITEM_LIST = "cmConciliacionesDetallesItemList";
	public static final String NUM_CONCILIACION = "numConciliacion";
	public static final String OBS_FACTURA = "obsFactura";
	public static final String ID_CM_CONCILIACION = "idCmConciliacion";
	public static final String VALOR_ACEPTADA_IPS = "valorAceptadaIps";

}

