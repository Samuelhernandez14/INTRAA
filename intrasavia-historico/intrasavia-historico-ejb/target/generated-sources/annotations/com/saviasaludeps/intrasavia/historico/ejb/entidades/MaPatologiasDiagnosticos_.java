package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaPatologiasDiagnosticos.class)
public abstract class MaPatologiasDiagnosticos_ {

	public static volatile SingularAttribute<MaPatologiasDiagnosticos, Integer> idPatologia;
	public static volatile SingularAttribute<MaPatologiasDiagnosticos, String> codDiagnostico;
	public static volatile SingularAttribute<MaPatologiasDiagnosticos, Integer> idDiagnostico;
	public static volatile SingularAttribute<MaPatologiasDiagnosticos, Integer> idPatologiaDiagnostico;

	public static final String ID_PATOLOGIA = "idPatologia";
	public static final String COD_DIAGNOSTICO = "codDiagnostico";
	public static final String ID_DIAGNOSTICO = "idDiagnostico";
	public static final String ID_PATOLOGIA_DIAGNOSTICO = "idPatologiaDiagnostico";

}

