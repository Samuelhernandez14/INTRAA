package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AfAfiliadosPortabilidad.class)
public abstract class AfAfiliadosPortabilidad_ {

	public static volatile SingularAttribute<AfAfiliadosPortabilidad, String> nomIps;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, Integer> periodo;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, String> estadoTramite;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, String> acudiente;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, String> codMunicipioPortabilidad;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, MaMunicipios> idMunicipio;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, String> telContacto;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, CoIpsSedes> idIpsSede;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, String> obsPortabilidad;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, String> codIps;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, Date> fecSolicitud;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, Integer> idPortabilidad;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, Date> fecFinaliza;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, String> medioComunicacion;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, Integer> prorroga;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, AfAfiliados> idAfiliado;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, String> descPortabilidad;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, String> contratoAfil;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, Date> fecIngreso;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, String> tel2Contacto;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, String> estadoVigencia;
	public static volatile SingularAttribute<AfAfiliadosPortabilidad, String> email;

	public static final String NOM_IPS = "nomIps";
	public static final String PERIODO = "periodo";
	public static final String ESTADO_TRAMITE = "estadoTramite";
	public static final String ACUDIENTE = "acudiente";
	public static final String COD_MUNICIPIO_PORTABILIDAD = "codMunicipioPortabilidad";
	public static final String ID_MUNICIPIO = "idMunicipio";
	public static final String TEL_CONTACTO = "telContacto";
	public static final String ID_IPS_SEDE = "idIpsSede";
	public static final String OBS_PORTABILIDAD = "obsPortabilidad";
	public static final String COD_IPS = "codIps";
	public static final String FEC_SOLICITUD = "fecSolicitud";
	public static final String ID_PORTABILIDAD = "idPortabilidad";
	public static final String FEC_FINALIZA = "fecFinaliza";
	public static final String MEDIO_COMUNICACION = "medioComunicacion";
	public static final String PRORROGA = "prorroga";
	public static final String ID_AFILIADO = "idAfiliado";
	public static final String DESC_PORTABILIDAD = "descPortabilidad";
	public static final String CONTRATO_AFIL = "contratoAfil";
	public static final String FEC_INGRESO = "fecIngreso";
	public static final String TEL2_CONTACTO = "tel2Contacto";
	public static final String ESTADO_VIGENCIA = "estadoVigencia";
	public static final String EMAIL = "email";

}

