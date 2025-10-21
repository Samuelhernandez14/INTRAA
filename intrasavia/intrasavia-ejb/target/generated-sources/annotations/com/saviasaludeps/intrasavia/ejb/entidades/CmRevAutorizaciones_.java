package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmRevAutorizaciones.class)
public abstract class CmRevAutorizaciones_ {

	public static volatile SingularAttribute<CmRevAutorizaciones, String> afiliadoNombresApellidos;
	public static volatile SingularAttribute<CmRevAutorizaciones, String> ipsNit;
	public static volatile SingularAttribute<CmRevAutorizaciones, String> ubicacion;
	public static volatile SingularAttribute<CmRevAutorizaciones, Date> fechaSolicitud;
	public static volatile SingularAttribute<CmRevAutorizaciones, String> causa;
	public static volatile SingularAttribute<CmRevAutorizaciones, String> afiliadoTipoDocumento;
	public static volatile ListAttribute<CmRevAutorizaciones, CmRevEntregas> cmRevEntregasList;
	public static volatile SingularAttribute<CmRevAutorizaciones, String> ipsTipoContrato;
	public static volatile SingularAttribute<CmRevAutorizaciones, Integer> cantidadRecibida;
	public static volatile SingularAttribute<CmRevAutorizaciones, String> ipsRazonSocial;
	public static volatile SingularAttribute<CmRevAutorizaciones, String> ipsHabilitacion;
	public static volatile SingularAttribute<CmRevAutorizaciones, String> ipsContrato;
	public static volatile SingularAttribute<CmRevAutorizaciones, String> diagnostico;
	public static volatile SingularAttribute<CmRevAutorizaciones, String> ipsSede;
	public static volatile SingularAttribute<CmRevAutorizaciones, String> ambito;
	public static volatile SingularAttribute<CmRevAutorizaciones, Integer> id;
	public static volatile SingularAttribute<CmRevAutorizaciones, String> nua;
	public static volatile ListAttribute<CmRevAutorizaciones, CmRevTecnologias> cmRevTecnologiasList;
	public static volatile SingularAttribute<CmRevAutorizaciones, String> afiliadoDocumento;
	public static volatile SingularAttribute<CmRevAutorizaciones, Integer> cantidadPermitida;
	public static volatile SingularAttribute<CmRevAutorizaciones, String> regimen;
	public static volatile SingularAttribute<CmRevAutorizaciones, Date> fechaAutorizacion;

	public static final String AFILIADO_NOMBRES_APELLIDOS = "afiliadoNombresApellidos";
	public static final String IPS_NIT = "ipsNit";
	public static final String UBICACION = "ubicacion";
	public static final String FECHA_SOLICITUD = "fechaSolicitud";
	public static final String CAUSA = "causa";
	public static final String AFILIADO_TIPO_DOCUMENTO = "afiliadoTipoDocumento";
	public static final String CM_REV_ENTREGAS_LIST = "cmRevEntregasList";
	public static final String IPS_TIPO_CONTRATO = "ipsTipoContrato";
	public static final String CANTIDAD_RECIBIDA = "cantidadRecibida";
	public static final String IPS_RAZON_SOCIAL = "ipsRazonSocial";
	public static final String IPS_HABILITACION = "ipsHabilitacion";
	public static final String IPS_CONTRATO = "ipsContrato";
	public static final String DIAGNOSTICO = "diagnostico";
	public static final String IPS_SEDE = "ipsSede";
	public static final String AMBITO = "ambito";
	public static final String ID = "id";
	public static final String NUA = "nua";
	public static final String CM_REV_TECNOLOGIAS_LIST = "cmRevTecnologiasList";
	public static final String AFILIADO_DOCUMENTO = "afiliadoDocumento";
	public static final String CANTIDAD_PERMITIDA = "cantidadPermitida";
	public static final String REGIMEN = "regimen";
	public static final String FECHA_AUTORIZACION = "fechaAutorizacion";

}

