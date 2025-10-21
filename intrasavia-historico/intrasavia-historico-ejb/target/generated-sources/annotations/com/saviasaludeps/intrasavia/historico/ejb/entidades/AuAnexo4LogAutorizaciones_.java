package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AuAnexo4LogAutorizaciones.class)
public abstract class AuAnexo4LogAutorizaciones_ {

	public static volatile SingularAttribute<AuAnexo4LogAutorizaciones, Integer> idGrupoServicio;
	public static volatile SingularAttribute<AuAnexo4LogAutorizaciones, String> numAutorizacion;
	public static volatile SingularAttribute<AuAnexo4LogAutorizaciones, AuAnexo4> idAnexo4;
	public static volatile SingularAttribute<AuAnexo4LogAutorizaciones, String> causaLog;
	public static volatile SingularAttribute<AuAnexo4LogAutorizaciones, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<AuAnexo4LogAutorizaciones, String> estadoLog;
	public static volatile SingularAttribute<AuAnexo4LogAutorizaciones, String> nomUsuario;
	public static volatile SingularAttribute<AuAnexo4LogAutorizaciones, String> codGrupo;
	public static volatile SingularAttribute<AuAnexo4LogAutorizaciones, MaServicios> idServicio;
	public static volatile SingularAttribute<AuAnexo4LogAutorizaciones, Integer> idAnexo4LogAutorizacion;
	public static volatile SingularAttribute<AuAnexo4LogAutorizaciones, Date> fecModificacion;
	public static volatile SingularAttribute<AuAnexo4LogAutorizaciones, String> codServicio;

	public static final String ID_GRUPO_SERVICIO = "idGrupoServicio";
	public static final String NUM_AUTORIZACION = "numAutorizacion";
	public static final String ID_ANEXO4 = "idAnexo4";
	public static final String CAUSA_LOG = "causaLog";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String ESTADO_LOG = "estadoLog";
	public static final String NOM_USUARIO = "nomUsuario";
	public static final String COD_GRUPO = "codGrupo";
	public static final String ID_SERVICIO = "idServicio";
	public static final String ID_ANEXO4_LOG_AUTORIZACION = "idAnexo4LogAutorizacion";
	public static final String FEC_MODIFICACION = "fecModificacion";
	public static final String COD_SERVICIO = "codServicio";

}

