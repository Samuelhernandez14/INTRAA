package com.saviasaludeps.intrasavia.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(FiOrdenes.class)
public abstract class FiOrdenes_ {

	public static volatile SingularAttribute<FiOrdenes, Integer> estado;
	public static volatile SingularAttribute<FiOrdenes, IntAreas> areasId;
	public static volatile SingularAttribute<FiOrdenes, Integer> porcentajeRetefuente;
	public static volatile SingularAttribute<FiOrdenes, String> actaNumero;
	public static volatile SingularAttribute<FiOrdenes, Integer> plazo;
	public static volatile SingularAttribute<FiOrdenes, String> solicito;
	public static volatile SingularAttribute<FiOrdenes, GnEmpresas> empresasId;
	public static volatile SingularAttribute<FiOrdenes, String> objeto;
	public static volatile ListAttribute<FiOrdenes, FiAdjuntos> fiAdjuntosList;
	public static volatile SingularAttribute<FiOrdenes, Date> actaFecha;
	public static volatile SingularAttribute<FiOrdenes, BigDecimal> subTotal;
	public static volatile SingularAttribute<FiOrdenes, String> reviso;
	public static volatile SingularAttribute<FiOrdenes, Integer> maeActaTipo;
	public static volatile SingularAttribute<FiOrdenes, IntProveedores> proveedoresId;
	public static volatile SingularAttribute<FiOrdenes, String> terminalModifica;
	public static volatile SingularAttribute<FiOrdenes, BigDecimal> valorRetefuente;
	public static volatile SingularAttribute<FiOrdenes, BigDecimal> total;
	public static volatile SingularAttribute<FiOrdenes, Date> fechaHoraRevisa;
	public static volatile SingularAttribute<FiOrdenes, String> usuarioCrea;
	public static volatile SingularAttribute<FiOrdenes, BigDecimal> valorIva;
	public static volatile SingularAttribute<FiOrdenes, String> terminalCrea;
	public static volatile SingularAttribute<FiOrdenes, BigDecimal> subTotalSinIva;
	public static volatile SingularAttribute<FiOrdenes, Date> fechaHoraCrea;
	public static volatile SingularAttribute<FiOrdenes, Date> fechaHoraAprueba;
	public static volatile SingularAttribute<FiOrdenes, Integer> id;
	public static volatile SingularAttribute<FiOrdenes, IntPersonas> revisaId;
	public static volatile SingularAttribute<FiOrdenes, String> aprobo;
	public static volatile SingularAttribute<FiOrdenes, String> observacion;
	public static volatile SingularAttribute<FiOrdenes, BigDecimal> anticipo;
	public static volatile SingularAttribute<FiOrdenes, Integer> maeTipoOrden;
	public static volatile SingularAttribute<FiOrdenes, IntPersonas> solicitaId;
	public static volatile ListAttribute<FiOrdenes, FiOrdenDetalles> fiOrdenDetallesList;
	public static volatile SingularAttribute<FiOrdenes, BigDecimal> valorAdicional;
	public static volatile SingularAttribute<FiOrdenes, BigDecimal> valorImpuestoConsumo;
	public static volatile SingularAttribute<FiOrdenes, IntPersonas> apruebaId;
	public static volatile SingularAttribute<FiOrdenes, Date> fechaHoraSolicita;
	public static volatile SingularAttribute<FiOrdenes, BigDecimal> valorDescuento;
	public static volatile SingularAttribute<FiOrdenes, Date> fechaHoraModifica;
	public static volatile SingularAttribute<FiOrdenes, Date> fechaOrden;
	public static volatile SingularAttribute<FiOrdenes, String> usuarioModifica;
	public static volatile SingularAttribute<FiOrdenes, Integer> porcentajeImpuestoConsumo;

	public static final String ESTADO = "estado";
	public static final String AREAS_ID = "areasId";
	public static final String PORCENTAJE_RETEFUENTE = "porcentajeRetefuente";
	public static final String ACTA_NUMERO = "actaNumero";
	public static final String PLAZO = "plazo";
	public static final String SOLICITO = "solicito";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String OBJETO = "objeto";
	public static final String FI_ADJUNTOS_LIST = "fiAdjuntosList";
	public static final String ACTA_FECHA = "actaFecha";
	public static final String SUB_TOTAL = "subTotal";
	public static final String REVISO = "reviso";
	public static final String MAE_ACTA_TIPO = "maeActaTipo";
	public static final String PROVEEDORES_ID = "proveedoresId";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String VALOR_RETEFUENTE = "valorRetefuente";
	public static final String TOTAL = "total";
	public static final String FECHA_HORA_REVISA = "fechaHoraRevisa";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String VALOR_IVA = "valorIva";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String SUB_TOTAL_SIN_IVA = "subTotalSinIva";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_APRUEBA = "fechaHoraAprueba";
	public static final String ID = "id";
	public static final String REVISA_ID = "revisaId";
	public static final String APROBO = "aprobo";
	public static final String OBSERVACION = "observacion";
	public static final String ANTICIPO = "anticipo";
	public static final String MAE_TIPO_ORDEN = "maeTipoOrden";
	public static final String SOLICITA_ID = "solicitaId";
	public static final String FI_ORDEN_DETALLES_LIST = "fiOrdenDetallesList";
	public static final String VALOR_ADICIONAL = "valorAdicional";
	public static final String VALOR_IMPUESTO_CONSUMO = "valorImpuestoConsumo";
	public static final String APRUEBA_ID = "apruebaId";
	public static final String FECHA_HORA_SOLICITA = "fechaHoraSolicita";
	public static final String VALOR_DESCUENTO = "valorDescuento";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String FECHA_ORDEN = "fechaOrden";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String PORCENTAJE_IMPUESTO_CONSUMO = "porcentajeImpuestoConsumo";

}

