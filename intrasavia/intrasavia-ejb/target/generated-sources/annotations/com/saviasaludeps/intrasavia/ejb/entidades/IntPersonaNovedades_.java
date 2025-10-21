package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(IntPersonaNovedades.class)
public abstract class IntPersonaNovedades_ {

	public static volatile SingularAttribute<IntPersonaNovedades, String> terminalModifica;
	public static volatile SingularAttribute<IntPersonaNovedades, String> usuarioCrea;
	public static volatile SingularAttribute<IntPersonaNovedades, Date> fechaHasta;
	public static volatile SingularAttribute<IntPersonaNovedades, Integer> maeEstado;
	public static volatile SingularAttribute<IntPersonaNovedades, Date> fechaDesde;
	public static volatile SingularAttribute<IntPersonaNovedades, String> terminalCrea;
	public static volatile SingularAttribute<IntPersonaNovedades, Date> fechaHoraCrea;
	public static volatile SingularAttribute<IntPersonaNovedades, Date> fechaHoraModifica;
	public static volatile SingularAttribute<IntPersonaNovedades, Integer> id;
	public static volatile SingularAttribute<IntPersonaNovedades, IntPersonas> personasId;
	public static volatile SingularAttribute<IntPersonaNovedades, String> usuarioModifica;

	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String FECHA_HASTA = "fechaHasta";
	public static final String MAE_ESTADO = "maeEstado";
	public static final String FECHA_DESDE = "fechaDesde";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

