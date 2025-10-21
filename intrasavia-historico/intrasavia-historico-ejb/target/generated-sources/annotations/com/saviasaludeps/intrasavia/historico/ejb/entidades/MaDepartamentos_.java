package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaDepartamentos.class)
public abstract class MaDepartamentos_ {

	public static volatile SingularAttribute<MaDepartamentos, Integer> idDepartamento;
	public static volatile SingularAttribute<MaDepartamentos, String> nomDepartamento;
	public static volatile SingularAttribute<MaDepartamentos, String> codDepartamento;
	public static volatile ListAttribute<MaDepartamentos, MaMunicipios> maMunicipiosList;

	public static final String ID_DEPARTAMENTO = "idDepartamento";
	public static final String NOM_DEPARTAMENTO = "nomDepartamento";
	public static final String COD_DEPARTAMENTO = "codDepartamento";
	public static final String MA_MUNICIPIOS_LIST = "maMunicipiosList";

}

