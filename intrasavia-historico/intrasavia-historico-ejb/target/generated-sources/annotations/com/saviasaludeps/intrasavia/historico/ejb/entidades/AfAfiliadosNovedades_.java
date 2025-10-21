package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AfAfiliadosNovedades.class)
public abstract class AfAfiliadosNovedades_ {

	public static volatile SingularAttribute<AfAfiliadosNovedades, Integer> idAfAfiliadosNovedades;
	public static volatile SingularAttribute<AfAfiliadosNovedades, MaNovedadesAfiliaciones> idMaNovedadesAfiliaciones;
	public static volatile SingularAttribute<AfAfiliadosNovedades, Date> fecNovedad;
	public static volatile SingularAttribute<AfAfiliadosNovedades, String> contratoMunicipio;
	public static volatile SingularAttribute<AfAfiliadosNovedades, String> nomUsuario;
	public static volatile SingularAttribute<AfAfiliadosNovedades, String> estNovedad;
	public static volatile SingularAttribute<AfAfiliadosNovedades, Date> fecRadicacion;
	public static volatile SingularAttribute<AfAfiliadosNovedades, String> novedad;
	public static volatile SingularAttribute<AfAfiliadosNovedades, String> nuevoValor;
	public static volatile SingularAttribute<AfAfiliadosNovedades, AfAfiliados> idAfiliado;
	public static volatile SingularAttribute<AfAfiliadosNovedades, String> antiguoValor;
	public static volatile SingularAttribute<AfAfiliadosNovedades, Integer> idMaTipoAnexo;
	public static volatile SingularAttribute<AfAfiliadosNovedades, String> obsNovedad;
	public static volatile SingularAttribute<AfAfiliadosNovedades, String> contratoAfil;
	public static volatile SingularAttribute<AfAfiliadosNovedades, Date> fecCarnetizado;
	public static volatile SingularAttribute<AfAfiliadosNovedades, Date> fecActivacion;
	public static volatile SingularAttribute<AfAfiliadosNovedades, Date> fecAfiliacion;
	public static volatile SingularAttribute<AfAfiliadosNovedades, String> migSomos;
	public static volatile SingularAttribute<AfAfiliadosNovedades, Date> fecRetiro;

	public static final String ID_AF_AFILIADOS_NOVEDADES = "idAfAfiliadosNovedades";
	public static final String ID_MA_NOVEDADES_AFILIACIONES = "idMaNovedadesAfiliaciones";
	public static final String FEC_NOVEDAD = "fecNovedad";
	public static final String CONTRATO_MUNICIPIO = "contratoMunicipio";
	public static final String NOM_USUARIO = "nomUsuario";
	public static final String EST_NOVEDAD = "estNovedad";
	public static final String FEC_RADICACION = "fecRadicacion";
	public static final String NOVEDAD = "novedad";
	public static final String NUEVO_VALOR = "nuevoValor";
	public static final String ID_AFILIADO = "idAfiliado";
	public static final String ANTIGUO_VALOR = "antiguoValor";
	public static final String ID_MA_TIPO_ANEXO = "idMaTipoAnexo";
	public static final String OBS_NOVEDAD = "obsNovedad";
	public static final String CONTRATO_AFIL = "contratoAfil";
	public static final String FEC_CARNETIZADO = "fecCarnetizado";
	public static final String FEC_ACTIVACION = "fecActivacion";
	public static final String FEC_AFILIACION = "fecAfiliacion";
	public static final String MIG_SOMOS = "migSomos";
	public static final String FEC_RETIRO = "fecRetiro";

}

