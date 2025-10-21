package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PeProgramas.class)
public abstract class PeProgramas_ {

	public static volatile SingularAttribute<PeProgramas, Integer> tipo;
	public static volatile SingularAttribute<PeProgramas, String> descripcionPrograma;
	public static volatile ListAttribute<PeProgramas, PeAfiliadosProgramas> peAfiliadosProgramasList;
	public static volatile ListAttribute<PeProgramas, PeUsuariosProgramas> peUsuariosProgramasList;
	public static volatile SingularAttribute<PeProgramas, String> terminalModifica;
	public static volatile SingularAttribute<PeProgramas, String> usuarioCrea;
	public static volatile SingularAttribute<PeProgramas, String> terminalCrea;
	public static volatile SingularAttribute<PeProgramas, String> codigoPrograma;
	public static volatile SingularAttribute<PeProgramas, Usuarios> usuariosId;
	public static volatile SingularAttribute<PeProgramas, Date> fechaHoraCrea;
	public static volatile ListAttribute<PeProgramas, PeIpsProgramas> peIpsProgramasList;
	public static volatile SingularAttribute<PeProgramas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<PeProgramas, Integer> id;
	public static volatile SingularAttribute<PeProgramas, String> usuarioModifica;
	public static volatile SingularAttribute<PeProgramas, Boolean> activo;

	public static final String TIPO = "tipo";
	public static final String DESCRIPCION_PROGRAMA = "descripcionPrograma";
	public static final String PE_AFILIADOS_PROGRAMAS_LIST = "peAfiliadosProgramasList";
	public static final String PE_USUARIOS_PROGRAMAS_LIST = "peUsuariosProgramasList";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String CODIGO_PROGRAMA = "codigoPrograma";
	public static final String USUARIOS_ID = "usuariosId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String PE_IPS_PROGRAMAS_LIST = "peIpsProgramasList";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";

}

