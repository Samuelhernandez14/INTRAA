package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaGruposPoblacionales.class)
public abstract class MaGruposPoblacionales_ {

	public static volatile SingularAttribute<MaGruposPoblacionales, Integer> idGrupoPoblacional;
	public static volatile ListAttribute<MaGruposPoblacionales, AfAfiliados> afAfiliadosList;
	public static volatile SingularAttribute<MaGruposPoblacionales, String> codGrupoPoblacional;
	public static volatile SingularAttribute<MaGruposPoblacionales, String> nomGrupoPoblacional;

	public static final String ID_GRUPO_POBLACIONAL = "idGrupoPoblacional";
	public static final String AF_AFILIADOS_LIST = "afAfiliadosList";
	public static final String COD_GRUPO_POBLACIONAL = "codGrupoPoblacional";
	public static final String NOM_GRUPO_POBLACIONAL = "nomGrupoPoblacional";

}

