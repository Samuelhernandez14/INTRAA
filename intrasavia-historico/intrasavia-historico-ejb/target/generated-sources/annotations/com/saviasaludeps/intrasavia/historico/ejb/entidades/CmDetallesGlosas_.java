package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigDecimal;
import java.math.BigInteger;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmDetallesGlosas.class)
public abstract class CmDetallesGlosas_ {

	public static volatile SingularAttribute<CmDetallesGlosas, String> obsGlosa2;
	public static volatile SingularAttribute<CmDetallesGlosas, String> obsGlosa3;
	public static volatile SingularAttribute<CmDetallesGlosas, Integer> item;
	public static volatile SingularAttribute<CmDetallesGlosas, String> obsGlosa1;
	public static volatile SingularAttribute<CmDetallesGlosas, String> obsGlosa6;
	public static volatile SingularAttribute<CmDetallesGlosas, String> obsGlosa;
	public static volatile SingularAttribute<CmDetallesGlosas, Integer> idDetalleGlosa;
	public static volatile SingularAttribute<CmDetallesGlosas, String> glosa;
	public static volatile SingularAttribute<CmDetallesGlosas, String> obsGlosa4;
	public static volatile SingularAttribute<CmDetallesGlosas, String> obsGlosaParcial;
	public static volatile SingularAttribute<CmDetallesGlosas, Short> codGlosa;
	public static volatile SingularAttribute<CmDetallesGlosas, String> obsGlosa5;
	public static volatile SingularAttribute<CmDetallesGlosas, BigDecimal> valorGlosa;
	public static volatile ListAttribute<CmDetallesGlosas, CmConciliacionesDetallesItem> cmConciliacionesDetallesItemList;
	public static volatile SingularAttribute<CmDetallesGlosas, BigDecimal> valorPorcentajeGlosa;
	public static volatile SingularAttribute<CmDetallesGlosas, BigInteger> numRadica;
	public static volatile SingularAttribute<CmDetallesGlosas, String> claseGlosa;
	public static volatile SingularAttribute<CmDetallesGlosas, CmCuentasMedicasDetalles> idCuentaMedicaDetalle;
	public static volatile SingularAttribute<CmDetallesGlosas, String> obsGlosaTotal;

	public static final String OBS_GLOSA2 = "obsGlosa2";
	public static final String OBS_GLOSA3 = "obsGlosa3";
	public static final String ITEM = "item";
	public static final String OBS_GLOSA1 = "obsGlosa1";
	public static final String OBS_GLOSA6 = "obsGlosa6";
	public static final String OBS_GLOSA = "obsGlosa";
	public static final String ID_DETALLE_GLOSA = "idDetalleGlosa";
	public static final String GLOSA = "glosa";
	public static final String OBS_GLOSA4 = "obsGlosa4";
	public static final String OBS_GLOSA_PARCIAL = "obsGlosaParcial";
	public static final String COD_GLOSA = "codGlosa";
	public static final String OBS_GLOSA5 = "obsGlosa5";
	public static final String VALOR_GLOSA = "valorGlosa";
	public static final String CM_CONCILIACIONES_DETALLES_ITEM_LIST = "cmConciliacionesDetallesItemList";
	public static final String VALOR_PORCENTAJE_GLOSA = "valorPorcentajeGlosa";
	public static final String NUM_RADICA = "numRadica";
	public static final String CLASE_GLOSA = "claseGlosa";
	public static final String ID_CUENTA_MEDICA_DETALLE = "idCuentaMedicaDetalle";
	public static final String OBS_GLOSA_TOTAL = "obsGlosaTotal";

}

