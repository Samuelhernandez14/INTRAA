package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmRevEntregas.class)
public abstract class CmRevEntregas_ {

	public static volatile SingularAttribute<CmRevEntregas, String> usuarioCrea;
	public static volatile SingularAttribute<CmRevEntregas, String> factura;
	public static volatile SingularAttribute<CmRevEntregas, String> terminalCrea;
	public static volatile SingularAttribute<CmRevEntregas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<CmRevEntregas, Integer> entrega;
	public static volatile SingularAttribute<CmRevEntregas, CmRevAutorizaciones> cmRevAutorizacionesId;
	public static volatile SingularAttribute<CmRevEntregas, Integer> id;

	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String FACTURA = "factura";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ENTREGA = "entrega";
	public static final String CM_REV_AUTORIZACIONES_ID = "cmRevAutorizacionesId";
	public static final String ID = "id";

}

