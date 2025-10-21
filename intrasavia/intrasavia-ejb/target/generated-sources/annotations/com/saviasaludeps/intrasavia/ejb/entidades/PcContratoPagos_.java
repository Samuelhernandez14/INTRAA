package com.saviasaludeps.intrasavia.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PcContratoPagos.class)
public abstract class PcContratoPagos_ {

	public static volatile SingularAttribute<PcContratoPagos, String> descripcion;
	public static volatile SingularAttribute<PcContratoPagos, Date> fechaPagado;
	public static volatile SingularAttribute<PcContratoPagos, BigDecimal> valorAcordado;
	public static volatile SingularAttribute<PcContratoPagos, Date> fechaAcordada;
	public static volatile SingularAttribute<PcContratoPagos, BigDecimal> valorPagado;
	public static volatile SingularAttribute<PcContratoPagos, String> condicion;
	public static volatile SingularAttribute<PcContratoPagos, String> terminalModifica;
	public static volatile SingularAttribute<PcContratoPagos, String> usuarioCrea;
	public static volatile SingularAttribute<PcContratoPagos, PcContratos> pcContratosId;
	public static volatile SingularAttribute<PcContratoPagos, String> terminalCrea;
	public static volatile SingularAttribute<PcContratoPagos, String> adjunto;
	public static volatile SingularAttribute<PcContratoPagos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<PcContratoPagos, Date> fechaHoraModifica;
	public static volatile SingularAttribute<PcContratoPagos, Integer> id;
	public static volatile SingularAttribute<PcContratoPagos, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String FECHA_PAGADO = "fechaPagado";
	public static final String VALOR_ACORDADO = "valorAcordado";
	public static final String FECHA_ACORDADA = "fechaAcordada";
	public static final String VALOR_PAGADO = "valorPagado";
	public static final String CONDICION = "condicion";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PC_CONTRATOS_ID = "pcContratosId";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String ADJUNTO = "adjunto";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

