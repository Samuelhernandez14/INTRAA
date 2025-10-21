package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigInteger;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AcAuditoriasCambiosUbicaciones.class)
public abstract class AcAuditoriasCambiosUbicaciones_ {

	public static volatile SingularAttribute<AcAuditoriasCambiosUbicaciones, Date> fecCambioUbicacion;
	public static volatile SingularAttribute<AcAuditoriasCambiosUbicaciones, AcAuditorias> idAuditoria;
	public static volatile SingularAttribute<AcAuditoriasCambiosUbicaciones, String> ubicacionAnterior;
	public static volatile SingularAttribute<AcAuditoriasCambiosUbicaciones, String> camaAnterior;
	public static volatile SingularAttribute<AcAuditoriasCambiosUbicaciones, Date> fecProcesoUbicacion;
	public static volatile SingularAttribute<AcAuditoriasCambiosUbicaciones, Integer> idCambioUbicacion;
	public static volatile SingularAttribute<AcAuditoriasCambiosUbicaciones, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<AcAuditoriasCambiosUbicaciones, Long> numAuditoria;
	public static volatile SingularAttribute<AcAuditoriasCambiosUbicaciones, BigInteger> consecutivoCambioUbicacion;
	public static volatile SingularAttribute<AcAuditoriasCambiosUbicaciones, String> ubicacionNueva;
	public static volatile SingularAttribute<AcAuditoriasCambiosUbicaciones, String> camaNueva;
	public static volatile SingularAttribute<AcAuditoriasCambiosUbicaciones, String> usuarioRealizaCambioUbicacion;

	public static final String FEC_CAMBIO_UBICACION = "fecCambioUbicacion";
	public static final String ID_AUDITORIA = "idAuditoria";
	public static final String UBICACION_ANTERIOR = "ubicacionAnterior";
	public static final String CAMA_ANTERIOR = "camaAnterior";
	public static final String FEC_PROCESO_UBICACION = "fecProcesoUbicacion";
	public static final String ID_CAMBIO_UBICACION = "idCambioUbicacion";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String NUM_AUDITORIA = "numAuditoria";
	public static final String CONSECUTIVO_CAMBIO_UBICACION = "consecutivoCambioUbicacion";
	public static final String UBICACION_NUEVA = "ubicacionNueva";
	public static final String CAMA_NUEVA = "camaNueva";
	public static final String USUARIO_REALIZA_CAMBIO_UBICACION = "usuarioRealizaCambioUbicacion";

}

