package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PcContratoSupervisiones.class)
public abstract class PcContratoSupervisiones_ {

	public static volatile SingularAttribute<PcContratoSupervisiones, String> descripcion;
	public static volatile ListAttribute<PcContratoSupervisiones, PcContratoSupervisionObligaciones> pcContratoSupervisionObligacionesList;
	public static volatile SingularAttribute<PcContratoSupervisiones, Date> periodo;
	public static volatile SingularAttribute<PcContratoSupervisiones, String> terminalModifica;
	public static volatile SingularAttribute<PcContratoSupervisiones, String> usuarioCrea;
	public static volatile SingularAttribute<PcContratoSupervisiones, PcContratos> pcContratosId;
	public static volatile SingularAttribute<PcContratoSupervisiones, String> terminalCrea;
	public static volatile SingularAttribute<PcContratoSupervisiones, String> adjunto;
	public static volatile SingularAttribute<PcContratoSupervisiones, Date> fechaHoraCrea;
	public static volatile SingularAttribute<PcContratoSupervisiones, Date> fechaHoraModifica;
	public static volatile SingularAttribute<PcContratoSupervisiones, Integer> id;
	public static volatile SingularAttribute<PcContratoSupervisiones, Personas> personasId;
	public static volatile SingularAttribute<PcContratoSupervisiones, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String PC_CONTRATO_SUPERVISION_OBLIGACIONES_LIST = "pcContratoSupervisionObligacionesList";
	public static final String PERIODO = "periodo";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PC_CONTRATOS_ID = "pcContratosId";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String ADJUNTO = "adjunto";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

