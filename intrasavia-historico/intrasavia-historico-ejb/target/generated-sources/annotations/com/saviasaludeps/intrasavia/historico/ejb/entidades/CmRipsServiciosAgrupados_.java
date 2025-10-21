package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmRipsServiciosAgrupados.class)
public abstract class CmRipsServiciosAgrupados_ {

	public static volatile SingularAttribute<CmRipsServiciosAgrupados, Integer> canServicios;
	public static volatile SingularAttribute<CmRipsServiciosAgrupados, MaConceptosRips> idConceptoRips;
	public static volatile SingularAttribute<CmRipsServiciosAgrupados, Long> valUnitario;
	public static volatile SingularAttribute<CmRipsServiciosAgrupados, String> archivoControl;
	public static volatile SingularAttribute<CmRipsServiciosAgrupados, String> numFactura;
	public static volatile SingularAttribute<CmRipsServiciosAgrupados, Integer> idIpsSede;
	public static volatile SingularAttribute<CmRipsServiciosAgrupados, Integer> idRipsServicioAgrupado;
	public static volatile SingularAttribute<CmRipsServiciosAgrupados, Integer> idRipsFactura;
	public static volatile SingularAttribute<CmRipsServiciosAgrupados, String> codHabilitacionSede;
	public static volatile SingularAttribute<CmRipsServiciosAgrupados, Long> valConcepto;

	public static final String CAN_SERVICIOS = "canServicios";
	public static final String ID_CONCEPTO_RIPS = "idConceptoRips";
	public static final String VAL_UNITARIO = "valUnitario";
	public static final String ARCHIVO_CONTROL = "archivoControl";
	public static final String NUM_FACTURA = "numFactura";
	public static final String ID_IPS_SEDE = "idIpsSede";
	public static final String ID_RIPS_SERVICIO_AGRUPADO = "idRipsServicioAgrupado";
	public static final String ID_RIPS_FACTURA = "idRipsFactura";
	public static final String COD_HABILITACION_SEDE = "codHabilitacionSede";
	public static final String VAL_CONCEPTO = "valConcepto";

}

