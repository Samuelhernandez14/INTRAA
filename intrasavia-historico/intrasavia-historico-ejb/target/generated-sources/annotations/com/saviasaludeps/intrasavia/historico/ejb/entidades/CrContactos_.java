package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CrContactos.class)
public abstract class CrContactos_ {

	public static volatile SingularAttribute<CrContactos, String> otraIps;
	public static volatile SingularAttribute<CrContactos, String> nomQuienReporta;
	public static volatile ListAttribute<CrContactos, CrContactosDatosClinicos> crContactosDatosClinicosList;
	public static volatile SingularAttribute<CrContactos, Date> fecLlamada;
	public static volatile SingularAttribute<CrContactos, CoIpsSedes> idIpsSede;
	public static volatile SingularAttribute<CrContactos, String> numAutorizacion;
	public static volatile ListAttribute<CrContactos, CrContactosAnexos> crContactosAnexosList;
	public static volatile ListAttribute<CrContactos, CrContactosFallidos> crContactosFallidosList;
	public static volatile SingularAttribute<CrContactos, String> estadoRemision;
	public static volatile SingularAttribute<CrContactos, String> contratoAfil;
	public static volatile SingularAttribute<CrContactos, String> vinculo;
	public static volatile SingularAttribute<CrContactos, String> telefono;
	public static volatile SingularAttribute<CrContactos, String> codHabilitacionSede;
	public static volatile SingularAttribute<CrContactos, String> codMunicipioReporte;
	public static volatile ListAttribute<CrContactos, CrAcciones> crAccionesList;
	public static volatile SingularAttribute<CrContactos, Integer> idContacto;
	public static volatile SingularAttribute<CrContactos, String> remisionElectiva;
	public static volatile SingularAttribute<CrContactos, Date> fecEvento;
	public static volatile SingularAttribute<CrContactos, MaMunicipios> idMunicipio;
	public static volatile SingularAttribute<CrContactos, String> nomUsuario;
	public static volatile SingularAttribute<CrContactos, String> remisionPertinente;
	public static volatile SingularAttribute<CrContactos, AuAnexo4> idAnexo4;
	public static volatile SingularAttribute<CrContactos, AfAfiliados> idAfiliado;
	public static volatile SingularAttribute<CrContactos, Long> numContacto;
	public static volatile SingularAttribute<CrContactos, String> remisionCompleta;
	public static volatile SingularAttribute<CrContactos, String> remisionOportuna;

	public static final String OTRA_IPS = "otraIps";
	public static final String NOM_QUIEN_REPORTA = "nomQuienReporta";
	public static final String CR_CONTACTOS_DATOS_CLINICOS_LIST = "crContactosDatosClinicosList";
	public static final String FEC_LLAMADA = "fecLlamada";
	public static final String ID_IPS_SEDE = "idIpsSede";
	public static final String NUM_AUTORIZACION = "numAutorizacion";
	public static final String CR_CONTACTOS_ANEXOS_LIST = "crContactosAnexosList";
	public static final String CR_CONTACTOS_FALLIDOS_LIST = "crContactosFallidosList";
	public static final String ESTADO_REMISION = "estadoRemision";
	public static final String CONTRATO_AFIL = "contratoAfil";
	public static final String VINCULO = "vinculo";
	public static final String TELEFONO = "telefono";
	public static final String COD_HABILITACION_SEDE = "codHabilitacionSede";
	public static final String COD_MUNICIPIO_REPORTE = "codMunicipioReporte";
	public static final String CR_ACCIONES_LIST = "crAccionesList";
	public static final String ID_CONTACTO = "idContacto";
	public static final String REMISION_ELECTIVA = "remisionElectiva";
	public static final String FEC_EVENTO = "fecEvento";
	public static final String ID_MUNICIPIO = "idMunicipio";
	public static final String NOM_USUARIO = "nomUsuario";
	public static final String REMISION_PERTINENTE = "remisionPertinente";
	public static final String ID_ANEXO4 = "idAnexo4";
	public static final String ID_AFILIADO = "idAfiliado";
	public static final String NUM_CONTACTO = "numContacto";
	public static final String REMISION_COMPLETA = "remisionCompleta";
	public static final String REMISION_OPORTUNA = "remisionOportuna";

}

