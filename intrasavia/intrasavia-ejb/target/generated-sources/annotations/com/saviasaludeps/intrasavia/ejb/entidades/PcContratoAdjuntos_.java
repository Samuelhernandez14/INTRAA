package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PcContratoAdjuntos.class)
public abstract class PcContratoAdjuntos_ {

	public static volatile SingularAttribute<PcContratoAdjuntos, String> usuarioCrea;
	public static volatile SingularAttribute<PcContratoAdjuntos, PcContratos> pcContratosId;
	public static volatile SingularAttribute<PcContratoAdjuntos, String> terminalCrea;
	public static volatile SingularAttribute<PcContratoAdjuntos, String> adjunto;
	public static volatile SingularAttribute<PcContratoAdjuntos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<PcContratoAdjuntos, Integer> id;
	public static volatile SingularAttribute<PcContratoAdjuntos, Integer> tipoAdjunto;

	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PC_CONTRATOS_ID = "pcContratosId";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String ADJUNTO = "adjunto";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String TIPO_ADJUNTO = "tipoAdjunto";

}

