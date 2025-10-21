package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AfAfiliadosContributivo.class)
public abstract class AfAfiliadosContributivo_ {

	public static volatile SingularAttribute<AfAfiliadosContributivo, String> condicionBeneficiarioMayor18;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> codTipoDocumentoAportante;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> estadoRegimenContributivo;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> ultimoAnoAprobado;
	public static volatile SingularAttribute<AfAfiliadosContributivo, Double> porcDiscapacidadContributivo;
	public static volatile SingularAttribute<AfAfiliadosContributivo, BigDecimal> valorCotizacion;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> tipoCotizante;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> codMunicipioDesempenaCargo;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> codTipoDocumentoCotizante;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> tipoTraslado;
	public static volatile SingularAttribute<AfAfiliadosContributivo, Date> fecInicioLaboral;
	public static volatile SingularAttribute<AfAfiliadosContributivo, Integer> idAfiliadosContributivo;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> contratoAfil;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> tipoContrato;
	public static volatile SingularAttribute<AfAfiliadosContributivo, BigDecimal> upcAdicional;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> cargo;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> viviendaPropia;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> administradoraRiesgoLaboral;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> nivelEducativo;
	public static volatile SingularAttribute<AfAfiliadosContributivo, Character> digitoVerificacion;
	public static volatile SingularAttribute<AfAfiliadosContributivo, BigDecimal> valorIbc;
	public static volatile SingularAttribute<AfAfiliadosContributivo, BigDecimal> salario;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> productorAgropecuario;
	public static volatile SingularAttribute<AfAfiliadosContributivo, Date> fecMovilidadSubsidiado;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> actividadEconomica;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> tipoAfiliado;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> documentoCotizante;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> fondoPension;
	public static volatile SingularAttribute<AfAfiliadosContributivo, AfAfiliados> idAfiliado;
	public static volatile SingularAttribute<AfAfiliadosContributivo, Date> fecMovilidadContributivo;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> parentesco;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> cotizantePrincipal;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> documentoAportante;
	public static volatile SingularAttribute<AfAfiliadosContributivo, String> obsContributivo;
	public static volatile SingularAttribute<AfAfiliadosContributivo, MaTiposDiscapacidades> idTipoDiscapacidad;

	public static final String CONDICION_BENEFICIARIO_MAYOR18 = "condicionBeneficiarioMayor18";
	public static final String COD_TIPO_DOCUMENTO_APORTANTE = "codTipoDocumentoAportante";
	public static final String ESTADO_REGIMEN_CONTRIBUTIVO = "estadoRegimenContributivo";
	public static final String ULTIMO_ANO_APROBADO = "ultimoAnoAprobado";
	public static final String PORC_DISCAPACIDAD_CONTRIBUTIVO = "porcDiscapacidadContributivo";
	public static final String VALOR_COTIZACION = "valorCotizacion";
	public static final String TIPO_COTIZANTE = "tipoCotizante";
	public static final String COD_MUNICIPIO_DESEMPENA_CARGO = "codMunicipioDesempenaCargo";
	public static final String COD_TIPO_DOCUMENTO_COTIZANTE = "codTipoDocumentoCotizante";
	public static final String TIPO_TRASLADO = "tipoTraslado";
	public static final String FEC_INICIO_LABORAL = "fecInicioLaboral";
	public static final String ID_AFILIADOS_CONTRIBUTIVO = "idAfiliadosContributivo";
	public static final String CONTRATO_AFIL = "contratoAfil";
	public static final String TIPO_CONTRATO = "tipoContrato";
	public static final String UPC_ADICIONAL = "upcAdicional";
	public static final String CARGO = "cargo";
	public static final String VIVIENDA_PROPIA = "viviendaPropia";
	public static final String ADMINISTRADORA_RIESGO_LABORAL = "administradoraRiesgoLaboral";
	public static final String NIVEL_EDUCATIVO = "nivelEducativo";
	public static final String DIGITO_VERIFICACION = "digitoVerificacion";
	public static final String VALOR_IBC = "valorIbc";
	public static final String SALARIO = "salario";
	public static final String PRODUCTOR_AGROPECUARIO = "productorAgropecuario";
	public static final String FEC_MOVILIDAD_SUBSIDIADO = "fecMovilidadSubsidiado";
	public static final String ACTIVIDAD_ECONOMICA = "actividadEconomica";
	public static final String TIPO_AFILIADO = "tipoAfiliado";
	public static final String DOCUMENTO_COTIZANTE = "documentoCotizante";
	public static final String FONDO_PENSION = "fondoPension";
	public static final String ID_AFILIADO = "idAfiliado";
	public static final String FEC_MOVILIDAD_CONTRIBUTIVO = "fecMovilidadContributivo";
	public static final String PARENTESCO = "parentesco";
	public static final String COTIZANTE_PRINCIPAL = "cotizantePrincipal";
	public static final String DOCUMENTO_APORTANTE = "documentoAportante";
	public static final String OBS_CONTRIBUTIVO = "obsContributivo";
	public static final String ID_TIPO_DISCAPACIDAD = "idTipoDiscapacidad";

}

