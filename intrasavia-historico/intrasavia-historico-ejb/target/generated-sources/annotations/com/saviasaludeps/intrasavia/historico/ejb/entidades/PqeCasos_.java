package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PqeCasos.class)
public abstract class PqeCasos_ {

	public static volatile SingularAttribute<PqeCasos, Date> fecOcurrencia;
	public static volatile SingularAttribute<PqeCasos, String> unidadNegocio;
	public static volatile SingularAttribute<PqeCasos, Date> fecVenceDefinitiva;
	public static volatile ListAttribute<PqeCasos, PqeCasosSeguimiento> pqeCasosSeguimientoList;
	public static volatile SingularAttribute<PqeCasos, String> obsIpsCausante;
	public static volatile SingularAttribute<PqeCasos, MaClasesComunicaciones> idClaseComunicacion;
	public static volatile SingularAttribute<PqeCasos, MaEstadosPqrsf> idEstadoPqrsf;
	public static volatile ListAttribute<PqeCasos, PqeCasosLog> pqeCasosLogList;
	public static volatile SingularAttribute<PqeCasos, String> prioridad;
	public static volatile SingularAttribute<PqeCasos, MaMediosContacto> idMedioContacto;
	public static volatile SingularAttribute<PqeCasos, String> nomIpsCausante;
	public static volatile SingularAttribute<PqeCasos, String> motivoOrigen;
	public static volatile SingularAttribute<PqeCasos, Integer> numCaso;
	public static volatile SingularAttribute<PqeCasos, String> emailAfiliado;
	public static volatile SingularAttribute<PqeCasos, String> motivoCaso;
	public static volatile SingularAttribute<PqeCasos, MaEntesControl> idEnteControl;
	public static volatile SingularAttribute<PqeCasos, String> telAfiliado;
	public static volatile SingularAttribute<PqeCasos, PqeNoafiliados> idPqeNoafiliado;
	public static volatile SingularAttribute<PqeCasos, MaAreasCausantes> idAreaCausante;
	public static volatile SingularAttribute<PqeCasos, String> contratoAfil;
	public static volatile SingularAttribute<PqeCasos, MaMotivosPqrsf> idMotivoPqrsf;
	public static volatile SingularAttribute<PqeCasos, String> codMunicipio;
	public static volatile SingularAttribute<PqeCasos, String> esGestante;
	public static volatile SingularAttribute<PqeCasos, MaOrigenCaso> idOrigenCaso;
	public static volatile SingularAttribute<PqeCasos, Integer> contratoNoafil;
	public static volatile SingularAttribute<PqeCasos, String> lugarOcurrencia;
	public static volatile SingularAttribute<PqeCasos, Date> fecVenceResponsable;
	public static volatile SingularAttribute<PqeCasos, MaMunicipios> idMunicipio;
	public static volatile SingularAttribute<PqeCasos, String> nomUsuario;
	public static volatile SingularAttribute<PqeCasos, String> nomSedeCausante;
	public static volatile SingularAttribute<PqeCasos, String> desEvento;
	public static volatile SingularAttribute<PqeCasos, String> nomUsuarioRegistro;
	public static volatile SingularAttribute<PqeCasos, String> claAfiliado;
	public static volatile SingularAttribute<PqeCasos, AfAfiliados> idAfiliado;
	public static volatile SingularAttribute<PqeCasos, String> nivelSisben;
	public static volatile SingularAttribute<PqeCasos, String> nitIpsCausante;
	public static volatile SingularAttribute<PqeCasos, String> dirAfiliado;
	public static volatile SingularAttribute<PqeCasos, Integer> idPqeCaso;

	public static final String FEC_OCURRENCIA = "fecOcurrencia";
	public static final String UNIDAD_NEGOCIO = "unidadNegocio";
	public static final String FEC_VENCE_DEFINITIVA = "fecVenceDefinitiva";
	public static final String PQE_CASOS_SEGUIMIENTO_LIST = "pqeCasosSeguimientoList";
	public static final String OBS_IPS_CAUSANTE = "obsIpsCausante";
	public static final String ID_CLASE_COMUNICACION = "idClaseComunicacion";
	public static final String ID_ESTADO_PQRSF = "idEstadoPqrsf";
	public static final String PQE_CASOS_LOG_LIST = "pqeCasosLogList";
	public static final String PRIORIDAD = "prioridad";
	public static final String ID_MEDIO_CONTACTO = "idMedioContacto";
	public static final String NOM_IPS_CAUSANTE = "nomIpsCausante";
	public static final String MOTIVO_ORIGEN = "motivoOrigen";
	public static final String NUM_CASO = "numCaso";
	public static final String EMAIL_AFILIADO = "emailAfiliado";
	public static final String MOTIVO_CASO = "motivoCaso";
	public static final String ID_ENTE_CONTROL = "idEnteControl";
	public static final String TEL_AFILIADO = "telAfiliado";
	public static final String ID_PQE_NOAFILIADO = "idPqeNoafiliado";
	public static final String ID_AREA_CAUSANTE = "idAreaCausante";
	public static final String CONTRATO_AFIL = "contratoAfil";
	public static final String ID_MOTIVO_PQRSF = "idMotivoPqrsf";
	public static final String COD_MUNICIPIO = "codMunicipio";
	public static final String ES_GESTANTE = "esGestante";
	public static final String ID_ORIGEN_CASO = "idOrigenCaso";
	public static final String CONTRATO_NOAFIL = "contratoNoafil";
	public static final String LUGAR_OCURRENCIA = "lugarOcurrencia";
	public static final String FEC_VENCE_RESPONSABLE = "fecVenceResponsable";
	public static final String ID_MUNICIPIO = "idMunicipio";
	public static final String NOM_USUARIO = "nomUsuario";
	public static final String NOM_SEDE_CAUSANTE = "nomSedeCausante";
	public static final String DES_EVENTO = "desEvento";
	public static final String NOM_USUARIO_REGISTRO = "nomUsuarioRegistro";
	public static final String CLA_AFILIADO = "claAfiliado";
	public static final String ID_AFILIADO = "idAfiliado";
	public static final String NIVEL_SISBEN = "nivelSisben";
	public static final String NIT_IPS_CAUSANTE = "nitIpsCausante";
	public static final String DIR_AFILIADO = "dirAfiliado";
	public static final String ID_PQE_CASO = "idPqeCaso";

}

