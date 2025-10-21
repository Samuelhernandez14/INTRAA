package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Maestros.class)
public abstract class Maestros_ {

	public static volatile SingularAttribute<Maestros, String> descripcion;
	public static volatile SingularAttribute<Maestros, String> tipo;
	public static volatile SingularAttribute<Maestros, String> valor;
	public static volatile SingularAttribute<Maestros, MaestroAcciones> maestroAccionesId;
	public static volatile SingularAttribute<Maestros, String> nombre;
	public static volatile SingularAttribute<Maestros, String> terminalModifica;
	public static volatile ListAttribute<Maestros, Maestros> maestrosList;
	public static volatile SingularAttribute<Maestros, String> usuarioCrea;
	public static volatile SingularAttribute<Maestros, String> terminalCrea;
	public static volatile SingularAttribute<Maestros, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Maestros, Date> fechaHoraModifica;
	public static volatile SingularAttribute<Maestros, Integer> id;
	public static volatile SingularAttribute<Maestros, Integer> orden;
	public static volatile SingularAttribute<Maestros, Maestros> maestrosId;
	public static volatile SingularAttribute<Maestros, String> usuarioModifica;
	public static volatile SingularAttribute<Maestros, Boolean> activo;

	public static final String DESCRIPCION = "descripcion";
	public static final String TIPO = "tipo";
	public static final String VALOR = "valor";
	public static final String MAESTRO_ACCIONES_ID = "maestroAccionesId";
	public static final String NOMBRE = "nombre";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String MAESTROS_LIST = "maestrosList";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String ORDEN = "orden";
	public static final String MAESTROS_ID = "maestrosId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";

}

