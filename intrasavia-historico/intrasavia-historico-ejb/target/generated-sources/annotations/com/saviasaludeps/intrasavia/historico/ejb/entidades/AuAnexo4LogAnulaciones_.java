package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AuAnexo4LogAnulaciones.class)
public abstract class AuAnexo4LogAnulaciones_ {

	public static volatile SingularAttribute<AuAnexo4LogAnulaciones, Integer> idGrupoServicio;
	public static volatile SingularAttribute<AuAnexo4LogAnulaciones, String> numAutorizacion;
	public static volatile SingularAttribute<AuAnexo4LogAnulaciones, AuAnexo4> idAnexo4;
	public static volatile SingularAttribute<AuAnexo4LogAnulaciones, String> causaLog;
	public static volatile SingularAttribute<AuAnexo4LogAnulaciones, String> codGrupo;
	public static volatile SingularAttribute<AuAnexo4LogAnulaciones, MaServicios> idServicio;
	public static volatile SingularAttribute<AuAnexo4LogAnulaciones, Date> fecModificacion;
	public static volatile SingularAttribute<AuAnexo4LogAnulaciones, Integer> idAnexo4LogAnulacion;
	public static volatile SingularAttribute<AuAnexo4LogAnulaciones, String> codServicio;
	public static volatile SingularAttribute<AuAnexo4LogAnulaciones, String> observacion;

	public static final String ID_GRUPO_SERVICIO = "idGrupoServicio";
	public static final String NUM_AUTORIZACION = "numAutorizacion";
	public static final String ID_ANEXO4 = "idAnexo4";
	public static final String CAUSA_LOG = "causaLog";
	public static final String COD_GRUPO = "codGrupo";
	public static final String ID_SERVICIO = "idServicio";
	public static final String FEC_MODIFICACION = "fecModificacion";
	public static final String ID_ANEXO4_LOG_ANULACION = "idAnexo4LogAnulacion";
	public static final String COD_SERVICIO = "codServicio";
	public static final String OBSERVACION = "observacion";

}

