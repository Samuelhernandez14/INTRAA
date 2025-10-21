package com.saviasaludeps.intrasavia.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(FiOrdenDetalles.class)
public abstract class FiOrdenDetalles_ {

	public static volatile SingularAttribute<FiOrdenDetalles, String> descripcion;
	public static volatile SingularAttribute<FiOrdenDetalles, Integer> maeUnidadMedida;
	public static volatile SingularAttribute<FiOrdenDetalles, Integer> porcentajeIva;
	public static volatile SingularAttribute<FiOrdenDetalles, BigDecimal> subTotal;
	public static volatile SingularAttribute<FiOrdenDetalles, BigDecimal> valorUnitario;
	public static volatile SingularAttribute<FiOrdenDetalles, BigDecimal> total;
	public static volatile SingularAttribute<FiOrdenDetalles, String> usuarioCrea;
	public static volatile SingularAttribute<FiOrdenDetalles, BigDecimal> valorIva;
	public static volatile SingularAttribute<FiOrdenDetalles, String> terminalCrea;
	public static volatile SingularAttribute<FiOrdenDetalles, Date> fechaHoraCrea;
	public static volatile SingularAttribute<FiOrdenDetalles, FiOrdenes> fiOrdenesId;
	public static volatile SingularAttribute<FiOrdenDetalles, Integer> id;
	public static volatile SingularAttribute<FiOrdenDetalles, Integer> cantidad;

	public static final String DESCRIPCION = "descripcion";
	public static final String MAE_UNIDAD_MEDIDA = "maeUnidadMedida";
	public static final String PORCENTAJE_IVA = "porcentajeIva";
	public static final String SUB_TOTAL = "subTotal";
	public static final String VALOR_UNITARIO = "valorUnitario";
	public static final String TOTAL = "total";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String VALOR_IVA = "valorIva";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FI_ORDENES_ID = "fiOrdenesId";
	public static final String ID = "id";
	public static final String CANTIDAD = "cantidad";

}

