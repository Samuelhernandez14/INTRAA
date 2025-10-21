package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CrContactosAnexos.class)
public abstract class CrContactosAnexos_ {

	public static volatile SingularAttribute<CrContactosAnexos, Integer> idContactoAnexo;
	public static volatile SingularAttribute<CrContactosAnexos, String> tipoAnexo;
	public static volatile SingularAttribute<CrContactosAnexos, String> rutAnexoOri;
	public static volatile SingularAttribute<CrContactosAnexos, Long> numContacto;
	public static volatile SingularAttribute<CrContactosAnexos, String> rutAnexo;
	public static volatile SingularAttribute<CrContactosAnexos, String> obsAnexo;
	public static volatile SingularAttribute<CrContactosAnexos, CrContactos> idContacto;
	public static volatile SingularAttribute<CrContactosAnexos, MaTiposAnexos> idTipoAnexo;
	public static volatile SingularAttribute<CrContactosAnexos, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<CrContactosAnexos, String> nomUsuario;
	public static volatile SingularAttribute<CrContactosAnexos, String> nomAnexo;
	public static volatile SingularAttribute<CrContactosAnexos, Date> fecAnexo;

	public static final String ID_CONTACTO_ANEXO = "idContactoAnexo";
	public static final String TIPO_ANEXO = "tipoAnexo";
	public static final String RUT_ANEXO_ORI = "rutAnexoOri";
	public static final String NUM_CONTACTO = "numContacto";
	public static final String RUT_ANEXO = "rutAnexo";
	public static final String OBS_ANEXO = "obsAnexo";
	public static final String ID_CONTACTO = "idContacto";
	public static final String ID_TIPO_ANEXO = "idTipoAnexo";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String NOM_USUARIO = "nomUsuario";
	public static final String NOM_ANEXO = "nomAnexo";
	public static final String FEC_ANEXO = "fecAnexo";

}

