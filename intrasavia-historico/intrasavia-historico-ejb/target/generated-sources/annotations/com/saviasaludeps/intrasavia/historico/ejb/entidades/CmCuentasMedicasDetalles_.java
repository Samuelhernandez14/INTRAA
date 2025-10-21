package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmCuentasMedicasDetalles.class)
public abstract class CmCuentasMedicasDetalles_ {

	public static volatile SingularAttribute<CmCuentasMedicasDetalles, String> descripcionServicio;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, BigDecimal> valorCopago;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, Integer> idUsuario;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, BigDecimal> costoServicio;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, String> docAfiliadoItem;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, String> numFactura;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, String> autorizacionSistema;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, BigDecimal> valorUnitario;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, BigDecimal> valorAPagar;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, Integer> idAmbitoAtencion;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, Integer> codAmbitoAtencion;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, BigDecimal> valorIva;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, Integer> idTipoDocAfiliadoItem;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, Integer> idCuentaMedicaDetalle;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, String> autorizacionRegistrada;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, String> contratoAfil;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, Integer> orden;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, String> descServicioRips;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, Integer> cantServicio;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, Integer> item;
	public static volatile ListAttribute<CmCuentasMedicasDetalles, CmDetallesDiagnosticos> cmDetallesDiagnosticosList;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, Date> fecPrestacion;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, BigDecimal> noPagoGlosa;
	public static volatile ListAttribute<CmCuentasMedicasDetalles, CmDetallesGlosas> cmDetallesGlosasList;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, Short> codFinalidad;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, BigDecimal> valorCobradoIps;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, String> codTipoDocAfiliadoItem;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, CmCuentasMedicas> idCuentaMedica;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, AuAnexo4> idAutorizacion;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, String> codServicio2;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, String> crefi;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, BigInteger> numRadica;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, BigDecimal> valorGravable;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, Integer> idAfiliado;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, CmConceptosContables> idConceptoContable;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, String> usuario;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, Integer> idServicio;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, String> codGrupo;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, Integer> idFinalidad;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, String> archivoRips;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, String> codServicio;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, BigDecimal> valorCopagoSistema;
	public static volatile SingularAttribute<CmCuentasMedicasDetalles, BigDecimal> pagoGlosas;

	public static final String DESCRIPCION_SERVICIO = "descripcionServicio";
	public static final String VALOR_COPAGO = "valorCopago";
	public static final String ID_USUARIO = "idUsuario";
	public static final String COSTO_SERVICIO = "costoServicio";
	public static final String DOC_AFILIADO_ITEM = "docAfiliadoItem";
	public static final String NUM_FACTURA = "numFactura";
	public static final String AUTORIZACION_SISTEMA = "autorizacionSistema";
	public static final String VALOR_UNITARIO = "valorUnitario";
	public static final String VALOR_APAGAR = "valorAPagar";
	public static final String ID_AMBITO_ATENCION = "idAmbitoAtencion";
	public static final String COD_AMBITO_ATENCION = "codAmbitoAtencion";
	public static final String VALOR_IVA = "valorIva";
	public static final String ID_TIPO_DOC_AFILIADO_ITEM = "idTipoDocAfiliadoItem";
	public static final String ID_CUENTA_MEDICA_DETALLE = "idCuentaMedicaDetalle";
	public static final String AUTORIZACION_REGISTRADA = "autorizacionRegistrada";
	public static final String CONTRATO_AFIL = "contratoAfil";
	public static final String ORDEN = "orden";
	public static final String DESC_SERVICIO_RIPS = "descServicioRips";
	public static final String CANT_SERVICIO = "cantServicio";
	public static final String ITEM = "item";
	public static final String CM_DETALLES_DIAGNOSTICOS_LIST = "cmDetallesDiagnosticosList";
	public static final String FEC_PRESTACION = "fecPrestacion";
	public static final String NO_PAGO_GLOSA = "noPagoGlosa";
	public static final String CM_DETALLES_GLOSAS_LIST = "cmDetallesGlosasList";
	public static final String COD_FINALIDAD = "codFinalidad";
	public static final String VALOR_COBRADO_IPS = "valorCobradoIps";
	public static final String COD_TIPO_DOC_AFILIADO_ITEM = "codTipoDocAfiliadoItem";
	public static final String ID_CUENTA_MEDICA = "idCuentaMedica";
	public static final String ID_AUTORIZACION = "idAutorizacion";
	public static final String COD_SERVICIO2 = "codServicio2";
	public static final String CREFI = "crefi";
	public static final String NUM_RADICA = "numRadica";
	public static final String VALOR_GRAVABLE = "valorGravable";
	public static final String ID_AFILIADO = "idAfiliado";
	public static final String ID_CONCEPTO_CONTABLE = "idConceptoContable";
	public static final String USUARIO = "usuario";
	public static final String ID_SERVICIO = "idServicio";
	public static final String COD_GRUPO = "codGrupo";
	public static final String ID_FINALIDAD = "idFinalidad";
	public static final String ARCHIVO_RIPS = "archivoRips";
	public static final String COD_SERVICIO = "codServicio";
	public static final String VALOR_COPAGO_SISTEMA = "valorCopagoSistema";
	public static final String PAGO_GLOSAS = "pagoGlosas";

}

