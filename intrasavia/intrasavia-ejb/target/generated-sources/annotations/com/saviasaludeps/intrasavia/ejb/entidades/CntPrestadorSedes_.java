package com.saviasaludeps.intrasavia.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CntPrestadorSedes.class)
public abstract class CntPrestadorSedes_ {

	public static volatile SingularAttribute<CntPrestadorSedes, String> nombreSede;
	public static volatile SingularAttribute<CntPrestadorSedes, String> descZonaPrecedencia;
	public static volatile SingularAttribute<CntPrestadorSedes, String> nivelAtencion;
	public static volatile SingularAttribute<CntPrestadorSedes, String> descEstadoSede;
	public static volatile ListAttribute<CntPrestadorSedes, AsegAfiliados> asegAfiliadosList1;
	public static volatile SingularAttribute<CntPrestadorSedes, String> codigoPrestador;
	public static volatile ListAttribute<CntPrestadorSedes, AsegAfiliados> asegAfiliadosList;
	public static volatile SingularAttribute<CntPrestadorSedes, String> municipioDivipola;
	public static volatile SingularAttribute<CntPrestadorSedes, CntPrestadores> cntPrestadoresId;
	public static volatile SingularAttribute<CntPrestadorSedes, String> descDepartamento;
	public static volatile ListAttribute<CntPrestadorSedes, PeIpsProgramas> peIpsProgramasList;
	public static volatile SingularAttribute<CntPrestadorSedes, Integer> id;
	public static volatile SingularAttribute<CntPrestadorSedes, String> clasePrestador;
	public static volatile SingularAttribute<CntPrestadorSedes, String> fax;
	public static volatile SingularAttribute<CntPrestadorSedes, String> zonaPrecedencia;
	public static volatile SingularAttribute<CntPrestadorSedes, String> telefonoCitas;
	public static volatile SingularAttribute<CntPrestadorSedes, String> direccion;
	public static volatile SingularAttribute<CntPrestadorSedes, String> telefonoAdministrativo;
	public static volatile SingularAttribute<CntPrestadorSedes, String> descNivelAtencion;
	public static volatile ListAttribute<CntPrestadorSedes, PeAfiliadosProgramas> peAfiliadosProgramasList;
	public static volatile SingularAttribute<CntPrestadorSedes, String> codigoSede;
	public static volatile SingularAttribute<CntPrestadorSedes, String> descClasePrestador;
	public static volatile SingularAttribute<CntPrestadorSedes, String> descMunicipio;
	public static volatile SingularAttribute<CntPrestadorSedes, String> codigoHabilitacionSede;
	public static volatile ListAttribute<CntPrestadorSedes, AsegPortabilidades> asegPortabilidadesList;
	public static volatile SingularAttribute<CntPrestadorSedes, String> estadoSede;
	public static volatile SingularAttribute<CntPrestadorSedes, String> correoElectronico;

	public static final String NOMBRE_SEDE = "nombreSede";
	public static final String DESC_ZONA_PRECEDENCIA = "descZonaPrecedencia";
	public static final String NIVEL_ATENCION = "nivelAtencion";
	public static final String DESC_ESTADO_SEDE = "descEstadoSede";
	public static final String ASEG_AFILIADOS_LIST1 = "asegAfiliadosList1";
	public static final String CODIGO_PRESTADOR = "codigoPrestador";
	public static final String ASEG_AFILIADOS_LIST = "asegAfiliadosList";
	public static final String MUNICIPIO_DIVIPOLA = "municipioDivipola";
	public static final String CNT_PRESTADORES_ID = "cntPrestadoresId";
	public static final String DESC_DEPARTAMENTO = "descDepartamento";
	public static final String PE_IPS_PROGRAMAS_LIST = "peIpsProgramasList";
	public static final String ID = "id";
	public static final String CLASE_PRESTADOR = "clasePrestador";
	public static final String FAX = "fax";
	public static final String ZONA_PRECEDENCIA = "zonaPrecedencia";
	public static final String TELEFONO_CITAS = "telefonoCitas";
	public static final String DIRECCION = "direccion";
	public static final String TELEFONO_ADMINISTRATIVO = "telefonoAdministrativo";
	public static final String DESC_NIVEL_ATENCION = "descNivelAtencion";
	public static final String PE_AFILIADOS_PROGRAMAS_LIST = "peAfiliadosProgramasList";
	public static final String CODIGO_SEDE = "codigoSede";
	public static final String DESC_CLASE_PRESTADOR = "descClasePrestador";
	public static final String DESC_MUNICIPIO = "descMunicipio";
	public static final String CODIGO_HABILITACION_SEDE = "codigoHabilitacionSede";
	public static final String ASEG_PORTABILIDADES_LIST = "asegPortabilidadesList";
	public static final String ESTADO_SEDE = "estadoSede";
	public static final String CORREO_ELECTRONICO = "correoElectronico";

}

