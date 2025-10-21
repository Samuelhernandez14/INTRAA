package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaTiposAnexos.class)
public abstract class MaTiposAnexos_ {

	public static volatile ListAttribute<MaTiposAnexos, AfAfiliadosAnexos> afAfiliadosAnexosList;
	public static volatile SingularAttribute<MaTiposAnexos, String> nomTipoAnexo;
	public static volatile ListAttribute<MaTiposAnexos, CoContratosIpsAnexos> coContratosIpsAnexosList;
	public static volatile SingularAttribute<MaTiposAnexos, Integer> codTipoAnexo;
	public static volatile ListAttribute<MaTiposAnexos, CrContactosAnexos> crContactosAnexosList;
	public static volatile SingularAttribute<MaTiposAnexos, Integer> idTipoAnexo;
	public static volatile ListAttribute<MaTiposAnexos, AuAnexo4Anexos> auAnexo4AnexosList;
	public static volatile SingularAttribute<MaTiposAnexos, String> altTipoAnexo;

	public static final String AF_AFILIADOS_ANEXOS_LIST = "afAfiliadosAnexosList";
	public static final String NOM_TIPO_ANEXO = "nomTipoAnexo";
	public static final String CO_CONTRATOS_IPS_ANEXOS_LIST = "coContratosIpsAnexosList";
	public static final String COD_TIPO_ANEXO = "codTipoAnexo";
	public static final String CR_CONTACTOS_ANEXOS_LIST = "crContactosAnexosList";
	public static final String ID_TIPO_ANEXO = "idTipoAnexo";
	public static final String AU_ANEXO4_ANEXOS_LIST = "auAnexo4AnexosList";
	public static final String ALT_TIPO_ANEXO = "altTipoAnexo";

}

