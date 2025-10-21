package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(TuMaTiposSeguimientoTutelas.class)
public abstract class TuMaTiposSeguimientoTutelas_ {

	public static volatile SingularAttribute<TuMaTiposSeguimientoTutelas, Integer> idMaTipoSeguimientoTutela;
	public static volatile SingularAttribute<TuMaTiposSeguimientoTutelas, String> terminalModifica;
	public static volatile SingularAttribute<TuMaTiposSeguimientoTutelas, String> usuarioCrea;
	public static volatile SingularAttribute<TuMaTiposSeguimientoTutelas, Integer> idProcesoAsociado;
	public static volatile SingularAttribute<TuMaTiposSeguimientoTutelas, String> terminalCrea;
	public static volatile SingularAttribute<TuMaTiposSeguimientoTutelas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<TuMaTiposSeguimientoTutelas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<TuMaTiposSeguimientoTutelas, Integer> id;
	public static volatile SingularAttribute<TuMaTiposSeguimientoTutelas, Boolean> requiereEnvioNotificacion;
	public static volatile SingularAttribute<TuMaTiposSeguimientoTutelas, String> nombre;
	public static volatile SingularAttribute<TuMaTiposSeguimientoTutelas, String> usuarioModifica;
	public static volatile SingularAttribute<TuMaTiposSeguimientoTutelas, Boolean> activo;

	public static final String ID_MA_TIPO_SEGUIMIENTO_TUTELA = "idMaTipoSeguimientoTutela";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String ID_PROCESO_ASOCIADO = "idProcesoAsociado";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String REQUIERE_ENVIO_NOTIFICACION = "requiereEnvioNotificacion";
	public static final String NOMBRE = "nombre";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";

}

