package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ModuloManuales.class)
public abstract class ModuloManuales_ {

	public static volatile SingularAttribute<ModuloManuales, String> descripcion;
	public static volatile SingularAttribute<ModuloManuales, Boolean> actual;
	public static volatile SingularAttribute<ModuloManuales, String> usuarioCrea;
	public static volatile SingularAttribute<ModuloManuales, String> archivo;
	public static volatile SingularAttribute<ModuloManuales, String> ruta;
	public static volatile SingularAttribute<ModuloManuales, String> terminalCrea;
	public static volatile SingularAttribute<ModuloManuales, Date> fechaHoraCrea;
	public static volatile SingularAttribute<ModuloManuales, Modulos> modulosId;
	public static volatile SingularAttribute<ModuloManuales, Integer> id;
	public static volatile SingularAttribute<ModuloManuales, String> version;
	public static volatile SingularAttribute<ModuloManuales, String> nombre;
	public static volatile SingularAttribute<ModuloManuales, Date> fechaVersion;

	public static final String DESCRIPCION = "descripcion";
	public static final String ACTUAL = "actual";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String ARCHIVO = "archivo";
	public static final String RUTA = "ruta";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String MODULOS_ID = "modulosId";
	public static final String ID = "id";
	public static final String VERSION = "version";
	public static final String NOMBRE = "nombre";
	public static final String FECHA_VERSION = "fechaVersion";

}

