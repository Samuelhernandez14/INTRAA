package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MsSolicitudes.class)
public abstract class MsSolicitudes_ {

	public static volatile SingularAttribute<MsSolicitudes, String> descripcion;
	public static volatile SingularAttribute<MsSolicitudes, MsCategorias> msCategoriasId;
	public static volatile SingularAttribute<MsSolicitudes, GnUsuarios> gnUsuariosIdResponsable;
	public static volatile SingularAttribute<MsSolicitudes, MsServicios> msServiciosId;
	public static volatile SingularAttribute<MsSolicitudes, String> nombre;
	public static volatile SingularAttribute<MsSolicitudes, String> maeEstadoValor;
	public static volatile SingularAttribute<MsSolicitudes, String> terminalModifica;
	public static volatile SingularAttribute<MsSolicitudes, String> usuarioCrea;
	public static volatile SingularAttribute<MsSolicitudes, String> maeEstadoCodigo;
	public static volatile SingularAttribute<MsSolicitudes, String> terminalCrea;
	public static volatile ListAttribute<MsSolicitudes, MsHistoricos> msHistoricosList;
	public static volatile SingularAttribute<MsSolicitudes, Date> fechaHoraCrea;
	public static volatile SingularAttribute<MsSolicitudes, Date> fechaHoraModifica;
	public static volatile ListAttribute<MsSolicitudes, MsTikets> msTiketsList;
	public static volatile SingularAttribute<MsSolicitudes, Integer> id;
	public static volatile SingularAttribute<MsSolicitudes, Integer> maeEstadoId;
	public static volatile SingularAttribute<MsSolicitudes, String> correoElectronico;
	public static volatile ListAttribute<MsSolicitudes, MsGestiones> msGestionesList;
	public static volatile ListAttribute<MsSolicitudes, MsAdjuntos> msAdjuntosList;
	public static volatile SingularAttribute<MsSolicitudes, String> usuarioModifica;
	public static volatile SingularAttribute<MsSolicitudes, IntPersonas> intPersonasIdSolicita;

	public static final String DESCRIPCION = "descripcion";
	public static final String MS_CATEGORIAS_ID = "msCategoriasId";
	public static final String GN_USUARIOS_ID_RESPONSABLE = "gnUsuariosIdResponsable";
	public static final String MS_SERVICIOS_ID = "msServiciosId";
	public static final String NOMBRE = "nombre";
	public static final String MAE_ESTADO_VALOR = "maeEstadoValor";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String MAE_ESTADO_CODIGO = "maeEstadoCodigo";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String MS_HISTORICOS_LIST = "msHistoricosList";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String MS_TIKETS_LIST = "msTiketsList";
	public static final String ID = "id";
	public static final String MAE_ESTADO_ID = "maeEstadoId";
	public static final String CORREO_ELECTRONICO = "correoElectronico";
	public static final String MS_GESTIONES_LIST = "msGestionesList";
	public static final String MS_ADJUNTOS_LIST = "msAdjuntosList";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String INT_PERSONAS_ID_SOLICITA = "intPersonasIdSolicita";

}

