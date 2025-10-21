package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MsHorarios.class)
public abstract class MsHorarios_ {

	public static volatile SingularAttribute<MsHorarios, Date> horaHasta;
	public static volatile SingularAttribute<MsHorarios, Date> usuarioCrea;
	public static volatile SingularAttribute<MsHorarios, Date> horaDesde;
	public static volatile SingularAttribute<MsHorarios, String> terminalCrea;
	public static volatile SingularAttribute<MsHorarios, String> fechaHoraCrea;
	public static volatile SingularAttribute<MsHorarios, Integer> id;
	public static volatile SingularAttribute<MsHorarios, String> nombre;
	public static volatile SingularAttribute<MsHorarios, Character> dia;

	public static final String HORA_HASTA = "horaHasta";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String HORA_DESDE = "horaDesde";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String NOMBRE = "nombre";
	public static final String DIA = "dia";

}

