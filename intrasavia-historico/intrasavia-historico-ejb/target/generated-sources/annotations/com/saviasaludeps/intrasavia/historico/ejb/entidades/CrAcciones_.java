package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigInteger;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CrAcciones.class)
public abstract class CrAcciones_ {

	public static volatile SingularAttribute<CrAcciones, String> otraIps;
	public static volatile SingularAttribute<CrAcciones, String> celularQuienAceptaRemision;
	public static volatile SingularAttribute<CrAcciones, String> cargoQuienRecibePaciente;
	public static volatile SingularAttribute<CrAcciones, String> celularQuienRecibePaciente;
	public static volatile SingularAttribute<CrAcciones, CoIpsSedes> idIpsSede;
	public static volatile SingularAttribute<CrAcciones, String> motivoCancelacion;
	public static volatile SingularAttribute<CrAcciones, String> codEspecialidad;
	public static volatile SingularAttribute<CrAcciones, String> nomUsuarioAccion;
	public static volatile SingularAttribute<CrAcciones, String> remitido;
	public static volatile SingularAttribute<CrAcciones, String> cargoQuienAceptaRemision;
	public static volatile SingularAttribute<CrAcciones, String> estadoRemision;
	public static volatile SingularAttribute<CrAcciones, Date> fecIngreso;
	public static volatile SingularAttribute<CrAcciones, String> codHabilitacionSede;
	public static volatile SingularAttribute<CrAcciones, String> obsAccion;
	public static volatile SingularAttribute<CrAcciones, String> codMunicipioReporte;
	public static volatile SingularAttribute<CrAcciones, Date> fecLlegadaIps;
	public static volatile SingularAttribute<CrAcciones, String> telefonoQuienAceptaRemision;
	public static volatile SingularAttribute<CrAcciones, String> motivoCierre;
	public static volatile SingularAttribute<CrAcciones, CrContactos> idContacto;
	public static volatile SingularAttribute<CrAcciones, MaMunicipios> idMunicipio;
	public static volatile SingularAttribute<CrAcciones, String> telefonoQuienRecibePaciente;
	public static volatile SingularAttribute<CrAcciones, String> nomQuienRecibePaciente;
	public static volatile SingularAttribute<CrAcciones, Integer> idAccion;
	public static volatile SingularAttribute<CrAcciones, BigInteger> numContacto;
	public static volatile SingularAttribute<CrAcciones, String> medico;
	public static volatile SingularAttribute<CrAcciones, Date> fecAccion;
	public static volatile SingularAttribute<CrAcciones, String> respuesta;
	public static volatile SingularAttribute<CrAcciones, MaEspecialidades> idEspecialidad;

	public static final String OTRA_IPS = "otraIps";
	public static final String CELULAR_QUIEN_ACEPTA_REMISION = "celularQuienAceptaRemision";
	public static final String CARGO_QUIEN_RECIBE_PACIENTE = "cargoQuienRecibePaciente";
	public static final String CELULAR_QUIEN_RECIBE_PACIENTE = "celularQuienRecibePaciente";
	public static final String ID_IPS_SEDE = "idIpsSede";
	public static final String MOTIVO_CANCELACION = "motivoCancelacion";
	public static final String COD_ESPECIALIDAD = "codEspecialidad";
	public static final String NOM_USUARIO_ACCION = "nomUsuarioAccion";
	public static final String REMITIDO = "remitido";
	public static final String CARGO_QUIEN_ACEPTA_REMISION = "cargoQuienAceptaRemision";
	public static final String ESTADO_REMISION = "estadoRemision";
	public static final String FEC_INGRESO = "fecIngreso";
	public static final String COD_HABILITACION_SEDE = "codHabilitacionSede";
	public static final String OBS_ACCION = "obsAccion";
	public static final String COD_MUNICIPIO_REPORTE = "codMunicipioReporte";
	public static final String FEC_LLEGADA_IPS = "fecLlegadaIps";
	public static final String TELEFONO_QUIEN_ACEPTA_REMISION = "telefonoQuienAceptaRemision";
	public static final String MOTIVO_CIERRE = "motivoCierre";
	public static final String ID_CONTACTO = "idContacto";
	public static final String ID_MUNICIPIO = "idMunicipio";
	public static final String TELEFONO_QUIEN_RECIBE_PACIENTE = "telefonoQuienRecibePaciente";
	public static final String NOM_QUIEN_RECIBE_PACIENTE = "nomQuienRecibePaciente";
	public static final String ID_ACCION = "idAccion";
	public static final String NUM_CONTACTO = "numContacto";
	public static final String MEDICO = "medico";
	public static final String FEC_ACCION = "fecAccion";
	public static final String RESPUESTA = "respuesta";
	public static final String ID_ESPECIALIDAD = "idEspecialidad";

}

