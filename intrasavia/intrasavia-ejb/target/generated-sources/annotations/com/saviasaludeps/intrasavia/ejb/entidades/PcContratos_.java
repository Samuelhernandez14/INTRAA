package com.saviasaludeps.intrasavia.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PcContratos.class)
public abstract class PcContratos_ {

	public static volatile SingularAttribute<PcContratos, String> descripcion;
	public static volatile SingularAttribute<PcContratos, Integer> estado;
	public static volatile ListAttribute<PcContratos, PcContratoPagos> pcContratoPagosList;
	public static volatile SingularAttribute<PcContratos, String> numero;
	public static volatile SingularAttribute<PcContratos, String> objeto;
	public static volatile SingularAttribute<PcContratos, IntProveedores> intProveedoresId;
	public static volatile ListAttribute<PcContratos, PcContratoObligaciones> pcContratoObligacionesList;
	public static volatile SingularAttribute<PcContratos, String> terminalModifica;
	public static volatile SingularAttribute<PcContratos, String> usuarioCrea;
	public static volatile ListAttribute<PcContratos, Proyectos> proyectosList;
	public static volatile SingularAttribute<PcContratos, Date> fechaInicio;
	public static volatile SingularAttribute<PcContratos, String> terminalCrea;
	public static volatile SingularAttribute<PcContratos, BigDecimal> valorTotal;
	public static volatile SingularAttribute<PcContratos, String> tipoContrato;
	public static volatile SingularAttribute<PcContratos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<PcContratos, Integer> id;
	public static volatile ListAttribute<PcContratos, PcContratoSupervisores> pcContratoSupervisoresList;
	public static volatile SingularAttribute<PcContratos, GnEmpresas> gnEmpresasId;
	public static volatile ListAttribute<PcContratos, GpProyectos> gpProyectosList;
	public static volatile SingularAttribute<PcContratos, Date> fechaFin;
	public static volatile SingularAttribute<PcContratos, IntPersonas> intPersonasId;
	public static volatile ListAttribute<PcContratos, PcContratoAdjuntos> pcContratoAdjuntosList;
	public static volatile ListAttribute<PcContratos, PcContratoHistoricos> pcContratoHistoricosList;
	public static volatile ListAttribute<PcContratos, PcContratoSupervisiones> pcContratoSupervisionesList;
	public static volatile SingularAttribute<PcContratos, Date> fechaHoraModifica;
	public static volatile SingularAttribute<PcContratos, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String ESTADO = "estado";
	public static final String PC_CONTRATO_PAGOS_LIST = "pcContratoPagosList";
	public static final String NUMERO = "numero";
	public static final String OBJETO = "objeto";
	public static final String INT_PROVEEDORES_ID = "intProveedoresId";
	public static final String PC_CONTRATO_OBLIGACIONES_LIST = "pcContratoObligacionesList";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PROYECTOS_LIST = "proyectosList";
	public static final String FECHA_INICIO = "fechaInicio";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String VALOR_TOTAL = "valorTotal";
	public static final String TIPO_CONTRATO = "tipoContrato";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String PC_CONTRATO_SUPERVISORES_LIST = "pcContratoSupervisoresList";
	public static final String GN_EMPRESAS_ID = "gnEmpresasId";
	public static final String GP_PROYECTOS_LIST = "gpProyectosList";
	public static final String FECHA_FIN = "fechaFin";
	public static final String INT_PERSONAS_ID = "intPersonasId";
	public static final String PC_CONTRATO_ADJUNTOS_LIST = "pcContratoAdjuntosList";
	public static final String PC_CONTRATO_HISTORICOS_LIST = "pcContratoHistoricosList";
	public static final String PC_CONTRATO_SUPERVISIONES_LIST = "pcContratoSupervisionesList";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

