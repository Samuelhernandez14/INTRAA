package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MsAnss.class)
public abstract class MsAnss_ {

	public static volatile SingularAttribute<MsAnss, Integer> maeGrupoId;
	public static volatile SingularAttribute<MsAnss, String> maePrioridadCodigo;
	public static volatile SingularAttribute<MsAnss, String> maeTipoTiketValor;
	public static volatile SingularAttribute<MsAnss, Integer> maeSubGrupoId;
	public static volatile SingularAttribute<MsAnss, String> maePrioridadValor;
	public static volatile SingularAttribute<MsAnss, Integer> horas;
	public static volatile SingularAttribute<MsAnss, String> terminalModifica;
	public static volatile SingularAttribute<MsAnss, String> usuarioCrea;
	public static volatile SingularAttribute<MsAnss, String> terminalElimina;
	public static volatile ListAttribute<MsAnss, MsTiketCumplimientos> msTiketCumplimientosList;
	public static volatile SingularAttribute<MsAnss, String> terminalCrea;
	public static volatile SingularAttribute<MsAnss, Date> fechaHoraElimina;
	public static volatile SingularAttribute<MsAnss, Date> fechaHoraCrea;
	public static volatile SingularAttribute<MsAnss, Integer> id;
	public static volatile SingularAttribute<MsAnss, String> maeGrupoCodigo;
	public static volatile SingularAttribute<MsAnss, Integer> maePrioridadId;
	public static volatile SingularAttribute<MsAnss, String> maeSubGrupoCodigo;
	public static volatile SingularAttribute<MsAnss, Integer> maeTipoTiketId;
	public static volatile SingularAttribute<MsAnss, String> maeSubGrupoValor;
	public static volatile SingularAttribute<MsAnss, Integer> minutos;
	public static volatile SingularAttribute<MsAnss, String> maeGrupoValor;
	public static volatile SingularAttribute<MsAnss, String> usuarioElimina;
	public static volatile SingularAttribute<MsAnss, Date> fechaHoraModifica;
	public static volatile SingularAttribute<MsAnss, String> maeTipoTiketCodigo;
	public static volatile SingularAttribute<MsAnss, String> usuarioModifica;
	public static volatile SingularAttribute<MsAnss, Boolean> activo;

	public static final String MAE_GRUPO_ID = "maeGrupoId";
	public static final String MAE_PRIORIDAD_CODIGO = "maePrioridadCodigo";
	public static final String MAE_TIPO_TIKET_VALOR = "maeTipoTiketValor";
	public static final String MAE_SUB_GRUPO_ID = "maeSubGrupoId";
	public static final String MAE_PRIORIDAD_VALOR = "maePrioridadValor";
	public static final String HORAS = "horas";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_ELIMINA = "terminalElimina";
	public static final String MS_TIKET_CUMPLIMIENTOS_LIST = "msTiketCumplimientosList";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_ELIMINA = "fechaHoraElimina";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String MAE_GRUPO_CODIGO = "maeGrupoCodigo";
	public static final String MAE_PRIORIDAD_ID = "maePrioridadId";
	public static final String MAE_SUB_GRUPO_CODIGO = "maeSubGrupoCodigo";
	public static final String MAE_TIPO_TIKET_ID = "maeTipoTiketId";
	public static final String MAE_SUB_GRUPO_VALOR = "maeSubGrupoValor";
	public static final String MINUTOS = "minutos";
	public static final String MAE_GRUPO_VALOR = "maeGrupoValor";
	public static final String USUARIO_ELIMINA = "usuarioElimina";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String MAE_TIPO_TIKET_CODIGO = "maeTipoTiketCodigo";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";

}

