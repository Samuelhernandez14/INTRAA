package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(DailyRegistros.class)
public abstract class DailyRegistros_ {

	public static volatile SingularAttribute<DailyRegistros, DailyDias> dailyDiasId;
	public static volatile SingularAttribute<DailyRegistros, String> terminalModifica;
	public static volatile SingularAttribute<DailyRegistros, Integer> tipo;
	public static volatile SingularAttribute<DailyRegistros, String> usuarioCrea;
	public static volatile SingularAttribute<DailyRegistros, Integer> hice;
	public static volatile SingularAttribute<DailyRegistros, String> terminalCrea;
	public static volatile SingularAttribute<DailyRegistros, String> impedimento;
	public static volatile SingularAttribute<DailyRegistros, Date> fechaHoraCrea;
	public static volatile SingularAttribute<DailyRegistros, Integer> id;
	public static volatile SingularAttribute<DailyRegistros, Integer> hace;
	public static volatile SingularAttribute<DailyRegistros, String> usuarioModifica;
	public static volatile SingularAttribute<DailyRegistros, GnUsuarios> gnUsuariosId;

	public static final String DAILY_DIAS_ID = "dailyDiasId";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String TIPO = "tipo";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String HICE = "hice";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String IMPEDIMENTO = "impedimento";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String HACE = "hace";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String GN_USUARIOS_ID = "gnUsuariosId";

}

