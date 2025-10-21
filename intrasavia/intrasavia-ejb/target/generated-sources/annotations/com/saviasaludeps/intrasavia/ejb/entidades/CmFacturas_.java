package com.saviasaludeps.intrasavia.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmFacturas.class)
public abstract class CmFacturas_ {

	public static volatile SingularAttribute<CmFacturas, BigDecimal> valorInicialGlosa;
	public static volatile SingularAttribute<CmFacturas, Boolean> multiusuario;
	public static volatile ListAttribute<CmFacturas, CmDetalles> cmDetallesList;
	public static volatile SingularAttribute<CmFacturas, String> estadoFactura;
	public static volatile SingularAttribute<CmFacturas, Empresas> empresasId;
	public static volatile SingularAttribute<CmFacturas, Date> fechaRadicacion;
	public static volatile SingularAttribute<CmFacturas, String> historialProceso;
	public static volatile SingularAttribute<CmFacturas, BigDecimal> valorFactura;
	public static volatile SingularAttribute<CmFacturas, String> terminalModifica;
	public static volatile SingularAttribute<CmFacturas, String> usuarioCrea;
	public static volatile SingularAttribute<CmFacturas, CntPrestadores> cntPrestadoresId;
	public static volatile SingularAttribute<CmFacturas, String> terminalCrea;
	public static volatile SingularAttribute<CmFacturas, String> nit;
	public static volatile SingularAttribute<CmFacturas, String> tipoContrato;
	public static volatile SingularAttribute<CmFacturas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<CmFacturas, String> numeroFacturado;
	public static volatile SingularAttribute<CmFacturas, Integer> id;
	public static volatile SingularAttribute<CmFacturas, Integer> tipoAuditoria;
	public static volatile SingularAttribute<CmFacturas, String> regimen;
	public static volatile SingularAttribute<CmFacturas, Date> fechaMarcacion;
	public static volatile SingularAttribute<CmFacturas, Date> fechaVencimiento;
	public static volatile SingularAttribute<CmFacturas, Date> fechaPrestacion;
	public static volatile SingularAttribute<CmFacturas, String> ips;
	public static volatile SingularAttribute<CmFacturas, BigDecimal> valorPendienteActual;
	public static volatile SingularAttribute<CmFacturas, Integer> marcacion;
	public static volatile ListAttribute<CmFacturas, CmGlosaRespuestas> cmGlosaRespuestasList;
	public static volatile SingularAttribute<CmFacturas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<CmFacturas, Integer> numeroRadicado;
	public static volatile SingularAttribute<CmFacturas, String> usuarioGestiona;
	public static volatile SingularAttribute<CmFacturas, String> usuarioModifica;

	public static final String VALOR_INICIAL_GLOSA = "valorInicialGlosa";
	public static final String MULTIUSUARIO = "multiusuario";
	public static final String CM_DETALLES_LIST = "cmDetallesList";
	public static final String ESTADO_FACTURA = "estadoFactura";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String FECHA_RADICACION = "fechaRadicacion";
	public static final String HISTORIAL_PROCESO = "historialProceso";
	public static final String VALOR_FACTURA = "valorFactura";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String CNT_PRESTADORES_ID = "cntPrestadoresId";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String NIT = "nit";
	public static final String TIPO_CONTRATO = "tipoContrato";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String NUMERO_FACTURADO = "numeroFacturado";
	public static final String ID = "id";
	public static final String TIPO_AUDITORIA = "tipoAuditoria";
	public static final String REGIMEN = "regimen";
	public static final String FECHA_MARCACION = "fechaMarcacion";
	public static final String FECHA_VENCIMIENTO = "fechaVencimiento";
	public static final String FECHA_PRESTACION = "fechaPrestacion";
	public static final String IPS = "ips";
	public static final String VALOR_PENDIENTE_ACTUAL = "valorPendienteActual";
	public static final String MARCACION = "marcacion";
	public static final String CM_GLOSA_RESPUESTAS_LIST = "cmGlosaRespuestasList";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String NUMERO_RADICADO = "numeroRadicado";
	public static final String USUARIO_GESTIONA = "usuarioGestiona";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

