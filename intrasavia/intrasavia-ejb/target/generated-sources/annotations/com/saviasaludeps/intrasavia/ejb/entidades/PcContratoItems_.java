package com.saviasaludeps.intrasavia.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PcContratoItems.class)
public abstract class PcContratoItems_ {

	public static volatile SingularAttribute<PcContratoItems, String> descripcion;
	public static volatile SingularAttribute<PcContratoItems, Integer> tipo;
	public static volatile SingularAttribute<PcContratoItems, Integer> id;
	public static volatile SingularAttribute<PcContratoItems, String> nombre;
	public static volatile SingularAttribute<PcContratoItems, PcContratoHistoricos> pcContratoHistoricosId;

	public static final String DESCRIPCION = "descripcion";
	public static final String TIPO = "tipo";
	public static final String ID = "id";
	public static final String NOMBRE = "nombre";
	public static final String PC_CONTRATO_HISTORICOS_ID = "pcContratoHistoricosId";

}

