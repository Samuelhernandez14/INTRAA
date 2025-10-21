package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmInterfasesEncabezados.class)
public abstract class CmInterfasesEncabezados_ {

	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldNumeroDocumento;
	public static volatile SingularAttribute<CmInterfasesEncabezados, Date> fldFechaPago;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldCondicionPago;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldNumeroDocumentoOrigen;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldDireccion;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldPoblacion;
	public static volatile SingularAttribute<CmInterfasesEncabezados, Date> fldFechaContabilizacion;
	public static volatile SingularAttribute<CmInterfasesEncabezados, Date> fldFechaDocumento;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldMontoDocumentoDebito;
	public static volatile SingularAttribute<CmInterfasesEncabezados, Date> fecProceso;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldRutProveedo;
	public static volatile SingularAttribute<CmInterfasesEncabezados, Character> regimen;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldUsuarioEps;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldRazonSocial;
	public static volatile SingularAttribute<CmInterfasesEncabezados, BigInteger> idCarga;
	public static volatile SingularAttribute<CmInterfasesEncabezados, BigDecimal> fldMontoIva;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldNumeroContrato;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldTipoId;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldObservacion;
	public static volatile SingularAttribute<CmInterfasesEncabezados, BigDecimal> fldMontoTotal;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> idRegistroDocumento;
	public static volatile SingularAttribute<CmInterfasesEncabezados, Integer> idInterfaseEncabezado;
	public static volatile SingularAttribute<CmInterfasesEncabezados, Date> fecContableSap;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldRegion;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldCodigoTipoDocumentoOrigen;
	public static volatile SingularAttribute<CmInterfasesEncabezados, Character> idEstado;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldNumeroInternoDocumento;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> observacionSap;
	public static volatile SingularAttribute<CmInterfasesEncabezados, String> fldCodigoTipoDocumento;
	public static volatile SingularAttribute<CmInterfasesEncabezados, BigDecimal> fldMontoBase;

	public static final String FLD_NUMERO_DOCUMENTO = "fldNumeroDocumento";
	public static final String FLD_FECHA_PAGO = "fldFechaPago";
	public static final String FLD_CONDICION_PAGO = "fldCondicionPago";
	public static final String FLD_NUMERO_DOCUMENTO_ORIGEN = "fldNumeroDocumentoOrigen";
	public static final String FLD_DIRECCION = "fldDireccion";
	public static final String FLD_POBLACION = "fldPoblacion";
	public static final String FLD_FECHA_CONTABILIZACION = "fldFechaContabilizacion";
	public static final String FLD_FECHA_DOCUMENTO = "fldFechaDocumento";
	public static final String FLD_MONTO_DOCUMENTO_DEBITO = "fldMontoDocumentoDebito";
	public static final String FEC_PROCESO = "fecProceso";
	public static final String FLD_RUT_PROVEEDO = "fldRutProveedo";
	public static final String REGIMEN = "regimen";
	public static final String FLD_USUARIO_EPS = "fldUsuarioEps";
	public static final String FLD_RAZON_SOCIAL = "fldRazonSocial";
	public static final String ID_CARGA = "idCarga";
	public static final String FLD_MONTO_IVA = "fldMontoIva";
	public static final String FLD_NUMERO_CONTRATO = "fldNumeroContrato";
	public static final String FLD_TIPO_ID = "fldTipoId";
	public static final String FLD_OBSERVACION = "fldObservacion";
	public static final String FLD_MONTO_TOTAL = "fldMontoTotal";
	public static final String ID_REGISTRO_DOCUMENTO = "idRegistroDocumento";
	public static final String ID_INTERFASE_ENCABEZADO = "idInterfaseEncabezado";
	public static final String FEC_CONTABLE_SAP = "fecContableSap";
	public static final String FLD_REGION = "fldRegion";
	public static final String FLD_CODIGO_TIPO_DOCUMENTO_ORIGEN = "fldCodigoTipoDocumentoOrigen";
	public static final String ID_ESTADO = "idEstado";
	public static final String FLD_NUMERO_INTERNO_DOCUMENTO = "fldNumeroInternoDocumento";
	public static final String OBSERVACION_SAP = "observacionSap";
	public static final String FLD_CODIGO_TIPO_DOCUMENTO = "fldCodigoTipoDocumento";
	public static final String FLD_MONTO_BASE = "fldMontoBase";

}

