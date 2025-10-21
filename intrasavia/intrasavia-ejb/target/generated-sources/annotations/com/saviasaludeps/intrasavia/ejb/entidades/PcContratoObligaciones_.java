package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PcContratoObligaciones.class)
public abstract class PcContratoObligaciones_ {

	public static volatile SingularAttribute<PcContratoObligaciones, String> descripcion;
	public static volatile SingularAttribute<PcContratoObligaciones, String> terminalModifica;
	public static volatile SingularAttribute<PcContratoObligaciones, String> usuarioCrea;
	public static volatile ListAttribute<PcContratoObligaciones, PcContratoSupervisionObligaciones> pcContratoSupervisionObligacionesList;
	public static volatile SingularAttribute<PcContratoObligaciones, PcContratos> pcContratosId;
	public static volatile SingularAttribute<PcContratoObligaciones, String> terminalCrea;
	public static volatile SingularAttribute<PcContratoObligaciones, Date> fechaHoraCrea;
	public static volatile SingularAttribute<PcContratoObligaciones, Date> fechaHoraModifica;
	public static volatile SingularAttribute<PcContratoObligaciones, Integer> id;
	public static volatile SingularAttribute<PcContratoObligaciones, String> nombre;
	public static volatile SingularAttribute<PcContratoObligaciones, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PC_CONTRATO_SUPERVISION_OBLIGACIONES_LIST = "pcContratoSupervisionObligacionesList";
	public static final String PC_CONTRATOS_ID = "pcContratosId";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String NOMBRE = "nombre";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

