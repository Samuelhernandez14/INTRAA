package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AuAnexo4Anexos.class)
public abstract class AuAnexo4Anexos_ {

	public static volatile SingularAttribute<AuAnexo4Anexos, String> numAutorizacion;
	public static volatile SingularAttribute<AuAnexo4Anexos, AuAnexo4> idAnexo4;
	public static volatile SingularAttribute<AuAnexo4Anexos, String> rutAnexoOri;
	public static volatile SingularAttribute<AuAnexo4Anexos, String> rutAnexo;
	public static volatile SingularAttribute<AuAnexo4Anexos, String> obsAnexo;
	public static volatile SingularAttribute<AuAnexo4Anexos, MaTiposAnexos> idTipoAnexo;
	public static volatile SingularAttribute<AuAnexo4Anexos, Integer> idAnexo4Anexo;
	public static volatile SingularAttribute<AuAnexo4Anexos, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<AuAnexo4Anexos, String> nomAnexo;
	public static volatile SingularAttribute<AuAnexo4Anexos, Date> fecAnexo;

	public static final String NUM_AUTORIZACION = "numAutorizacion";
	public static final String ID_ANEXO4 = "idAnexo4";
	public static final String RUT_ANEXO_ORI = "rutAnexoOri";
	public static final String RUT_ANEXO = "rutAnexo";
	public static final String OBS_ANEXO = "obsAnexo";
	public static final String ID_TIPO_ANEXO = "idTipoAnexo";
	public static final String ID_ANEXO4_ANEXO = "idAnexo4Anexo";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String NOM_ANEXO = "nomAnexo";
	public static final String FEC_ANEXO = "fecAnexo";

}

