package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AfAfiliadosAltoCosto.class)
public abstract class AfAfiliadosAltoCosto_ {

	public static volatile SingularAttribute<AfAfiliadosAltoCosto, AfAfiliados> idAfiliado;
	public static volatile SingularAttribute<AfAfiliadosAltoCosto, String> patologia;
	public static volatile SingularAttribute<AfAfiliadosAltoCosto, MaDiagnosticos> idDiagnostico;
	public static volatile SingularAttribute<AfAfiliadosAltoCosto, String> contratoAfil;
	public static volatile SingularAttribute<AfAfiliadosAltoCosto, MaMunicipios> idMunicipio;
	public static volatile SingularAttribute<AfAfiliadosAltoCosto, Date> fecIngresoAltoCosto;
	public static volatile SingularAttribute<AfAfiliadosAltoCosto, Integer> idAfiliadoAltoCosto;

	public static final String ID_AFILIADO = "idAfiliado";
	public static final String PATOLOGIA = "patologia";
	public static final String ID_DIAGNOSTICO = "idDiagnostico";
	public static final String CONTRATO_AFIL = "contratoAfil";
	public static final String ID_MUNICIPIO = "idMunicipio";
	public static final String FEC_INGRESO_ALTO_COSTO = "fecIngresoAltoCosto";
	public static final String ID_AFILIADO_ALTO_COSTO = "idAfiliadoAltoCosto";

}

