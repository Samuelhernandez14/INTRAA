package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaTiposDocumentos.class)
public abstract class MaTiposDocumentos_ {

	public static volatile SingularAttribute<MaTiposDocumentos, Integer> altTipoDocumento;
	public static volatile SingularAttribute<MaTiposDocumentos, Integer> idTipoDocumento;
	public static volatile SingularAttribute<MaTiposDocumentos, String> codTipoDocumento;
	public static volatile SingularAttribute<MaTiposDocumentos, String> nomTipoDocumento;
	public static volatile SingularAttribute<MaTiposDocumentos, Integer> lonTipoDocumento;
	public static volatile SingularAttribute<MaTiposDocumentos, Integer> somos;
	public static volatile ListAttribute<MaTiposDocumentos, AfAfiliados> afAfiliadosList;

	public static final String ALT_TIPO_DOCUMENTO = "altTipoDocumento";
	public static final String ID_TIPO_DOCUMENTO = "idTipoDocumento";
	public static final String COD_TIPO_DOCUMENTO = "codTipoDocumento";
	public static final String NOM_TIPO_DOCUMENTO = "nomTipoDocumento";
	public static final String LON_TIPO_DOCUMENTO = "lonTipoDocumento";
	public static final String SOMOS = "somos";
	public static final String AF_AFILIADOS_LIST = "afAfiliadosList";

}

