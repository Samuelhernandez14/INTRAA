package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CrContactosFallidos.class)
public abstract class CrContactosFallidos_ {

	public static volatile SingularAttribute<CrContactosFallidos, String> otraIps;
	public static volatile SingularAttribute<CrContactosFallidos, Date> fechaEvento;
	public static volatile SingularAttribute<CrContactosFallidos, Date> fechaLlamada;
	public static volatile SingularAttribute<CrContactosFallidos, String> codMunicipioReporta;
	public static volatile SingularAttribute<CrContactosFallidos, Long> numContactoFallido;
	public static volatile SingularAttribute<CrContactosFallidos, CrContactos> idContacto;
	public static volatile SingularAttribute<CrContactosFallidos, String> obsContactoFallido;
	public static volatile SingularAttribute<CrContactosFallidos, MaMunicipios> idMunicipio;
	public static volatile SingularAttribute<CrContactosFallidos, String> nombreUsuario;
	public static volatile SingularAttribute<CrContactosFallidos, String> nombreAfiliado;
	public static volatile SingularAttribute<CrContactosFallidos, CoIpsSedes> idIpsSede;
	public static volatile SingularAttribute<CrContactosFallidos, String> codDaneDepartamentoReporta;
	public static volatile SingularAttribute<CrContactosFallidos, String> nombreReporta;
	public static volatile SingularAttribute<CrContactosFallidos, AfAfiliados> idAfiliado;
	public static volatile SingularAttribute<CrContactosFallidos, String> codTipoDocumento;
	public static volatile SingularAttribute<CrContactosFallidos, String> contratoAfil;
	public static volatile SingularAttribute<CrContactosFallidos, String> vinculo;
	public static volatile SingularAttribute<CrContactosFallidos, String> codDaneCiudadReprota;
	public static volatile SingularAttribute<CrContactosFallidos, String> telefono;
	public static volatile SingularAttribute<CrContactosFallidos, Integer> idCrContactoFallido;
	public static volatile SingularAttribute<CrContactosFallidos, String> documentoAfiliado;
	public static volatile SingularAttribute<CrContactosFallidos, String> codHabilitacionSede;

	public static final String OTRA_IPS = "otraIps";
	public static final String FECHA_EVENTO = "fechaEvento";
	public static final String FECHA_LLAMADA = "fechaLlamada";
	public static final String COD_MUNICIPIO_REPORTA = "codMunicipioReporta";
	public static final String NUM_CONTACTO_FALLIDO = "numContactoFallido";
	public static final String ID_CONTACTO = "idContacto";
	public static final String OBS_CONTACTO_FALLIDO = "obsContactoFallido";
	public static final String ID_MUNICIPIO = "idMunicipio";
	public static final String NOMBRE_USUARIO = "nombreUsuario";
	public static final String NOMBRE_AFILIADO = "nombreAfiliado";
	public static final String ID_IPS_SEDE = "idIpsSede";
	public static final String COD_DANE_DEPARTAMENTO_REPORTA = "codDaneDepartamentoReporta";
	public static final String NOMBRE_REPORTA = "nombreReporta";
	public static final String ID_AFILIADO = "idAfiliado";
	public static final String COD_TIPO_DOCUMENTO = "codTipoDocumento";
	public static final String CONTRATO_AFIL = "contratoAfil";
	public static final String VINCULO = "vinculo";
	public static final String COD_DANE_CIUDAD_REPROTA = "codDaneCiudadReprota";
	public static final String TELEFONO = "telefono";
	public static final String ID_CR_CONTACTO_FALLIDO = "idCrContactoFallido";
	public static final String DOCUMENTO_AFILIADO = "documentoAfiliado";
	public static final String COD_HABILITACION_SEDE = "codHabilitacionSede";

}

