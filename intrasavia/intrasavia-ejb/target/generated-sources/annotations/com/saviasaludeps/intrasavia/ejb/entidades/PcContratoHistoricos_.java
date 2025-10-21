package com.saviasaludeps.intrasavia.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PcContratoHistoricos.class)
public abstract class PcContratoHistoricos_ {

	public static volatile ListAttribute<PcContratoHistoricos, PcContratoItems> pcContratoItemsList;
	public static volatile SingularAttribute<PcContratoHistoricos, Integer> maeTipoEspecificacion;
	public static volatile SingularAttribute<PcContratoHistoricos, BigDecimal> valor;
	public static volatile SingularAttribute<PcContratoHistoricos, String> encabezado;
	public static volatile SingularAttribute<PcContratoHistoricos, String> nombre;
	public static volatile SingularAttribute<PcContratoHistoricos, Date> fechaFin;
	public static volatile SingularAttribute<PcContratoHistoricos, String> terminalModifica;
	public static volatile SingularAttribute<PcContratoHistoricos, String> usuarioCrea;
	public static volatile SingularAttribute<PcContratoHistoricos, PcContratos> pcContratosId;
	public static volatile SingularAttribute<PcContratoHistoricos, Date> fechaInicio;
	public static volatile SingularAttribute<PcContratoHistoricos, String> terminalCrea;
	public static volatile SingularAttribute<PcContratoHistoricos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<PcContratoHistoricos, Date> fechaHoraModifica;
	public static volatile SingularAttribute<PcContratoHistoricos, Integer> id;
	public static volatile SingularAttribute<PcContratoHistoricos, String> usuarioModifica;

	public static final String PC_CONTRATO_ITEMS_LIST = "pcContratoItemsList";
	public static final String MAE_TIPO_ESPECIFICACION = "maeTipoEspecificacion";
	public static final String VALOR = "valor";
	public static final String ENCABEZADO = "encabezado";
	public static final String NOMBRE = "nombre";
	public static final String FECHA_FIN = "fechaFin";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PC_CONTRATOS_ID = "pcContratosId";
	public static final String FECHA_INICIO = "fechaInicio";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

