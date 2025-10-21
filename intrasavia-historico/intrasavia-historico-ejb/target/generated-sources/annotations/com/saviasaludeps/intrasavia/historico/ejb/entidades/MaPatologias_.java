package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaPatologias.class)
public abstract class MaPatologias_ {

	public static volatile SingularAttribute<MaPatologias, Integer> idPatologia;
	public static volatile SingularAttribute<MaPatologias, String> altoCosto;
	public static volatile ListAttribute<MaPatologias, RexRecobrosDetalles> rexRecobrosDetallesList;
	public static volatile SingularAttribute<MaPatologias, String> nomPrograma;
	public static volatile SingularAttribute<MaPatologias, String> nomPatologia;
	public static volatile SingularAttribute<MaPatologias, String> codSomos;

	public static final String ID_PATOLOGIA = "idPatologia";
	public static final String ALTO_COSTO = "altoCosto";
	public static final String REX_RECOBROS_DETALLES_LIST = "rexRecobrosDetallesList";
	public static final String NOM_PROGRAMA = "nomPrograma";
	public static final String NOM_PATOLOGIA = "nomPatologia";
	public static final String COD_SOMOS = "codSomos";

}

