package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(RexConciliacionesRecobros.class)
public abstract class RexConciliacionesRecobros_ {

	public static volatile SingularAttribute<RexConciliacionesRecobros, String> representanteIps;
	public static volatile SingularAttribute<RexConciliacionesRecobros, String> nitIps;
	public static volatile SingularAttribute<RexConciliacionesRecobros, String> representanteEps;
	public static volatile SingularAttribute<RexConciliacionesRecobros, String> municipioConciliacion;
	public static volatile SingularAttribute<RexConciliacionesRecobros, Integer> idIps;
	public static volatile SingularAttribute<RexConciliacionesRecobros, Integer> idConciliacionRecobro;
	public static volatile SingularAttribute<RexConciliacionesRecobros, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<RexConciliacionesRecobros, MaMunicipios> idMunicipio;
	public static volatile SingularAttribute<RexConciliacionesRecobros, String> nomUsuario;
	public static volatile SingularAttribute<RexConciliacionesRecobros, Date> fecReunion;
	public static volatile SingularAttribute<RexConciliacionesRecobros, Long> numConciliacion;
	public static volatile SingularAttribute<RexConciliacionesRecobros, String> razonSocial;
	public static volatile SingularAttribute<RexConciliacionesRecobros, Date> fecCorte;
	public static volatile ListAttribute<RexConciliacionesRecobros, RexConciliacionesRecobrosDetalles> rexConciliacionesRecobrosDetallesList;
	public static volatile SingularAttribute<RexConciliacionesRecobros, Date> horReunion;
	public static volatile SingularAttribute<RexConciliacionesRecobros, Date> fecProceso;
	public static volatile SingularAttribute<RexConciliacionesRecobros, String> tipoRecobro;
	public static volatile SingularAttribute<RexConciliacionesRecobros, String> observacion;

	public static final String REPRESENTANTE_IPS = "representanteIps";
	public static final String NIT_IPS = "nitIps";
	public static final String REPRESENTANTE_EPS = "representanteEps";
	public static final String MUNICIPIO_CONCILIACION = "municipioConciliacion";
	public static final String ID_IPS = "idIps";
	public static final String ID_CONCILIACION_RECOBRO = "idConciliacionRecobro";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String ID_MUNICIPIO = "idMunicipio";
	public static final String NOM_USUARIO = "nomUsuario";
	public static final String FEC_REUNION = "fecReunion";
	public static final String NUM_CONCILIACION = "numConciliacion";
	public static final String RAZON_SOCIAL = "razonSocial";
	public static final String FEC_CORTE = "fecCorte";
	public static final String REX_CONCILIACIONES_RECOBROS_DETALLES_LIST = "rexConciliacionesRecobrosDetallesList";
	public static final String HOR_REUNION = "horReunion";
	public static final String FEC_PROCESO = "fecProceso";
	public static final String TIPO_RECOBRO = "tipoRecobro";
	public static final String OBSERVACION = "observacion";

}

