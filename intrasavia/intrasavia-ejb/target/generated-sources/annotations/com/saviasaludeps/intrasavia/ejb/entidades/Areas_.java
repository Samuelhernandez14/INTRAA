package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Areas.class)
public abstract class Areas_ {

	public static volatile SingularAttribute<Areas, String> descripcion;
	public static volatile SingularAttribute<Areas, Areas> areasId;
	public static volatile SingularAttribute<Areas, Empresas> empresasId;
	public static volatile ListAttribute<Areas, Areas> areasList;
	public static volatile SingularAttribute<Areas, Integer> maeTipoArea;
	public static volatile SingularAttribute<Areas, String> nombre;
	public static volatile SingularAttribute<Areas, String> terminalModifica;
	public static volatile SingularAttribute<Areas, String> usuarioCrea;
	public static volatile ListAttribute<Areas, Proyectos> proyectosList;
	public static volatile SingularAttribute<Areas, String> terminalCrea;
	public static volatile ListAttribute<Areas, Personas> personasList;
	public static volatile SingularAttribute<Areas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Areas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<Areas, Integer> id;
	public static volatile SingularAttribute<Areas, Personas> personasId;
	public static volatile SingularAttribute<Areas, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String AREAS_ID = "areasId";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String AREAS_LIST = "areasList";
	public static final String MAE_TIPO_AREA = "maeTipoArea";
	public static final String NOMBRE = "nombre";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PROYECTOS_LIST = "proyectosList";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String PERSONAS_LIST = "personasList";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

