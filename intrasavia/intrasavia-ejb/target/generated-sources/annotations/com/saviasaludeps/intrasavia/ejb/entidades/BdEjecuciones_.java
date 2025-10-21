package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(BdEjecuciones.class)
public abstract class BdEjecuciones_ {

	public static volatile SingularAttribute<BdEjecuciones, Integer> tiempoScript2;
	public static volatile SingularAttribute<BdEjecuciones, String> motivo;
	public static volatile SingularAttribute<BdEjecuciones, String> script1;
	public static volatile SingularAttribute<BdEjecuciones, String> usuarioCrea;
	public static volatile SingularAttribute<BdEjecuciones, String> script2;
	public static volatile SingularAttribute<BdEjecuciones, String> terminalCrea;
	public static volatile SingularAttribute<BdEjecuciones, Integer> basesDatosId;
	public static volatile SingularAttribute<BdEjecuciones, String> tiket;
	public static volatile SingularAttribute<BdEjecuciones, Date> fechaHoraCrea;
	public static volatile SingularAttribute<BdEjecuciones, Integer> id;

	public static final String TIEMPO_SCRIPT2 = "tiempoScript2";
	public static final String MOTIVO = "motivo";
	public static final String SCRIPT1 = "script1";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String SCRIPT2 = "script2";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String BASES_DATOS_ID = "basesDatosId";
	public static final String TIKET = "tiket";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";

}

