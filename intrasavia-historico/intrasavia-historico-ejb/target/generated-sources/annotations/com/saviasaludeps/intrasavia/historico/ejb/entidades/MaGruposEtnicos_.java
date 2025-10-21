package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaGruposEtnicos.class)
public abstract class MaGruposEtnicos_ {

	public static volatile SingularAttribute<MaGruposEtnicos, Integer> idGrupoEtnico;
	public static volatile SingularAttribute<MaGruposEtnicos, String> nomGrupoEtnico;
	public static volatile SingularAttribute<MaGruposEtnicos, String> codGrupoEtnico;
	public static volatile ListAttribute<MaGruposEtnicos, AfAfiliados> afAfiliadosList;

	public static final String ID_GRUPO_ETNICO = "idGrupoEtnico";
	public static final String NOM_GRUPO_ETNICO = "nomGrupoEtnico";
	public static final String COD_GRUPO_ETNICO = "codGrupoEtnico";
	public static final String AF_AFILIADOS_LIST = "afAfiliadosList";

}

