package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PeAfiliadosProgramas.class)
public abstract class PeAfiliadosProgramas_ {

	public static volatile SingularAttribute<PeAfiliadosProgramas, Integer> maeDx3Id;
	public static volatile SingularAttribute<PeAfiliadosProgramas, Integer> maeDx2Id;
	public static volatile ListAttribute<PeAfiliadosProgramas, PeGestiones> peGestionesList;
	public static volatile SingularAttribute<PeAfiliadosProgramas, Date> fechaInicioPrograma;
	public static volatile SingularAttribute<PeAfiliadosProgramas, PeProgramas> peProgramasId;
	public static volatile SingularAttribute<PeAfiliadosProgramas, Date> fechaDiagnostico;
	public static volatile SingularAttribute<PeAfiliadosProgramas, Integer> maeCausaActivoId;
	public static volatile SingularAttribute<PeAfiliadosProgramas, Integer> maeRegionCorporalId;
	public static volatile SingularAttribute<PeAfiliadosProgramas, String> terminalModifica;
	public static volatile SingularAttribute<PeAfiliadosProgramas, AsegAfiliados> asegAfiliadosId;
	public static volatile SingularAttribute<PeAfiliadosProgramas, CntPrestadorSedes> cntPrestadorSedesId;
	public static volatile SingularAttribute<PeAfiliadosProgramas, String> usuarioCrea;
	public static volatile SingularAttribute<PeAfiliadosProgramas, String> terminalCrea;
	public static volatile SingularAttribute<PeAfiliadosProgramas, Date> fechaFinPrograma;
	public static volatile SingularAttribute<PeAfiliadosProgramas, Usuarios> usuariosId;
	public static volatile SingularAttribute<PeAfiliadosProgramas, Integer> maeMedioDxId;
	public static volatile SingularAttribute<PeAfiliadosProgramas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<PeAfiliadosProgramas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<PeAfiliadosProgramas, Integer> id;
	public static volatile SingularAttribute<PeAfiliadosProgramas, Integer> maeDxPrincipalId;
	public static volatile ListAttribute<PeAfiliadosProgramas, PeAdjuntos> peAdjuntosList;
	public static volatile SingularAttribute<PeAfiliadosProgramas, Integer> maeCausaInactivoId;
	public static volatile SingularAttribute<PeAfiliadosProgramas, String> usuarioModifica;
	public static volatile SingularAttribute<PeAfiliadosProgramas, Boolean> activo;

	public static final String MAE_DX3_ID = "maeDx3Id";
	public static final String MAE_DX2_ID = "maeDx2Id";
	public static final String PE_GESTIONES_LIST = "peGestionesList";
	public static final String FECHA_INICIO_PROGRAMA = "fechaInicioPrograma";
	public static final String PE_PROGRAMAS_ID = "peProgramasId";
	public static final String FECHA_DIAGNOSTICO = "fechaDiagnostico";
	public static final String MAE_CAUSA_ACTIVO_ID = "maeCausaActivoId";
	public static final String MAE_REGION_CORPORAL_ID = "maeRegionCorporalId";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String ASEG_AFILIADOS_ID = "asegAfiliadosId";
	public static final String CNT_PRESTADOR_SEDES_ID = "cntPrestadorSedesId";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_FIN_PROGRAMA = "fechaFinPrograma";
	public static final String USUARIOS_ID = "usuariosId";
	public static final String MAE_MEDIO_DX_ID = "maeMedioDxId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String MAE_DX_PRINCIPAL_ID = "maeDxPrincipalId";
	public static final String PE_ADJUNTOS_LIST = "peAdjuntosList";
	public static final String MAE_CAUSA_INACTIVO_ID = "maeCausaInactivoId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";

}

