package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AcAuditorias.class)
public abstract class AcAuditorias_ {

	public static volatile SingularAttribute<AcAuditorias, Date> fecCierreAuditoria;
	public static volatile SingularAttribute<AcAuditorias, Integer> idAuditoria;
	public static volatile SingularAttribute<AcAuditorias, String> nomCiudadAuditoria;
	public static volatile ListAttribute<AcAuditorias, AcAuditoriasCambiosUbicaciones> acAuditoriasCambiosUbicacionesList;
	public static volatile ListAttribute<AcAuditorias, AcAuditoriasProcedimientos> acAuditoriasProcedimientosList;
	public static volatile ListAttribute<AcAuditorias, AcAuditoriasEventosAdversos> acAuditoriasEventosAdversosList;
	public static volatile SingularAttribute<AcAuditorias, String> ultimoUsuarioActualizaAuditoria;
	public static volatile SingularAttribute<AcAuditorias, MaUsuariosSistema> idUsuarioSistemaUltreg;
	public static volatile SingularAttribute<AcAuditorias, Date> fecEgreso;
	public static volatile SingularAttribute<AcAuditorias, Date> fecAuditoria;
	public static volatile SingularAttribute<AcAuditorias, String> contratoAfil;
	public static volatile SingularAttribute<AcAuditorias, String> estadoAuditoria;
	public static volatile SingularAttribute<AcAuditorias, Date> fecProceso;
	public static volatile SingularAttribute<AcAuditorias, String> usuarioRegistraAuditoria;
	public static volatile ListAttribute<AcAuditorias, AcAuditoriasObjecionesGlosas> acAuditoriasObjecionesGlosasList;
	public static volatile SingularAttribute<AcAuditorias, String> direccionRegistradaAuditoria;
	public static volatile SingularAttribute<AcAuditorias, String> auditoriaReabierta;
	public static volatile SingularAttribute<AcAuditorias, MaMunicipios> idMunicipio;
	public static volatile SingularAttribute<AcAuditorias, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<AcAuditorias, Long> numAuditoria;
	public static volatile SingularAttribute<AcAuditorias, String> codMunicipioAuditoria;
	public static volatile ListAttribute<AcAuditorias, AcAuditoriasAtenciones> acAuditoriasAtencionesList;
	public static volatile SingularAttribute<AcAuditorias, String> nomDepartamentoAuditoria;
	public static volatile ListAttribute<AcAuditorias, AcAuditoriasEvoluciones> acAuditoriasEvolucionesList;
	public static volatile SingularAttribute<AcAuditorias, AfAfiliados> idAfiliado;
	public static volatile SingularAttribute<AcAuditorias, String> telefonoRegistradoAuditoria;

	public static final String FEC_CIERRE_AUDITORIA = "fecCierreAuditoria";
	public static final String ID_AUDITORIA = "idAuditoria";
	public static final String NOM_CIUDAD_AUDITORIA = "nomCiudadAuditoria";
	public static final String AC_AUDITORIAS_CAMBIOS_UBICACIONES_LIST = "acAuditoriasCambiosUbicacionesList";
	public static final String AC_AUDITORIAS_PROCEDIMIENTOS_LIST = "acAuditoriasProcedimientosList";
	public static final String AC_AUDITORIAS_EVENTOS_ADVERSOS_LIST = "acAuditoriasEventosAdversosList";
	public static final String ULTIMO_USUARIO_ACTUALIZA_AUDITORIA = "ultimoUsuarioActualizaAuditoria";
	public static final String ID_USUARIO_SISTEMA_ULTREG = "idUsuarioSistemaUltreg";
	public static final String FEC_EGRESO = "fecEgreso";
	public static final String FEC_AUDITORIA = "fecAuditoria";
	public static final String CONTRATO_AFIL = "contratoAfil";
	public static final String ESTADO_AUDITORIA = "estadoAuditoria";
	public static final String FEC_PROCESO = "fecProceso";
	public static final String USUARIO_REGISTRA_AUDITORIA = "usuarioRegistraAuditoria";
	public static final String AC_AUDITORIAS_OBJECIONES_GLOSAS_LIST = "acAuditoriasObjecionesGlosasList";
	public static final String DIRECCION_REGISTRADA_AUDITORIA = "direccionRegistradaAuditoria";
	public static final String AUDITORIA_REABIERTA = "auditoriaReabierta";
	public static final String ID_MUNICIPIO = "idMunicipio";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String NUM_AUDITORIA = "numAuditoria";
	public static final String COD_MUNICIPIO_AUDITORIA = "codMunicipioAuditoria";
	public static final String AC_AUDITORIAS_ATENCIONES_LIST = "acAuditoriasAtencionesList";
	public static final String NOM_DEPARTAMENTO_AUDITORIA = "nomDepartamentoAuditoria";
	public static final String AC_AUDITORIAS_EVOLUCIONES_LIST = "acAuditoriasEvolucionesList";
	public static final String ID_AFILIADO = "idAfiliado";
	public static final String TELEFONO_REGISTRADO_AUDITORIA = "telefonoRegistradoAuditoria";

}

