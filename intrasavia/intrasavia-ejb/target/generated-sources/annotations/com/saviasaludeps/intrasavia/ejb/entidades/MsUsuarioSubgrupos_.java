package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MsUsuarioSubgrupos.class)
public abstract class MsUsuarioSubgrupos_ {

	public static volatile SingularAttribute<MsUsuarioSubgrupos, Integer> maeGrupoId;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, String> maeSubGrupoCodigo;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, String> maeSubGrupoValor;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, String> maeGrupoValor;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, String> usuarioElimina;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, GnUsuarios> gnUsuariosId;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, Integer> maeSubGrupoId;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, String> terminalModifica;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, String> usuarioCrea;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, String> terminalElimina;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, String> terminalCrea;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, Date> fechaHoraElimina;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, Date> fechaHoraModifica;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, Integer> id;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, String> maeGrupoCodigo;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, String> usuarioModifica;
	public static volatile SingularAttribute<MsUsuarioSubgrupos, Boolean> activo;

	public static final String MAE_GRUPO_ID = "maeGrupoId";
	public static final String MAE_SUB_GRUPO_CODIGO = "maeSubGrupoCodigo";
	public static final String MAE_SUB_GRUPO_VALOR = "maeSubGrupoValor";
	public static final String MAE_GRUPO_VALOR = "maeGrupoValor";
	public static final String USUARIO_ELIMINA = "usuarioElimina";
	public static final String GN_USUARIOS_ID = "gnUsuariosId";
	public static final String MAE_SUB_GRUPO_ID = "maeSubGrupoId";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_ELIMINA = "terminalElimina";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_ELIMINA = "fechaHoraElimina";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String MAE_GRUPO_CODIGO = "maeGrupoCodigo";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";

}

