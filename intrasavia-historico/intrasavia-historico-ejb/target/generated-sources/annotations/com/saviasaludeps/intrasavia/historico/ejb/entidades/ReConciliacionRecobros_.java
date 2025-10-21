package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ReConciliacionRecobros.class)
public abstract class ReConciliacionRecobros_ {

	public static volatile SingularAttribute<ReConciliacionRecobros, String> representanteIps;
	public static volatile SingularAttribute<ReConciliacionRecobros, String> nitIps;
	public static volatile SingularAttribute<ReConciliacionRecobros, String> representanteEps;
	public static volatile SingularAttribute<ReConciliacionRecobros, String> municipioConciliacion;
	public static volatile SingularAttribute<ReConciliacionRecobros, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<ReConciliacionRecobros, String> nomUsuario;
	public static volatile SingularAttribute<ReConciliacionRecobros, Date> fecReunion;
	public static volatile SingularAttribute<ReConciliacionRecobros, Long> numConciliacion;
	public static volatile SingularAttribute<ReConciliacionRecobros, String> razonSocial;
	public static volatile SingularAttribute<ReConciliacionRecobros, Date> fecCorte;
	public static volatile ListAttribute<ReConciliacionRecobros, ReConciliacionRecobrosDetalles> reConciliacionRecobrosDetallesList;
	public static volatile SingularAttribute<ReConciliacionRecobros, Date> horReunion;
	public static volatile SingularAttribute<ReConciliacionRecobros, Date> fecProceso;
	public static volatile SingularAttribute<ReConciliacionRecobros, Integer> idReConciliacionRecobros;
	public static volatile SingularAttribute<ReConciliacionRecobros, String> tipoRecobro;
	public static volatile SingularAttribute<ReConciliacionRecobros, String> observacion;

	public static final String REPRESENTANTE_IPS = "representanteIps";
	public static final String NIT_IPS = "nitIps";
	public static final String REPRESENTANTE_EPS = "representanteEps";
	public static final String MUNICIPIO_CONCILIACION = "municipioConciliacion";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String NOM_USUARIO = "nomUsuario";
	public static final String FEC_REUNION = "fecReunion";
	public static final String NUM_CONCILIACION = "numConciliacion";
	public static final String RAZON_SOCIAL = "razonSocial";
	public static final String FEC_CORTE = "fecCorte";
	public static final String RE_CONCILIACION_RECOBROS_DETALLES_LIST = "reConciliacionRecobrosDetallesList";
	public static final String HOR_REUNION = "horReunion";
	public static final String FEC_PROCESO = "fecProceso";
	public static final String ID_RE_CONCILIACION_RECOBROS = "idReConciliacionRecobros";
	public static final String TIPO_RECOBRO = "tipoRecobro";
	public static final String OBSERVACION = "observacion";

}

