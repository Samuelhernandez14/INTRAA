package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MsTiketCumplimientos.class)
public abstract class MsTiketCumplimientos_ {

	public static volatile SingularAttribute<MsTiketCumplimientos, Integer> maeGrupoId;
	public static volatile SingularAttribute<MsTiketCumplimientos, String> maePrioridadCodigo;
	public static volatile SingularAttribute<MsTiketCumplimientos, String> maeSubGrupoCodigo;
	public static volatile SingularAttribute<MsTiketCumplimientos, Boolean> sustituido;
	public static volatile SingularAttribute<MsTiketCumplimientos, Date> fechaHoraInicio;
	public static volatile SingularAttribute<MsTiketCumplimientos, String> maeSubGrupoValor;
	public static volatile SingularAttribute<MsTiketCumplimientos, String> maeGrupoValor;
	public static volatile SingularAttribute<MsTiketCumplimientos, Integer> maeSubGrupoId;
	public static volatile SingularAttribute<MsTiketCumplimientos, String> maePrioridadValor;
	public static volatile SingularAttribute<MsTiketCumplimientos, String> usuarioCrea;
	public static volatile SingularAttribute<MsTiketCumplimientos, String> terminalCrea;
	public static volatile SingularAttribute<MsTiketCumplimientos, MsAnss> msAnssId;
	public static volatile SingularAttribute<MsTiketCumplimientos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<MsTiketCumplimientos, Integer> id;
	public static volatile SingularAttribute<MsTiketCumplimientos, String> maeGrupoCodigo;
	public static volatile SingularAttribute<MsTiketCumplimientos, Date> fechaHoraFinReal;
	public static volatile SingularAttribute<MsTiketCumplimientos, Date> fechaHoraFin;
	public static volatile SingularAttribute<MsTiketCumplimientos, Integer> maePrioridadId;
	public static volatile SingularAttribute<MsTiketCumplimientos, MsTikets> msTiketsId;

	public static final String MAE_GRUPO_ID = "maeGrupoId";
	public static final String MAE_PRIORIDAD_CODIGO = "maePrioridadCodigo";
	public static final String MAE_SUB_GRUPO_CODIGO = "maeSubGrupoCodigo";
	public static final String SUSTITUIDO = "sustituido";
	public static final String FECHA_HORA_INICIO = "fechaHoraInicio";
	public static final String MAE_SUB_GRUPO_VALOR = "maeSubGrupoValor";
	public static final String MAE_GRUPO_VALOR = "maeGrupoValor";
	public static final String MAE_SUB_GRUPO_ID = "maeSubGrupoId";
	public static final String MAE_PRIORIDAD_VALOR = "maePrioridadValor";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String MS_ANSS_ID = "msAnssId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String MAE_GRUPO_CODIGO = "maeGrupoCodigo";
	public static final String FECHA_HORA_FIN_REAL = "fechaHoraFinReal";
	public static final String FECHA_HORA_FIN = "fechaHoraFin";
	public static final String MAE_PRIORIDAD_ID = "maePrioridadId";
	public static final String MS_TIKETS_ID = "msTiketsId";

}

