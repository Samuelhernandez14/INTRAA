package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CoIps.class)
public abstract class CoIps_ {

	public static volatile SingularAttribute<CoIps, String> primerApellidoRepresentanteLegal;
	public static volatile SingularAttribute<CoIps, String> tipoPersona;
	public static volatile SingularAttribute<CoIps, String> tipoIdentificacion;
	public static volatile SingularAttribute<CoIps, String> sectorEmpresa;
	public static volatile SingularAttribute<CoIps, String> tipoDocumentoRepresentanteLegal;
	public static volatile ListAttribute<CoIps, CmConciliaciones> cmConciliacionesList;
	public static volatile SingularAttribute<CoIps, String> primerNombreRepresentanteLegal;
	public static volatile SingularAttribute<CoIps, String> razonSocial;
	public static volatile SingularAttribute<CoIps, String> estadoIps;
	public static volatile SingularAttribute<CoIps, String> auditoriaConcurrente;
	public static volatile SingularAttribute<CoIps, String> segundoApellidoRepresentanteLegal;
	public static volatile SingularAttribute<CoIps, String> ipsCertificadaMinistroGiroDirecto;
	public static volatile SingularAttribute<CoIps, String> nit;
	public static volatile SingularAttribute<CoIps, Character> nivelComplejidad;
	public static volatile SingularAttribute<CoIps, String> telefono;
	public static volatile SingularAttribute<CoIps, String> fax;
	public static volatile SingularAttribute<CoIps, String> clasePrestador;
	public static volatile SingularAttribute<CoIps, String> cargoRepresentanteLegal;
	public static volatile SingularAttribute<CoIps, String> email;
	public static volatile SingularAttribute<CoIps, String> segundoNombreRepresentanteLegal;
	public static volatile SingularAttribute<CoIps, MaActividadesEconomicas> idActividadEconomica;
	public static volatile SingularAttribute<CoIps, String> codHabilitacionIps;
	public static volatile SingularAttribute<CoIps, String> contacto;
	public static volatile SingularAttribute<CoIps, String> prefijoIps;
	public static volatile SingularAttribute<CoIps, Integer> idIps;
	public static volatile SingularAttribute<CoIps, String> direccion;
	public static volatile SingularAttribute<CoIps, String> representanteLegal;
	public static volatile SingularAttribute<CoIps, MaMunicipios> idMunicipio;
	public static volatile ListAttribute<CoIps, CoIpsSedes> coIpsSedesList;
	public static volatile ListAttribute<CoIps, AcAuditoriasAtenciones> acAuditoriasAtencionesList;
	public static volatile ListAttribute<CoIps, CmCuentasMedicas> cmCuentasMedicasList;
	public static volatile SingularAttribute<CoIps, String> documentoRepresentanteLegal;
	public static volatile SingularAttribute<CoIps, String> formaVinculacion;
	public static volatile ListAttribute<CoIps, CtMipresPrescripcion> ctMipresPrescripcionList;
	public static volatile SingularAttribute<CoIps, String> codMunicipioIps;
	public static volatile SingularAttribute<CoIps, String> sitioWeb;
	public static volatile SingularAttribute<CoIps, String> relacionIps;
	public static volatile SingularAttribute<CoIps, String> caracterTerritorial;
	public static volatile SingularAttribute<CoIps, Character> digitoChequeo;

	public static final String PRIMER_APELLIDO_REPRESENTANTE_LEGAL = "primerApellidoRepresentanteLegal";
	public static final String TIPO_PERSONA = "tipoPersona";
	public static final String TIPO_IDENTIFICACION = "tipoIdentificacion";
	public static final String SECTOR_EMPRESA = "sectorEmpresa";
	public static final String TIPO_DOCUMENTO_REPRESENTANTE_LEGAL = "tipoDocumentoRepresentanteLegal";
	public static final String CM_CONCILIACIONES_LIST = "cmConciliacionesList";
	public static final String PRIMER_NOMBRE_REPRESENTANTE_LEGAL = "primerNombreRepresentanteLegal";
	public static final String RAZON_SOCIAL = "razonSocial";
	public static final String ESTADO_IPS = "estadoIps";
	public static final String AUDITORIA_CONCURRENTE = "auditoriaConcurrente";
	public static final String SEGUNDO_APELLIDO_REPRESENTANTE_LEGAL = "segundoApellidoRepresentanteLegal";
	public static final String IPS_CERTIFICADA_MINISTRO_GIRO_DIRECTO = "ipsCertificadaMinistroGiroDirecto";
	public static final String NIT = "nit";
	public static final String NIVEL_COMPLEJIDAD = "nivelComplejidad";
	public static final String TELEFONO = "telefono";
	public static final String FAX = "fax";
	public static final String CLASE_PRESTADOR = "clasePrestador";
	public static final String CARGO_REPRESENTANTE_LEGAL = "cargoRepresentanteLegal";
	public static final String EMAIL = "email";
	public static final String SEGUNDO_NOMBRE_REPRESENTANTE_LEGAL = "segundoNombreRepresentanteLegal";
	public static final String ID_ACTIVIDAD_ECONOMICA = "idActividadEconomica";
	public static final String COD_HABILITACION_IPS = "codHabilitacionIps";
	public static final String CONTACTO = "contacto";
	public static final String PREFIJO_IPS = "prefijoIps";
	public static final String ID_IPS = "idIps";
	public static final String DIRECCION = "direccion";
	public static final String REPRESENTANTE_LEGAL = "representanteLegal";
	public static final String ID_MUNICIPIO = "idMunicipio";
	public static final String CO_IPS_SEDES_LIST = "coIpsSedesList";
	public static final String AC_AUDITORIAS_ATENCIONES_LIST = "acAuditoriasAtencionesList";
	public static final String CM_CUENTAS_MEDICAS_LIST = "cmCuentasMedicasList";
	public static final String DOCUMENTO_REPRESENTANTE_LEGAL = "documentoRepresentanteLegal";
	public static final String FORMA_VINCULACION = "formaVinculacion";
	public static final String CT_MIPRES_PRESCRIPCION_LIST = "ctMipresPrescripcionList";
	public static final String COD_MUNICIPIO_IPS = "codMunicipioIps";
	public static final String SITIO_WEB = "sitioWeb";
	public static final String RELACION_IPS = "relacionIps";
	public static final String CARACTER_TERRITORIAL = "caracterTerritorial";
	public static final String DIGITO_CHEQUEO = "digitoChequeo";

}

