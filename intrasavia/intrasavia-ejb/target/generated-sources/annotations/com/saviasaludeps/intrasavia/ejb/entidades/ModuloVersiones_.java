package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ModuloVersiones.class)
public abstract class ModuloVersiones_ {

	public static volatile SingularAttribute<ModuloVersiones, String> descripcion;
	public static volatile SingularAttribute<ModuloVersiones, String> usuarioCrea;
	public static volatile SingularAttribute<ModuloVersiones, String> terminalCrea;
	public static volatile SingularAttribute<ModuloVersiones, Date> fechaHoraCrea;
	public static volatile SingularAttribute<ModuloVersiones, Modulos> modulosId;
	public static volatile SingularAttribute<ModuloVersiones, Integer> id;
	public static volatile SingularAttribute<ModuloVersiones, String> version;
	public static volatile SingularAttribute<ModuloVersiones, Date> fechaVersion;

	public static final String DESCRIPCION = "descripcion";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String MODULOS_ID = "modulosId";
	public static final String ID = "id";
	public static final String VERSION = "version";
	public static final String FECHA_VERSION = "fechaVersion";

}

