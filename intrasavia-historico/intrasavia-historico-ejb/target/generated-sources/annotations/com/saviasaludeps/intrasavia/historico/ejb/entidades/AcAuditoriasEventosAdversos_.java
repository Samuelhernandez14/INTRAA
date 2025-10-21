package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AcAuditoriasEventosAdversos.class)
public abstract class AcAuditoriasEventosAdversos_ {

	public static volatile SingularAttribute<AcAuditoriasEventosAdversos, AcAuditorias> idAuditoria;
	public static volatile SingularAttribute<AcAuditoriasEventosAdversos, String> usuarioSistema;
	public static volatile SingularAttribute<AcAuditoriasEventosAdversos, String> accionAdministrativa;
	public static volatile SingularAttribute<AcAuditoriasEventosAdversos, Date> fecRespuestaIps;
	public static volatile SingularAttribute<AcAuditoriasEventosAdversos, Integer> idEventoAdverso;
	public static volatile SingularAttribute<AcAuditoriasEventosAdversos, Date> fecEvento;
	public static volatile SingularAttribute<AcAuditoriasEventosAdversos, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<AcAuditoriasEventosAdversos, Long> numAuditoria;
	public static volatile SingularAttribute<AcAuditoriasEventosAdversos, String> infeccion;
	public static volatile SingularAttribute<AcAuditoriasEventosAdversos, String> eventoAdverso;
	public static volatile SingularAttribute<AcAuditoriasEventosAdversos, String> gravedad;
	public static volatile SingularAttribute<AcAuditoriasEventosAdversos, String> clasificacionEvento;
	public static volatile SingularAttribute<AcAuditoriasEventosAdversos, Date> fecProceso;
	public static volatile SingularAttribute<AcAuditoriasEventosAdversos, String> respuestaIps;

	public static final String ID_AUDITORIA = "idAuditoria";
	public static final String USUARIO_SISTEMA = "usuarioSistema";
	public static final String ACCION_ADMINISTRATIVA = "accionAdministrativa";
	public static final String FEC_RESPUESTA_IPS = "fecRespuestaIps";
	public static final String ID_EVENTO_ADVERSO = "idEventoAdverso";
	public static final String FEC_EVENTO = "fecEvento";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String NUM_AUDITORIA = "numAuditoria";
	public static final String INFECCION = "infeccion";
	public static final String EVENTO_ADVERSO = "eventoAdverso";
	public static final String GRAVEDAD = "gravedad";
	public static final String CLASIFICACION_EVENTO = "clasificacionEvento";
	public static final String FEC_PROCESO = "fecProceso";
	public static final String RESPUESTA_IPS = "respuestaIps";

}

