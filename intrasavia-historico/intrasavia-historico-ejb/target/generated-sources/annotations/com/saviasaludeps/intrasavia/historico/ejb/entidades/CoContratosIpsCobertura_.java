package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CoContratosIpsCobertura.class)
public abstract class CoContratosIpsCobertura_ {

	public static volatile SingularAttribute<CoContratosIpsCobertura, Integer> numAdicion;
	public static volatile SingularAttribute<CoContratosIpsCobertura, Integer> modeloContrata;
	public static volatile SingularAttribute<CoContratosIpsCobertura, CoContratosIps> idContratoIps;
	public static volatile SingularAttribute<CoContratosIpsCobertura, Integer> idContratoCobertura;
	public static volatile SingularAttribute<CoContratosIpsCobertura, String> regional;
	public static volatile SingularAttribute<CoContratosIpsCobertura, MaMunicipios> idMunicipio;
	public static volatile SingularAttribute<CoContratosIpsCobertura, String> numContrato;
	public static volatile SingularAttribute<CoContratosIpsCobertura, Date> fecFinal;
	public static volatile SingularAttribute<CoContratosIpsCobertura, CoIpsSedes> idIpsSede;
	public static volatile SingularAttribute<CoContratosIpsCobertura, Date> fecInicio;
	public static volatile SingularAttribute<CoContratosIpsCobertura, String> codHabilitacionSede;
	public static volatile SingularAttribute<CoContratosIpsCobertura, String> codMunicipio;

	public static final String NUM_ADICION = "numAdicion";
	public static final String MODELO_CONTRATA = "modeloContrata";
	public static final String ID_CONTRATO_IPS = "idContratoIps";
	public static final String ID_CONTRATO_COBERTURA = "idContratoCobertura";
	public static final String REGIONAL = "regional";
	public static final String ID_MUNICIPIO = "idMunicipio";
	public static final String NUM_CONTRATO = "numContrato";
	public static final String FEC_FINAL = "fecFinal";
	public static final String ID_IPS_SEDE = "idIpsSede";
	public static final String FEC_INICIO = "fecInicio";
	public static final String COD_HABILITACION_SEDE = "codHabilitacionSede";
	public static final String COD_MUNICIPIO = "codMunicipio";

}

