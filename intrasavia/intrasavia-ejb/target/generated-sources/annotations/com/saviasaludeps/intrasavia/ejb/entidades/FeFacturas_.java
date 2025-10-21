package com.saviasaludeps.intrasavia.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(FeFacturas.class)
public abstract class FeFacturas_ {

	public static volatile SingularAttribute<FeFacturas, BigDecimal> valorComision;
	public static volatile SingularAttribute<FeFacturas, Integer> tipo;
	public static volatile SingularAttribute<FeFacturas, BigDecimal> valorCopago;
	public static volatile SingularAttribute<FeFacturas, Date> fechaHoraRips;
	public static volatile SingularAttribute<FeFacturas, BigDecimal> valorNeto;
	public static volatile SingularAttribute<FeFacturas, BigDecimal> valorBruto;
	public static volatile SingularAttribute<FeFacturas, Empresas> empresasId;
	public static volatile SingularAttribute<FeFacturas, Date> fechaFinal;
	public static volatile SingularAttribute<FeFacturas, BigDecimal> valorImpuesto;
	public static volatile SingularAttribute<FeFacturas, FeProveedores> feProveedoresId;
	public static volatile SingularAttribute<FeFacturas, Date> fechaHoraDian;
	public static volatile SingularAttribute<FeFacturas, Boolean> rips;
	public static volatile SingularAttribute<FeFacturas, String> ct;
	public static volatile SingularAttribute<FeFacturas, String> factura;
	public static volatile SingularAttribute<FeFacturas, BigDecimal> valorDescuento;
	public static volatile SingularAttribute<FeFacturas, Date> fechaInicio;
	public static volatile SingularAttribute<FeFacturas, Date> fechaFactura;
	public static volatile SingularAttribute<FeFacturas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<FeFacturas, Integer> id;
	public static volatile SingularAttribute<FeFacturas, Boolean> dian;

	public static final String VALOR_COMISION = "valorComision";
	public static final String TIPO = "tipo";
	public static final String VALOR_COPAGO = "valorCopago";
	public static final String FECHA_HORA_RIPS = "fechaHoraRips";
	public static final String VALOR_NETO = "valorNeto";
	public static final String VALOR_BRUTO = "valorBruto";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String FECHA_FINAL = "fechaFinal";
	public static final String VALOR_IMPUESTO = "valorImpuesto";
	public static final String FE_PROVEEDORES_ID = "feProveedoresId";
	public static final String FECHA_HORA_DIAN = "fechaHoraDian";
	public static final String RIPS = "rips";
	public static final String CT = "ct";
	public static final String FACTURA = "factura";
	public static final String VALOR_DESCUENTO = "valorDescuento";
	public static final String FECHA_INICIO = "fechaInicio";
	public static final String FECHA_FACTURA = "fechaFactura";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String DIAN = "dian";

}

