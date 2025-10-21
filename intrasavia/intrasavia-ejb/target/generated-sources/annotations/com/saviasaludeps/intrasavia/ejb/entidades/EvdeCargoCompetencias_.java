package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(EvdeCargoCompetencias.class)
public abstract class EvdeCargoCompetencias_ {

	public static volatile SingularAttribute<EvdeCargoCompetencias, Integer> maeTipoCargo;
	public static volatile SingularAttribute<EvdeCargoCompetencias, String> usuarioCrea;
	public static volatile SingularAttribute<EvdeCargoCompetencias, EvdeCompetencias> evdeCompetenciasId;
	public static volatile SingularAttribute<EvdeCargoCompetencias, String> terminalCrea;
	public static volatile SingularAttribute<EvdeCargoCompetencias, Date> fechaHoraCrea;
	public static volatile SingularAttribute<EvdeCargoCompetencias, Integer> id;

	public static final String MAE_TIPO_CARGO = "maeTipoCargo";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String EVDE_COMPETENCIAS_ID = "evdeCompetenciasId";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";

}

