package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AfAfiliadosAnexos.class)
public abstract class AfAfiliadosAnexos_ {

	public static volatile SingularAttribute<AfAfiliadosAnexos, String> rutAnexoOri;
	public static volatile SingularAttribute<AfAfiliadosAnexos, AfAfiliados> idAfiliado;
	public static volatile SingularAttribute<AfAfiliadosAnexos, String> rutAnexo;
	public static volatile SingularAttribute<AfAfiliadosAnexos, String> obsAnexo;
	public static volatile SingularAttribute<AfAfiliadosAnexos, MaTiposAnexos> idTipoAnexo;
	public static volatile SingularAttribute<AfAfiliadosAnexos, String> contratoAfil;
	public static volatile SingularAttribute<AfAfiliadosAnexos, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<AfAfiliadosAnexos, Integer> idAfAfiliadosAnexos;
	public static volatile SingularAttribute<AfAfiliadosAnexos, String> nomAnexo;
	public static volatile SingularAttribute<AfAfiliadosAnexos, Date> fecAnexo;

	public static final String RUT_ANEXO_ORI = "rutAnexoOri";
	public static final String ID_AFILIADO = "idAfiliado";
	public static final String RUT_ANEXO = "rutAnexo";
	public static final String OBS_ANEXO = "obsAnexo";
	public static final String ID_TIPO_ANEXO = "idTipoAnexo";
	public static final String CONTRATO_AFIL = "contratoAfil";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String ID_AF_AFILIADOS_ANEXOS = "idAfAfiliadosAnexos";
	public static final String NOM_ANEXO = "nomAnexo";
	public static final String FEC_ANEXO = "fecAnexo";

}

