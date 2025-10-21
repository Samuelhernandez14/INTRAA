package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PcContratoSupervisores.class)
public abstract class PcContratoSupervisores_ {

	public static volatile SingularAttribute<PcContratoSupervisores, Date> fecha;
	public static volatile SingularAttribute<PcContratoSupervisores, String> usuarioCrea;
	public static volatile SingularAttribute<PcContratoSupervisores, PcContratos> pcContratosId;
	public static volatile SingularAttribute<PcContratoSupervisores, String> terminalCrea;
	public static volatile SingularAttribute<PcContratoSupervisores, Date> fechaHoraCrea;
	public static volatile SingularAttribute<PcContratoSupervisores, Integer> id;
	public static volatile SingularAttribute<PcContratoSupervisores, Personas> personasId;

	public static final String FECHA = "fecha";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PC_CONTRATOS_ID = "pcContratosId";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";

}

