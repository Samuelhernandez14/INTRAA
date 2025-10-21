package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Campos.class)
public abstract class Campos_ {

	public static volatile SingularAttribute<Campos, String> prefijo;
	public static volatile SingularAttribute<Campos, Integer> operacion;
	public static volatile SingularAttribute<Campos, String> nombre;
	public static volatile SingularAttribute<Campos, String> terminalModifica;
	public static volatile SingularAttribute<Campos, String> usuarioCrea;
	public static volatile SingularAttribute<Campos, String> terminalCrea;
	public static volatile SingularAttribute<Campos, Informes> informesId;
	public static volatile SingularAttribute<Campos, String> alias;
	public static volatile SingularAttribute<Campos, String> visual;
	public static volatile SingularAttribute<Campos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Campos, Date> fechaHoraModifica;
	public static volatile SingularAttribute<Campos, Integer> id;
	public static volatile SingularAttribute<Campos, Integer> orden;
	public static volatile SingularAttribute<Campos, Integer> tipoDato;
	public static volatile SingularAttribute<Campos, String> valorConsulta;
	public static volatile SingularAttribute<Campos, String> usuarioModifica;
	public static volatile SingularAttribute<Campos, Boolean> activo;

	public static final String PREFIJO = "prefijo";
	public static final String OPERACION = "operacion";
	public static final String NOMBRE = "nombre";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String INFORMES_ID = "informesId";
	public static final String ALIAS = "alias";
	public static final String VISUAL = "visual";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String ORDEN = "orden";
	public static final String TIPO_DATO = "tipoDato";
	public static final String VALOR_CONSULTA = "valorConsulta";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";

}

