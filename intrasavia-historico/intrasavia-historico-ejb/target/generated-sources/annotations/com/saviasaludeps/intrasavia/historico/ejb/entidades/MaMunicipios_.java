package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaMunicipios.class)
public abstract class MaMunicipios_ {

	public static volatile SingularAttribute<MaMunicipios, String> nomMunicipio;
	public static volatile ListAttribute<MaMunicipios, CtCtcProcedimientos> ctCtcProcedimientosList;
	public static volatile ListAttribute<MaMunicipios, AuAnexo4> auAnexo4List;
	public static volatile ListAttribute<MaMunicipios, CoIps> coIpsList;
	public static volatile ListAttribute<MaMunicipios, AfAfiliados> afAfiliadosList;
	public static volatile SingularAttribute<MaMunicipios, MaDepartamentos> idDepartamento;
	public static volatile ListAttribute<MaMunicipios, AuAnexo3> auAnexo3List;
	public static volatile ListAttribute<MaMunicipios, CrContactosFallidos> crContactosFallidosList;
	public static volatile ListAttribute<MaMunicipios, RexConciliacionesRecobros> rexConciliacionesRecobrosList;
	public static volatile SingularAttribute<MaMunicipios, String> codMunicipio;
	public static volatile ListAttribute<MaMunicipios, CrContactos> crContactosList;
	public static volatile ListAttribute<MaMunicipios, ReRecobros> reRecobrosList;
	public static volatile ListAttribute<MaMunicipios, CrAcciones> crAccionesList;
	public static volatile SingularAttribute<MaMunicipios, String> codDepartamento;
	public static volatile ListAttribute<MaMunicipios, RexRecobros> rexRecobrosList;
	public static volatile SingularAttribute<MaMunicipios, String> descRegion;
	public static volatile SingularAttribute<MaMunicipios, Integer> idMunicipio;
	public static volatile ListAttribute<MaMunicipios, CoIpsSedes> coIpsSedesList;
	public static volatile ListAttribute<MaMunicipios, AfAfiliadosPortabilidad> afAfiliadosPortabilidadList;
	public static volatile ListAttribute<MaMunicipios, RexConciliacionesRecobrosDetalles> rexConciliacionesRecobrosDetallesList;
	public static volatile ListAttribute<MaMunicipios, CtMipresPrescripcion> ctMipresPrescripcionList;
	public static volatile ListAttribute<MaMunicipios, AcAuditorias> acAuditoriasList;
	public static volatile ListAttribute<MaMunicipios, AfAfiliadosAltoCosto> afAfiliadosAltoCostoList;
	public static volatile ListAttribute<MaMunicipios, CtCtcMedicamentos> ctCtcMedicamentosList;
	public static volatile ListAttribute<MaMunicipios, PqeCasos> pqeCasosList;
	public static volatile ListAttribute<MaMunicipios, CoContratosIpsCobertura> coContratosIpsCoberturaList;

	public static final String NOM_MUNICIPIO = "nomMunicipio";
	public static final String CT_CTC_PROCEDIMIENTOS_LIST = "ctCtcProcedimientosList";
	public static final String AU_ANEXO4_LIST = "auAnexo4List";
	public static final String CO_IPS_LIST = "coIpsList";
	public static final String AF_AFILIADOS_LIST = "afAfiliadosList";
	public static final String ID_DEPARTAMENTO = "idDepartamento";
	public static final String AU_ANEXO3_LIST = "auAnexo3List";
	public static final String CR_CONTACTOS_FALLIDOS_LIST = "crContactosFallidosList";
	public static final String REX_CONCILIACIONES_RECOBROS_LIST = "rexConciliacionesRecobrosList";
	public static final String COD_MUNICIPIO = "codMunicipio";
	public static final String CR_CONTACTOS_LIST = "crContactosList";
	public static final String RE_RECOBROS_LIST = "reRecobrosList";
	public static final String CR_ACCIONES_LIST = "crAccionesList";
	public static final String COD_DEPARTAMENTO = "codDepartamento";
	public static final String REX_RECOBROS_LIST = "rexRecobrosList";
	public static final String DESC_REGION = "descRegion";
	public static final String ID_MUNICIPIO = "idMunicipio";
	public static final String CO_IPS_SEDES_LIST = "coIpsSedesList";
	public static final String AF_AFILIADOS_PORTABILIDAD_LIST = "afAfiliadosPortabilidadList";
	public static final String REX_CONCILIACIONES_RECOBROS_DETALLES_LIST = "rexConciliacionesRecobrosDetallesList";
	public static final String CT_MIPRES_PRESCRIPCION_LIST = "ctMipresPrescripcionList";
	public static final String AC_AUDITORIAS_LIST = "acAuditoriasList";
	public static final String AF_AFILIADOS_ALTO_COSTO_LIST = "afAfiliadosAltoCostoList";
	public static final String CT_CTC_MEDICAMENTOS_LIST = "ctCtcMedicamentosList";
	public static final String PQE_CASOS_LIST = "pqeCasosList";
	public static final String CO_CONTRATOS_IPS_COBERTURA_LIST = "coContratosIpsCoberturaList";

}

