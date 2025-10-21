package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaEstadosSalida.class)
public abstract class MaEstadosSalida_ {

	public static volatile ListAttribute<MaEstadosSalida, CmRipsUrgencias> cmRipsUrgenciasList;
	public static volatile SingularAttribute<MaEstadosSalida, Integer> idEstadoSalida;
	public static volatile SingularAttribute<MaEstadosSalida, String> codEstadoSalida;
	public static volatile SingularAttribute<MaEstadosSalida, String> nomEstadoSalida;

	public static final String CM_RIPS_URGENCIAS_LIST = "cmRipsUrgenciasList";
	public static final String ID_ESTADO_SALIDA = "idEstadoSalida";
	public static final String COD_ESTADO_SALIDA = "codEstadoSalida";
	public static final String NOM_ESTADO_SALIDA = "nomEstadoSalida";

}

