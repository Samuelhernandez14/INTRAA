package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Zonas.class)
public abstract class Zonas_ {

	public static volatile SingularAttribute<Zonas, String> descripcion;
	public static volatile ListAttribute<Zonas, Usuarios> usuariosList;
	public static volatile SingularAttribute<Zonas, Empresas> empresasId;
	public static volatile SingularAttribute<Zonas, String> nombre;
	public static volatile SingularAttribute<Zonas, Sedes> sedesId;
	public static volatile ListAttribute<Zonas, InformesZonas> informesZonasList;
	public static volatile SingularAttribute<Zonas, String> terminalModifica;
	public static volatile SingularAttribute<Zonas, String> usuarioCrea;
	public static volatile SingularAttribute<Zonas, String> terminalCrea;
	public static volatile SingularAttribute<Zonas, String> usuariosId;
	public static volatile SingularAttribute<Zonas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Zonas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<Zonas, Integer> id;
	public static volatile SingularAttribute<Zonas, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String USUARIOS_LIST = "usuariosList";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String NOMBRE = "nombre";
	public static final String SEDES_ID = "sedesId";
	public static final String INFORMES_ZONAS_LIST = "informesZonasList";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String USUARIOS_ID = "usuariosId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

