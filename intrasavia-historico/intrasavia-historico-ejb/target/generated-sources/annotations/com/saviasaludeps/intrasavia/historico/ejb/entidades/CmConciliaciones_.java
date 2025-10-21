package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmConciliaciones.class)
public abstract class CmConciliaciones_ {

	public static volatile SingularAttribute<CmConciliaciones, String> representanteIps;
	public static volatile SingularAttribute<CmConciliaciones, String> nomUsuarioConcilia;
	public static volatile SingularAttribute<CmConciliaciones, String> nitIps;
	public static volatile SingularAttribute<CmConciliaciones, String> nomSede;
	public static volatile SingularAttribute<CmConciliaciones, String> nomUsuarioAnula;
	public static volatile SingularAttribute<CmConciliaciones, String> representanteEps;
	public static volatile SingularAttribute<CmConciliaciones, String> municipioConciliacion;
	public static volatile SingularAttribute<CmConciliaciones, String> observacionConciliacion;
	public static volatile SingularAttribute<CmConciliaciones, CoIps> idIps;
	public static volatile SingularAttribute<CmConciliaciones, Date> fecFinVigencia;
	public static volatile SingularAttribute<CmConciliaciones, String> estConciliacion;
	public static volatile SingularAttribute<CmConciliaciones, Date> fecAnulacion;
	public static volatile SingularAttribute<CmConciliaciones, Long> numConciliacion;
	public static volatile ListAttribute<CmConciliaciones, CmConciliacionesDetalles> cmConciliacionesDetallesList;
	public static volatile SingularAttribute<CmConciliaciones, String> razonSocial;
	public static volatile SingularAttribute<CmConciliaciones, Date> fecCorte;
	public static volatile SingularAttribute<CmConciliaciones, String> motivoAnulacion;
	public static volatile SingularAttribute<CmConciliaciones, Date> fecInicioVigencia;
	public static volatile SingularAttribute<CmConciliaciones, Date> fecProceso;
	public static volatile SingularAttribute<CmConciliaciones, Integer> idCmConciliacion;
	public static volatile SingularAttribute<CmConciliaciones, String> obsAnulacion;

	public static final String REPRESENTANTE_IPS = "representanteIps";
	public static final String NOM_USUARIO_CONCILIA = "nomUsuarioConcilia";
	public static final String NIT_IPS = "nitIps";
	public static final String NOM_SEDE = "nomSede";
	public static final String NOM_USUARIO_ANULA = "nomUsuarioAnula";
	public static final String REPRESENTANTE_EPS = "representanteEps";
	public static final String MUNICIPIO_CONCILIACION = "municipioConciliacion";
	public static final String OBSERVACION_CONCILIACION = "observacionConciliacion";
	public static final String ID_IPS = "idIps";
	public static final String FEC_FIN_VIGENCIA = "fecFinVigencia";
	public static final String EST_CONCILIACION = "estConciliacion";
	public static final String FEC_ANULACION = "fecAnulacion";
	public static final String NUM_CONCILIACION = "numConciliacion";
	public static final String CM_CONCILIACIONES_DETALLES_LIST = "cmConciliacionesDetallesList";
	public static final String RAZON_SOCIAL = "razonSocial";
	public static final String FEC_CORTE = "fecCorte";
	public static final String MOTIVO_ANULACION = "motivoAnulacion";
	public static final String FEC_INICIO_VIGENCIA = "fecInicioVigencia";
	public static final String FEC_PROCESO = "fecProceso";
	public static final String ID_CM_CONCILIACION = "idCmConciliacion";
	public static final String OBS_ANULACION = "obsAnulacion";

}

