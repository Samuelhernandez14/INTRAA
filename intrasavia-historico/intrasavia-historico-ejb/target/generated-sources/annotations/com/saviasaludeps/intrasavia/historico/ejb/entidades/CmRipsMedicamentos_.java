package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigDecimal;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmRipsMedicamentos.class)
public abstract class CmRipsMedicamentos_ {

	public static volatile SingularAttribute<CmRipsMedicamentos, String> concentracion;
	public static volatile SingularAttribute<CmRipsMedicamentos, String> nombreGenerico;
	public static volatile SingularAttribute<CmRipsMedicamentos, String> autorizacion;
	public static volatile SingularAttribute<CmRipsMedicamentos, String> unidadMedida;
	public static volatile SingularAttribute<CmRipsMedicamentos, String> numFactura;
	public static volatile SingularAttribute<CmRipsMedicamentos, String> codMedicamento;
	public static volatile SingularAttribute<CmRipsMedicamentos, CoIpsSedes> idIpsSede;
	public static volatile SingularAttribute<CmRipsMedicamentos, Integer> numUnidades;
	public static volatile SingularAttribute<CmRipsMedicamentos, BigDecimal> valorUnitario;
	public static volatile SingularAttribute<CmRipsMedicamentos, BigDecimal> valorAPagar;
	public static volatile SingularAttribute<CmRipsMedicamentos, Character> tipoMedicamento;
	public static volatile SingularAttribute<CmRipsMedicamentos, Integer> idTipoDocumento;
	public static volatile SingularAttribute<CmRipsMedicamentos, String> codTipoDocumento;
	public static volatile SingularAttribute<CmRipsMedicamentos, Integer> idRipsMedicamentos;
	public static volatile SingularAttribute<CmRipsMedicamentos, String> formaFarmaceutica;
	public static volatile SingularAttribute<CmRipsMedicamentos, CmRipsFacturas> idRipsFactura;
	public static volatile SingularAttribute<CmRipsMedicamentos, String> codHabilitacionSede;
	public static volatile SingularAttribute<CmRipsMedicamentos, String> documentoAfiliado;

	public static final String CONCENTRACION = "concentracion";
	public static final String NOMBRE_GENERICO = "nombreGenerico";
	public static final String AUTORIZACION = "autorizacion";
	public static final String UNIDAD_MEDIDA = "unidadMedida";
	public static final String NUM_FACTURA = "numFactura";
	public static final String COD_MEDICAMENTO = "codMedicamento";
	public static final String ID_IPS_SEDE = "idIpsSede";
	public static final String NUM_UNIDADES = "numUnidades";
	public static final String VALOR_UNITARIO = "valorUnitario";
	public static final String VALOR_APAGAR = "valorAPagar";
	public static final String TIPO_MEDICAMENTO = "tipoMedicamento";
	public static final String ID_TIPO_DOCUMENTO = "idTipoDocumento";
	public static final String COD_TIPO_DOCUMENTO = "codTipoDocumento";
	public static final String ID_RIPS_MEDICAMENTOS = "idRipsMedicamentos";
	public static final String FORMA_FARMACEUTICA = "formaFarmaceutica";
	public static final String ID_RIPS_FACTURA = "idRipsFactura";
	public static final String COD_HABILITACION_SEDE = "codHabilitacionSede";
	public static final String DOCUMENTO_AFILIADO = "documentoAfiliado";

}

