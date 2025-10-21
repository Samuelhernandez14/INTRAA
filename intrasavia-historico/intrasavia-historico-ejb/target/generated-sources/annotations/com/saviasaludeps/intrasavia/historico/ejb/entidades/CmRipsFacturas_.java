package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmRipsFacturas.class)
public abstract class CmRipsFacturas_ {

	public static volatile SingularAttribute<CmRipsFacturas, Long> valDescuento;
	public static volatile ListAttribute<CmRipsFacturas, CmRipsRecienNacidos> cmRipsRecienNacidosList;
	public static volatile SingularAttribute<CmRipsFacturas, String> tipoIdentificacion;
	public static volatile ListAttribute<CmRipsFacturas, CmRipsMedicamentos> cmRipsMedicamentosList;
	public static volatile SingularAttribute<CmRipsFacturas, String> numFactura;
	public static volatile SingularAttribute<CmRipsFacturas, String> archivoControl;
	public static volatile SingularAttribute<CmRipsFacturas, Integer> idIpsSede;
	public static volatile SingularAttribute<CmRipsFacturas, String> razonSocial;
	public static volatile SingularAttribute<CmRipsFacturas, String> nit;
	public static volatile SingularAttribute<CmRipsFacturas, Long> valAPagar;
	public static volatile SingularAttribute<CmRipsFacturas, Date> fecFinal;
	public static volatile SingularAttribute<CmRipsFacturas, String> codHabilitacionSede;
	public static volatile SingularAttribute<CmRipsFacturas, String> codHabilitacionIps;
	public static volatile SingularAttribute<CmRipsFacturas, String> numPoliza;
	public static volatile ListAttribute<CmRipsFacturas, CmRipsControl> cmRipsControlList;
	public static volatile SingularAttribute<CmRipsFacturas, Long> valComision;
	public static volatile ListAttribute<CmRipsFacturas, CmRipsUrgencias> cmRipsUrgenciasList;
	public static volatile SingularAttribute<CmRipsFacturas, Long> valCopago;
	public static volatile SingularAttribute<CmRipsFacturas, String> contrato;
	public static volatile SingularAttribute<CmRipsFacturas, String> codEps;
	public static volatile SingularAttribute<CmRipsFacturas, CmCuentasMedicas> idCuentaMedica;
	public static volatile SingularAttribute<CmRipsFacturas, Date> fecFactura;
	public static volatile SingularAttribute<CmRipsFacturas, String> nomAdministradora;
	public static volatile ListAttribute<CmRipsFacturas, CmRipsProcedimientos> cmRipsProcedimientosList;
	public static volatile SingularAttribute<CmRipsFacturas, Integer> idRipsFactura;
	public static volatile SingularAttribute<CmRipsFacturas, Date> fecInicio;
	public static volatile SingularAttribute<CmRipsFacturas, String> planBeneficios;

	public static final String VAL_DESCUENTO = "valDescuento";
	public static final String CM_RIPS_RECIEN_NACIDOS_LIST = "cmRipsRecienNacidosList";
	public static final String TIPO_IDENTIFICACION = "tipoIdentificacion";
	public static final String CM_RIPS_MEDICAMENTOS_LIST = "cmRipsMedicamentosList";
	public static final String NUM_FACTURA = "numFactura";
	public static final String ARCHIVO_CONTROL = "archivoControl";
	public static final String ID_IPS_SEDE = "idIpsSede";
	public static final String RAZON_SOCIAL = "razonSocial";
	public static final String NIT = "nit";
	public static final String VAL_APAGAR = "valAPagar";
	public static final String FEC_FINAL = "fecFinal";
	public static final String COD_HABILITACION_SEDE = "codHabilitacionSede";
	public static final String COD_HABILITACION_IPS = "codHabilitacionIps";
	public static final String NUM_POLIZA = "numPoliza";
	public static final String CM_RIPS_CONTROL_LIST = "cmRipsControlList";
	public static final String VAL_COMISION = "valComision";
	public static final String CM_RIPS_URGENCIAS_LIST = "cmRipsUrgenciasList";
	public static final String VAL_COPAGO = "valCopago";
	public static final String CONTRATO = "contrato";
	public static final String COD_EPS = "codEps";
	public static final String ID_CUENTA_MEDICA = "idCuentaMedica";
	public static final String FEC_FACTURA = "fecFactura";
	public static final String NOM_ADMINISTRADORA = "nomAdministradora";
	public static final String CM_RIPS_PROCEDIMIENTOS_LIST = "cmRipsProcedimientosList";
	public static final String ID_RIPS_FACTURA = "idRipsFactura";
	public static final String FEC_INICIO = "fecInicio";
	public static final String PLAN_BENEFICIOS = "planBeneficios";

}

