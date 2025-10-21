package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Modulos.class)
public abstract class Modulos_ {

	public static volatile SingularAttribute<Modulos, String> descripcion;
	public static volatile SingularAttribute<Modulos, String> adicional9Nombre;
	public static volatile SingularAttribute<Modulos, String> privilegios;
	public static volatile SingularAttribute<Modulos, String> tipo;
	public static volatile SingularAttribute<Modulos, String> adicional2Nombre;
	public static volatile SingularAttribute<Modulos, Integer> ambiente;
	public static volatile ListAttribute<Modulos, Permisos> permisosList;
	public static volatile SingularAttribute<Modulos, String> adicional4Nombre;
	public static volatile SingularAttribute<Modulos, String> nombre;
	public static volatile SingularAttribute<Modulos, String> adicional6Nombre;
	public static volatile ListAttribute<Modulos, ModuloManuales> moduloManualesList;
	public static volatile SingularAttribute<Modulos, String> terminalModifica;
	public static volatile SingularAttribute<Modulos, String> usuarioCrea;
	public static volatile SingularAttribute<Modulos, String> terminalCrea;
	public static volatile SingularAttribute<Modulos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Modulos, Integer> id;
	public static volatile SingularAttribute<Modulos, Integer> orden;
	public static volatile SingularAttribute<Modulos, String> adicional10Nombre;
	public static volatile ListAttribute<Modulos, Modulos> modulosList;
	public static volatile SingularAttribute<Modulos, String> adicional1Nombre;
	public static volatile ListAttribute<Modulos, ModuloVersiones> moduloVersionesList;
	public static volatile SingularAttribute<Modulos, String> icono;
	public static volatile SingularAttribute<Modulos, String> adicional3Nombre;
	public static volatile SingularAttribute<Modulos, String> version;
	public static volatile SingularAttribute<Modulos, String> url;
	public static volatile SingularAttribute<Modulos, Date> fechaVersion;
	public static volatile SingularAttribute<Modulos, String> adicional8Nombre;
	public static volatile SingularAttribute<Modulos, String> adicional11Nombre;
	public static volatile SingularAttribute<Modulos, String> adicional7Nombre;
	public static volatile SingularAttribute<Modulos, Modulos> modulosId;
	public static volatile SingularAttribute<Modulos, Date> fechaHoraModifica;
	public static volatile SingularAttribute<Modulos, String> adicional5Nombre;
	public static volatile SingularAttribute<Modulos, String> usuarioModifica;
	public static volatile SingularAttribute<Modulos, Boolean> activo;

	public static final String DESCRIPCION = "descripcion";
	public static final String ADICIONAL9_NOMBRE = "adicional9Nombre";
	public static final String PRIVILEGIOS = "privilegios";
	public static final String TIPO = "tipo";
	public static final String ADICIONAL2_NOMBRE = "adicional2Nombre";
	public static final String AMBIENTE = "ambiente";
	public static final String PERMISOS_LIST = "permisosList";
	public static final String ADICIONAL4_NOMBRE = "adicional4Nombre";
	public static final String NOMBRE = "nombre";
	public static final String ADICIONAL6_NOMBRE = "adicional6Nombre";
	public static final String MODULO_MANUALES_LIST = "moduloManualesList";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String ORDEN = "orden";
	public static final String ADICIONAL10_NOMBRE = "adicional10Nombre";
	public static final String MODULOS_LIST = "modulosList";
	public static final String ADICIONAL1_NOMBRE = "adicional1Nombre";
	public static final String MODULO_VERSIONES_LIST = "moduloVersionesList";
	public static final String ICONO = "icono";
	public static final String ADICIONAL3_NOMBRE = "adicional3Nombre";
	public static final String VERSION = "version";
	public static final String URL = "url";
	public static final String FECHA_VERSION = "fechaVersion";
	public static final String ADICIONAL8_NOMBRE = "adicional8Nombre";
	public static final String ADICIONAL11_NOMBRE = "adicional11Nombre";
	public static final String ADICIONAL7_NOMBRE = "adicional7Nombre";
	public static final String MODULOS_ID = "modulosId";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ADICIONAL5_NOMBRE = "adicional5Nombre";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";

}

