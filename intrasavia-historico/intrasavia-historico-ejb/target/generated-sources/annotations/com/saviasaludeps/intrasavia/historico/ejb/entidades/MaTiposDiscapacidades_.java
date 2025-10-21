package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaTiposDiscapacidades.class)
public abstract class MaTiposDiscapacidades_ {

	public static volatile ListAttribute<MaTiposDiscapacidades, AfAfiliadosContributivo> afAfiliadosContributivoList;
	public static volatile SingularAttribute<MaTiposDiscapacidades, String> nomTipoDiscapacidad;
	public static volatile SingularAttribute<MaTiposDiscapacidades, Integer> codTipoDiscapacidad;
	public static volatile ListAttribute<MaTiposDiscapacidades, AfAfiliados> afAfiliadosList;
	public static volatile SingularAttribute<MaTiposDiscapacidades, Integer> idTipoDiscapacidad;

	public static final String AF_AFILIADOS_CONTRIBUTIVO_LIST = "afAfiliadosContributivoList";
	public static final String NOM_TIPO_DISCAPACIDAD = "nomTipoDiscapacidad";
	public static final String COD_TIPO_DISCAPACIDAD = "codTipoDiscapacidad";
	public static final String AF_AFILIADOS_LIST = "afAfiliadosList";
	public static final String ID_TIPO_DISCAPACIDAD = "idTipoDiscapacidad";

}

