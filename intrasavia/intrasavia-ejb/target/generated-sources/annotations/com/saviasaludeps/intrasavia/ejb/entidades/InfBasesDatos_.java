package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(InfBasesDatos.class)
public abstract class InfBasesDatos_ {

	public static volatile SingularAttribute<InfBasesDatos, String> terminalModifica;
	public static volatile SingularAttribute<InfBasesDatos, Integer> tipo;
	public static volatile SingularAttribute<InfBasesDatos, String> usuarioCrea;
	public static volatile SingularAttribute<InfBasesDatos, String> terminalCrea;
	public static volatile SingularAttribute<InfBasesDatos, String> cadena;
	public static volatile SingularAttribute<InfBasesDatos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<InfBasesDatos, String> usuario;
	public static volatile SingularAttribute<InfBasesDatos, String> contrasena;
	public static volatile SingularAttribute<InfBasesDatos, Date> fechaHoraModifica;
	public static volatile SingularAttribute<InfBasesDatos, Integer> id;
	public static volatile SingularAttribute<InfBasesDatos, String> nombre;
	public static volatile SingularAttribute<InfBasesDatos, String> usuarioModifica;

	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String TIPO = "tipo";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String CADENA = "cadena";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String USUARIO = "usuario";
	public static final String CONTRASENA = "contrasena";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String NOMBRE = "nombre";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

