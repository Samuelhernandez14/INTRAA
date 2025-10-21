package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(SistemaModulos.class)
public abstract class SistemaModulos_ {

	public static volatile SingularAttribute<SistemaModulos, String> descripcion;
	public static volatile SingularAttribute<SistemaModulos, String> terminalModifica;
	public static volatile SingularAttribute<SistemaModulos, String> usuarioCrea;
	public static volatile SingularAttribute<SistemaModulos, String> terminalCrea;
	public static volatile SingularAttribute<SistemaModulos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<SistemaModulos, Date> fechaHoraModifica;
	public static volatile SingularAttribute<SistemaModulos, Integer> id;
	public static volatile SingularAttribute<SistemaModulos, Personas> personasId;
	public static volatile SingularAttribute<SistemaModulos, Sistemas> sistemasId;
	public static volatile SingularAttribute<SistemaModulos, String> nombre;
	public static volatile SingularAttribute<SistemaModulos, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String SISTEMAS_ID = "sistemasId";
	public static final String NOMBRE = "nombre";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

