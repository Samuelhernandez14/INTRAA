package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Sedes.class)
public abstract class Sedes_ {

	public static volatile SingularAttribute<Sedes, String> descripcion;
	public static volatile ListAttribute<Sedes, Zonas> zonasList;
	public static volatile SingularAttribute<Sedes, Empresas> empresasId;
	public static volatile SingularAttribute<Sedes, Ubicaciones> ubicacionesId;
	public static volatile SingularAttribute<Sedes, String> direccion;
	public static volatile SingularAttribute<Sedes, String> nombre;
	public static volatile SingularAttribute<Sedes, String> terminalModifica;
	public static volatile SingularAttribute<Sedes, String> usuarioCrea;
	public static volatile SingularAttribute<Sedes, String> terminalCrea;
	public static volatile SingularAttribute<Sedes, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Sedes, Date> fechaHoraModifica;
	public static volatile SingularAttribute<Sedes, Integer> id;
	public static volatile SingularAttribute<Sedes, String> telefono;
	public static volatile SingularAttribute<Sedes, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String ZONAS_LIST = "zonasList";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String UBICACIONES_ID = "ubicacionesId";
	public static final String DIRECCION = "direccion";
	public static final String NOMBRE = "nombre";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String TELEFONO = "telefono";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

