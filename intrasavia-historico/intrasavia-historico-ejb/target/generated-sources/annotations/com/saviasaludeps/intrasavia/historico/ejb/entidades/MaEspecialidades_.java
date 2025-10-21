package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaEspecialidades.class)
public abstract class MaEspecialidades_ {

	public static volatile ListAttribute<MaEspecialidades, CtCtcProcedimientos> ctCtcProcedimientosList;
	public static volatile SingularAttribute<MaEspecialidades, String> codEspecialidad;
	public static volatile SingularAttribute<MaEspecialidades, String> estEspecialidad;
	public static volatile ListAttribute<MaEspecialidades, CrContactosDatosClinicos> crContactosDatosClinicosList;
	public static volatile ListAttribute<MaEspecialidades, CrAcciones> crAccionesList;
	public static volatile ListAttribute<MaEspecialidades, AuAnexo4> auAnexo4List;
	public static volatile SingularAttribute<MaEspecialidades, String> nomEspecialidad;
	public static volatile ListAttribute<MaEspecialidades, CtCtcMedicamentos> ctCtcMedicamentosList;
	public static volatile SingularAttribute<MaEspecialidades, Integer> idEspecialidad;
	public static volatile SingularAttribute<MaEspecialidades, Integer> somEspecialidad;
	public static volatile ListAttribute<MaEspecialidades, AcAuditoriasAtenciones> acAuditoriasAtencionesList;

	public static final String CT_CTC_PROCEDIMIENTOS_LIST = "ctCtcProcedimientosList";
	public static final String COD_ESPECIALIDAD = "codEspecialidad";
	public static final String EST_ESPECIALIDAD = "estEspecialidad";
	public static final String CR_CONTACTOS_DATOS_CLINICOS_LIST = "crContactosDatosClinicosList";
	public static final String CR_ACCIONES_LIST = "crAccionesList";
	public static final String AU_ANEXO4_LIST = "auAnexo4List";
	public static final String NOM_ESPECIALIDAD = "nomEspecialidad";
	public static final String CT_CTC_MEDICAMENTOS_LIST = "ctCtcMedicamentosList";
	public static final String ID_ESPECIALIDAD = "idEspecialidad";
	public static final String SOM_ESPECIALIDAD = "somEspecialidad";
	public static final String AC_AUDITORIAS_ATENCIONES_LIST = "acAuditoriasAtencionesList";

}

