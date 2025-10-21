package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MsTikets.class)
public abstract class MsTikets_ {

	public static volatile SingularAttribute<MsTikets, GnUsuarios> gnUsuariosIdAsignado;
	public static volatile SingularAttribute<MsTikets, Integer> maeGrupoId;
	public static volatile SingularAttribute<MsTikets, String> maePrioridadCodigo;
	public static volatile SingularAttribute<MsTikets, MsCategorias> msCategoriasId;
	public static volatile SingularAttribute<MsTikets, MsServicios> msServiciosId;
	public static volatile SingularAttribute<MsTikets, String> maeTipoTiketValor;
	public static volatile SingularAttribute<MsTikets, Integer> maeSubGrupoId;
	public static volatile SingularAttribute<MsTikets, String> maePrioridadValor;
	public static volatile SingularAttribute<MsTikets, String> terminalModifica;
	public static volatile SingularAttribute<MsTikets, String> usuarioCrea;
	public static volatile ListAttribute<MsTikets, MsTiketCumplimientos> msTiketCumplimientosList;
	public static volatile SingularAttribute<MsTikets, String> terminalCrea;
	public static volatile ListAttribute<MsTikets, MsHistoricos> msHistoricosList;
	public static volatile SingularAttribute<MsTikets, Date> fechaHoraCrea;
	public static volatile SingularAttribute<MsTikets, Integer> id;
	public static volatile SingularAttribute<MsTikets, String> maeGrupoCodigo;
	public static volatile SingularAttribute<MsTikets, Integer> maePrioridadId;
	public static volatile SingularAttribute<MsTikets, MsSolicitudes> msSolicitudesId;
	public static volatile SingularAttribute<MsTikets, GnUsuarios> gnUsuariosIdResponsable;
	public static volatile SingularAttribute<MsTikets, String> maeSubGrupoCodigo;
	public static volatile SingularAttribute<MsTikets, Integer> maeTipoTiketId;
	public static volatile SingularAttribute<MsTikets, String> maeSubGrupoValor;
	public static volatile SingularAttribute<MsTikets, String> maeGrupoValor;
	public static volatile SingularAttribute<MsTikets, Date> fechaHoraModifica;
	public static volatile SingularAttribute<MsTikets, String> maeTipoTiketCodigo;
	public static volatile ListAttribute<MsTikets, MsGestiones> msGestionesList;
	public static volatile ListAttribute<MsTikets, MsAdjuntos> msAdjuntosList;
	public static volatile SingularAttribute<MsTikets, String> usuarioModifica;

	public static final String GN_USUARIOS_ID_ASIGNADO = "gnUsuariosIdAsignado";
	public static final String MAE_GRUPO_ID = "maeGrupoId";
	public static final String MAE_PRIORIDAD_CODIGO = "maePrioridadCodigo";
	public static final String MS_CATEGORIAS_ID = "msCategoriasId";
	public static final String MS_SERVICIOS_ID = "msServiciosId";
	public static final String MAE_TIPO_TIKET_VALOR = "maeTipoTiketValor";
	public static final String MAE_SUB_GRUPO_ID = "maeSubGrupoId";
	public static final String MAE_PRIORIDAD_VALOR = "maePrioridadValor";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String MS_TIKET_CUMPLIMIENTOS_LIST = "msTiketCumplimientosList";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String MS_HISTORICOS_LIST = "msHistoricosList";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String MAE_GRUPO_CODIGO = "maeGrupoCodigo";
	public static final String MAE_PRIORIDAD_ID = "maePrioridadId";
	public static final String MS_SOLICITUDES_ID = "msSolicitudesId";
	public static final String GN_USUARIOS_ID_RESPONSABLE = "gnUsuariosIdResponsable";
	public static final String MAE_SUB_GRUPO_CODIGO = "maeSubGrupoCodigo";
	public static final String MAE_TIPO_TIKET_ID = "maeTipoTiketId";
	public static final String MAE_SUB_GRUPO_VALOR = "maeSubGrupoValor";
	public static final String MAE_GRUPO_VALOR = "maeGrupoValor";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String MAE_TIPO_TIKET_CODIGO = "maeTipoTiketCodigo";
	public static final String MS_GESTIONES_LIST = "msGestionesList";
	public static final String MS_ADJUNTOS_LIST = "msAdjuntosList";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

