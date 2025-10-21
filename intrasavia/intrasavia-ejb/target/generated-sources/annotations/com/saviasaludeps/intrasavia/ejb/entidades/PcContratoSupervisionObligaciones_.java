package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PcContratoSupervisionObligaciones.class)
public abstract class PcContratoSupervisionObligaciones_ {

	public static volatile SingularAttribute<PcContratoSupervisionObligaciones, String> descripcion;
	public static volatile SingularAttribute<PcContratoSupervisionObligaciones, String> usuarioCrea;
	public static volatile SingularAttribute<PcContratoSupervisionObligaciones, PcContratoSupervisiones> pcContratoSupervisionesId;
	public static volatile SingularAttribute<PcContratoSupervisionObligaciones, String> terminalCrea;
	public static volatile SingularAttribute<PcContratoSupervisionObligaciones, Date> fechaHoraCrea;
	public static volatile SingularAttribute<PcContratoSupervisionObligaciones, Integer> id;
	public static volatile SingularAttribute<PcContratoSupervisionObligaciones, PcContratoObligaciones> pcContratoObligacionesId;

	public static final String DESCRIPCION = "descripcion";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PC_CONTRATO_SUPERVISIONES_ID = "pcContratoSupervisionesId";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String PC_CONTRATO_OBLIGACIONES_ID = "pcContratoObligacionesId";

}

