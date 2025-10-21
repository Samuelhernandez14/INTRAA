package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmCuentasMedicasLog.class)
public abstract class CmCuentasMedicasLog_ {

	public static volatile SingularAttribute<CmCuentasMedicasLog, Integer> idCmCuentaMedicaLog;
	public static volatile SingularAttribute<CmCuentasMedicasLog, Long> numRadica;
	public static volatile SingularAttribute<CmCuentasMedicasLog, String> estAnterior;
	public static volatile SingularAttribute<CmCuentasMedicasLog, String> estNuevo;
	public static volatile SingularAttribute<CmCuentasMedicasLog, String> nomUsuario;
	public static volatile SingularAttribute<CmCuentasMedicasLog, Date> fecModificacion;
	public static volatile SingularAttribute<CmCuentasMedicasLog, CmCuentasMedicas> idCuentaMedica;

	public static final String ID_CM_CUENTA_MEDICA_LOG = "idCmCuentaMedicaLog";
	public static final String NUM_RADICA = "numRadica";
	public static final String EST_ANTERIOR = "estAnterior";
	public static final String EST_NUEVO = "estNuevo";
	public static final String NOM_USUARIO = "nomUsuario";
	public static final String FEC_MODIFICACION = "fecModificacion";
	public static final String ID_CUENTA_MEDICA = "idCuentaMedica";

}

