package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AcAuditoriasEvoluciones.class)
public abstract class AcAuditoriasEvoluciones_ {

	public static volatile SingularAttribute<AcAuditoriasEvoluciones, AcAuditorias> idAuditoria;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, String> usuarioRegistraEvolucion;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, BigDecimal> valorServicioEvolucion;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, String> diagnosticoPrincipal;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, String> obsEvolucion;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, MaDiagnosticos> idDiagnostico;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, String> codGrupoEvolucion;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, Integer> idEvolucion;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, String> servicioEvolucion;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, Long> numAuditoria;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, Date> fecRegistroEvolucion;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, String> codServicioEvolucion;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, Date> fecProcesoEvolucion;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, String> codDiagonosticoEvolucion;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, Integer> idGrupoServicio;
	public static volatile SingularAttribute<AcAuditoriasEvoluciones, MaServicios> idServicio;

	public static final String ID_AUDITORIA = "idAuditoria";
	public static final String USUARIO_REGISTRA_EVOLUCION = "usuarioRegistraEvolucion";
	public static final String VALOR_SERVICIO_EVOLUCION = "valorServicioEvolucion";
	public static final String DIAGNOSTICO_PRINCIPAL = "diagnosticoPrincipal";
	public static final String OBS_EVOLUCION = "obsEvolucion";
	public static final String ID_DIAGNOSTICO = "idDiagnostico";
	public static final String COD_GRUPO_EVOLUCION = "codGrupoEvolucion";
	public static final String ID_EVOLUCION = "idEvolucion";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String SERVICIO_EVOLUCION = "servicioEvolucion";
	public static final String NUM_AUDITORIA = "numAuditoria";
	public static final String FEC_REGISTRO_EVOLUCION = "fecRegistroEvolucion";
	public static final String COD_SERVICIO_EVOLUCION = "codServicioEvolucion";
	public static final String FEC_PROCESO_EVOLUCION = "fecProcesoEvolucion";
	public static final String COD_DIAGONOSTICO_EVOLUCION = "codDiagonosticoEvolucion";
	public static final String ID_GRUPO_SERVICIO = "idGrupoServicio";
	public static final String ID_SERVICIO = "idServicio";

}

