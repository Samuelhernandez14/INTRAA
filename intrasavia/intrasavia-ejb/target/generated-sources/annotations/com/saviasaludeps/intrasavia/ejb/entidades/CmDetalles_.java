package com.saviasaludeps.intrasavia.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmDetalles.class)
public abstract class CmDetalles_ {

	public static volatile SingularAttribute<CmDetalles, Integer> radicadoGlosa;
	public static volatile SingularAttribute<CmDetalles, String> codigoServicio;
	public static volatile SingularAttribute<CmDetalles, BigDecimal> valorCopago;
	public static volatile SingularAttribute<CmDetalles, BigDecimal> valorFacturado;
	public static volatile SingularAttribute<CmDetalles, String> documento;
	public static volatile SingularAttribute<CmDetalles, BigDecimal> porcentajeAceptadoIps;
	public static volatile SingularAttribute<CmDetalles, BigDecimal> valorPagadoEps;
	public static volatile SingularAttribute<CmDetalles, String> terminalModifica;
	public static volatile SingularAttribute<CmDetalles, String> usuarioCrea;
	public static volatile SingularAttribute<CmDetalles, BigDecimal> porcentajePagadoEps;
	public static volatile SingularAttribute<CmDetalles, String> terminalCrea;
	public static volatile SingularAttribute<CmDetalles, CmFacturas> cmFacturasId;
	public static volatile SingularAttribute<CmDetalles, Date> fechaHoraCrea;
	public static volatile SingularAttribute<CmDetalles, Integer> id;
	public static volatile SingularAttribute<CmDetalles, String> observacionRespuestaDetalles;
	public static volatile SingularAttribute<CmDetalles, String> observacion;
	public static volatile ListAttribute<CmDetalles, CmGlosaRespuestaDetalles> cmGlosaRespuestaDetallesList;
	public static volatile ListAttribute<CmDetalles, CmConceptosContables> cmConceptosContablesList;
	public static volatile SingularAttribute<CmDetalles, BigDecimal> valorPendiente;
	public static volatile SingularAttribute<CmDetalles, BigDecimal> valorAceptadoIps;
	public static volatile SingularAttribute<CmDetalles, BigDecimal> valorTotalDetalle;
	public static volatile SingularAttribute<CmDetalles, BigDecimal> valorPagado;
	public static volatile SingularAttribute<CmDetalles, String> nombreServicio;
	public static volatile SingularAttribute<CmDetalles, String> tipoDocumento;
	public static volatile SingularAttribute<CmDetalles, BigDecimal> valorPendienteActual;
	public static volatile SingularAttribute<CmDetalles, String> motivoGlosa;
	public static volatile SingularAttribute<CmDetalles, String> nombreCompletoAfiliado;
	public static volatile SingularAttribute<CmDetalles, Date> fechaHoraModifica;
	public static volatile SingularAttribute<CmDetalles, String> usuarioModifica;
	public static volatile SingularAttribute<CmDetalles, Integer> consecutivoItem;

	public static final String RADICADO_GLOSA = "radicadoGlosa";
	public static final String CODIGO_SERVICIO = "codigoServicio";
	public static final String VALOR_COPAGO = "valorCopago";
	public static final String VALOR_FACTURADO = "valorFacturado";
	public static final String DOCUMENTO = "documento";
	public static final String PORCENTAJE_ACEPTADO_IPS = "porcentajeAceptadoIps";
	public static final String VALOR_PAGADO_EPS = "valorPagadoEps";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PORCENTAJE_PAGADO_EPS = "porcentajePagadoEps";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String CM_FACTURAS_ID = "cmFacturasId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String OBSERVACION_RESPUESTA_DETALLES = "observacionRespuestaDetalles";
	public static final String OBSERVACION = "observacion";
	public static final String CM_GLOSA_RESPUESTA_DETALLES_LIST = "cmGlosaRespuestaDetallesList";
	public static final String CM_CONCEPTOS_CONTABLES_LIST = "cmConceptosContablesList";
	public static final String VALOR_PENDIENTE = "valorPendiente";
	public static final String VALOR_ACEPTADO_IPS = "valorAceptadoIps";
	public static final String VALOR_TOTAL_DETALLE = "valorTotalDetalle";
	public static final String VALOR_PAGADO = "valorPagado";
	public static final String NOMBRE_SERVICIO = "nombreServicio";
	public static final String TIPO_DOCUMENTO = "tipoDocumento";
	public static final String VALOR_PENDIENTE_ACTUAL = "valorPendienteActual";
	public static final String MOTIVO_GLOSA = "motivoGlosa";
	public static final String NOMBRE_COMPLETO_AFILIADO = "nombreCompletoAfiliado";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String CONSECUTIVO_ITEM = "consecutivoItem";

}

