package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaManualesTarifarios.class)
public abstract class MaManualesTarifarios_ {

	public static volatile SingularAttribute<MaManualesTarifarios, String> nomManualTarifario;
	public static volatile SingularAttribute<MaManualesTarifarios, Integer> idManualTarifario;
	public static volatile ListAttribute<MaManualesTarifarios, CoContratosIpsDetalle> coContratosIpsDetalleList;

	public static final String NOM_MANUAL_TARIFARIO = "nomManualTarifario";
	public static final String ID_MANUAL_TARIFARIO = "idManualTarifario";
	public static final String CO_CONTRATOS_IPS_DETALLE_LIST = "coContratosIpsDetalleList";

}

