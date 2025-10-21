package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmCuentasMedicasLote.class)
public abstract class CmCuentasMedicasLote_ {

	public static volatile SingularAttribute<CmCuentasMedicasLote, String> obsLoteCuentaMedica;
	public static volatile SingularAttribute<CmCuentasMedicasLote, BigDecimal> valorGlosaRadicada;
	public static volatile SingularAttribute<CmCuentasMedicasLote, BigInteger> numRadica;
	public static volatile SingularAttribute<CmCuentasMedicasLote, Date> fecLote;
	public static volatile SingularAttribute<CmCuentasMedicasLote, Long> lote;
	public static volatile SingularAttribute<CmCuentasMedicasLote, MaUsuariosSistema> idUsuario;
	public static volatile SingularAttribute<CmCuentasMedicasLote, Date> fecRadicacionGlosa;
	public static volatile SingularAttribute<CmCuentasMedicasLote, String> nomUsuario;
	public static volatile SingularAttribute<CmCuentasMedicasLote, String> documentoRespuestaGlosa;
	public static volatile SingularAttribute<CmCuentasMedicasLote, Integer> idLoteCuentaMedica;
	public static volatile SingularAttribute<CmCuentasMedicasLote, String> regimen;
	public static volatile SingularAttribute<CmCuentasMedicasLote, String> usuarioRadicaRespuestaGlosa;

	public static final String OBS_LOTE_CUENTA_MEDICA = "obsLoteCuentaMedica";
	public static final String VALOR_GLOSA_RADICADA = "valorGlosaRadicada";
	public static final String NUM_RADICA = "numRadica";
	public static final String FEC_LOTE = "fecLote";
	public static final String LOTE = "lote";
	public static final String ID_USUARIO = "idUsuario";
	public static final String FEC_RADICACION_GLOSA = "fecRadicacionGlosa";
	public static final String NOM_USUARIO = "nomUsuario";
	public static final String DOCUMENTO_RESPUESTA_GLOSA = "documentoRespuestaGlosa";
	public static final String ID_LOTE_CUENTA_MEDICA = "idLoteCuentaMedica";
	public static final String REGIMEN = "regimen";
	public static final String USUARIO_RADICA_RESPUESTA_GLOSA = "usuarioRadicaRespuestaGlosa";

}

