package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CoContratosIpsAnexos.class)
public abstract class CoContratosIpsAnexos_ {

	public static volatile SingularAttribute<CoContratosIpsAnexos, CoContratosIps> idContratoIps;
	public static volatile SingularAttribute<CoContratosIpsAnexos, String> rutAnexoOri;
	public static volatile SingularAttribute<CoContratosIpsAnexos, String> rutAnexo;
	public static volatile SingularAttribute<CoContratosIpsAnexos, String> obsAnexo;
	public static volatile SingularAttribute<CoContratosIpsAnexos, MaTiposAnexos> idTipoAnexo;
	public static volatile SingularAttribute<CoContratosIpsAnexos, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<CoContratosIpsAnexos, String> numContrato;
	public static volatile SingularAttribute<CoContratosIpsAnexos, Integer> idCoAnexos;
	public static volatile SingularAttribute<CoContratosIpsAnexos, String> nomAnexo;
	public static volatile SingularAttribute<CoContratosIpsAnexos, Date> fecAnexo;

	public static final String ID_CONTRATO_IPS = "idContratoIps";
	public static final String RUT_ANEXO_ORI = "rutAnexoOri";
	public static final String RUT_ANEXO = "rutAnexo";
	public static final String OBS_ANEXO = "obsAnexo";
	public static final String ID_TIPO_ANEXO = "idTipoAnexo";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String NUM_CONTRATO = "numContrato";
	public static final String ID_CO_ANEXOS = "idCoAnexos";
	public static final String NOM_ANEXO = "nomAnexo";
	public static final String FEC_ANEXO = "fecAnexo";

}

