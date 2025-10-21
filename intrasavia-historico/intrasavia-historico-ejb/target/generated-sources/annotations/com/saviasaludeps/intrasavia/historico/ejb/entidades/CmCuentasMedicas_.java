package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmCuentasMedicas.class)
public abstract class CmCuentasMedicas_ {

	public static volatile SingularAttribute<CmCuentasMedicas, BigDecimal> valorCopago;
	public static volatile SingularAttribute<CmCuentasMedicas, BigDecimal> valorGlosaAceptadaEps;
	public static volatile SingularAttribute<CmCuentasMedicas, String> regional;
	public static volatile ListAttribute<CmCuentasMedicas, CmRespuestasGlosas> cmRespuestasGlosasList;
	public static volatile SingularAttribute<CmCuentasMedicas, String> estadoFactura;
	public static volatile SingularAttribute<CmCuentasMedicas, String> numFactura;
	public static volatile SingularAttribute<CmCuentasMedicas, BigDecimal> valorBaseGravable;
	public static volatile SingularAttribute<CmCuentasMedicas, String> codHabilitacionIps2;
	public static volatile SingularAttribute<CmCuentasMedicas, BigDecimal> valorFactura;
	public static volatile SingularAttribute<CmCuentasMedicas, BigDecimal> valorRetefuente;
	public static volatile SingularAttribute<CmCuentasMedicas, BigDecimal> valorIva;
	public static volatile SingularAttribute<CmCuentasMedicas, String> nit;
	public static volatile SingularAttribute<CmCuentasMedicas, String> tipoContrato;
	public static volatile SingularAttribute<CmCuentasMedicas, BigDecimal> valorNotaCredito;
	public static volatile SingularAttribute<CmCuentasMedicas, BigDecimal> valorNotaDebito;
	public static volatile SingularAttribute<CmCuentasMedicas, BigInteger> periodoCobro;
	public static volatile SingularAttribute<CmCuentasMedicas, String> regimen;
	public static volatile SingularAttribute<CmCuentasMedicas, String> codHabilitacionIps;
	public static volatile SingularAttribute<CmCuentasMedicas, BigDecimal> valorRegistrado;
	public static volatile SingularAttribute<CmCuentasMedicas, String> documentoSigic;
	public static volatile SingularAttribute<CmCuentasMedicas, Date> fecContable;
	public static volatile SingularAttribute<CmCuentasMedicas, CoIps> idIps;
	public static volatile SingularAttribute<CmCuentasMedicas, BigDecimal> valorPagado;
	public static volatile SingularAttribute<CmCuentasMedicas, BigDecimal> valorGlosa;
	public static volatile SingularAttribute<CmCuentasMedicas, String> observacionRadicacion;
	public static volatile SingularAttribute<CmCuentasMedicas, String> motivoDevolucion;
	public static volatile SingularAttribute<CmCuentasMedicas, String> codEps;
	public static volatile SingularAttribute<CmCuentasMedicas, String> contratoIps;
	public static volatile SingularAttribute<CmCuentasMedicas, Integer> idCuentaMedica;
	public static volatile SingularAttribute<CmCuentasMedicas, Date> fecFactura;
	public static volatile SingularAttribute<CmCuentasMedicas, String> numFactura2;
	public static volatile ListAttribute<CmCuentasMedicas, CmRipsFacturas> cmRipsFacturasList;
	public static volatile SingularAttribute<CmCuentasMedicas, Date> fecRadicacion;
	public static volatile SingularAttribute<CmCuentasMedicas, BigInteger> numRadica;
	public static volatile SingularAttribute<CmCuentasMedicas, BigDecimal> valorDescuento;
	public static volatile ListAttribute<CmCuentasMedicas, CmCuentasMedicasLog> cmCuentasMedicasLogList;
	public static volatile ListAttribute<CmCuentasMedicas, CmCuentasMedicasDetalles> cmCuentasMedicasDetallesList;
	public static volatile SingularAttribute<CmCuentasMedicas, String> tipoCuenta;
	public static volatile SingularAttribute<CmCuentasMedicas, Date> fecProcesoRadica;
	public static volatile SingularAttribute<CmCuentasMedicas, BigDecimal> valorGlosaAceptadaIps;

	public static final String VALOR_COPAGO = "valorCopago";
	public static final String VALOR_GLOSA_ACEPTADA_EPS = "valorGlosaAceptadaEps";
	public static final String REGIONAL = "regional";
	public static final String CM_RESPUESTAS_GLOSAS_LIST = "cmRespuestasGlosasList";
	public static final String ESTADO_FACTURA = "estadoFactura";
	public static final String NUM_FACTURA = "numFactura";
	public static final String VALOR_BASE_GRAVABLE = "valorBaseGravable";
	public static final String COD_HABILITACION_IPS2 = "codHabilitacionIps2";
	public static final String VALOR_FACTURA = "valorFactura";
	public static final String VALOR_RETEFUENTE = "valorRetefuente";
	public static final String VALOR_IVA = "valorIva";
	public static final String NIT = "nit";
	public static final String TIPO_CONTRATO = "tipoContrato";
	public static final String VALOR_NOTA_CREDITO = "valorNotaCredito";
	public static final String VALOR_NOTA_DEBITO = "valorNotaDebito";
	public static final String PERIODO_COBRO = "periodoCobro";
	public static final String REGIMEN = "regimen";
	public static final String COD_HABILITACION_IPS = "codHabilitacionIps";
	public static final String VALOR_REGISTRADO = "valorRegistrado";
	public static final String DOCUMENTO_SIGIC = "documentoSigic";
	public static final String FEC_CONTABLE = "fecContable";
	public static final String ID_IPS = "idIps";
	public static final String VALOR_PAGADO = "valorPagado";
	public static final String VALOR_GLOSA = "valorGlosa";
	public static final String OBSERVACION_RADICACION = "observacionRadicacion";
	public static final String MOTIVO_DEVOLUCION = "motivoDevolucion";
	public static final String COD_EPS = "codEps";
	public static final String CONTRATO_IPS = "contratoIps";
	public static final String ID_CUENTA_MEDICA = "idCuentaMedica";
	public static final String FEC_FACTURA = "fecFactura";
	public static final String NUM_FACTURA2 = "numFactura2";
	public static final String CM_RIPS_FACTURAS_LIST = "cmRipsFacturasList";
	public static final String FEC_RADICACION = "fecRadicacion";
	public static final String NUM_RADICA = "numRadica";
	public static final String VALOR_DESCUENTO = "valorDescuento";
	public static final String CM_CUENTAS_MEDICAS_LOG_LIST = "cmCuentasMedicasLogList";
	public static final String CM_CUENTAS_MEDICAS_DETALLES_LIST = "cmCuentasMedicasDetallesList";
	public static final String TIPO_CUENTA = "tipoCuenta";
	public static final String FEC_PROCESO_RADICA = "fecProcesoRadica";
	public static final String VALOR_GLOSA_ACEPTADA_IPS = "valorGlosaAceptadaIps";

}

