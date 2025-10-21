package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(IntProveedores.class)
public abstract class IntProveedores_ {

	public static volatile SingularAttribute<IntProveedores, Integer> maeTipoDocumento;
	public static volatile SingularAttribute<IntProveedores, String> contactoNombre;
	public static volatile ListAttribute<IntProveedores, PcContratos> pcContratosList;
	public static volatile ListAttribute<IntProveedores, GpProyectos> gpProyectosList;
	public static volatile SingularAttribute<IntProveedores, String> contactoCorreoElectronico;
	public static volatile SingularAttribute<IntProveedores, GnEmpresas> empresasId;
	public static volatile SingularAttribute<IntProveedores, GnUbicaciones> ubicacionesId;
	public static volatile SingularAttribute<IntProveedores, String> direccion;
	public static volatile SingularAttribute<IntProveedores, String> documento;
	public static volatile SingularAttribute<IntProveedores, String> contactoTelefono;
	public static volatile SingularAttribute<IntProveedores, String> documentoRepresentante;
	public static volatile SingularAttribute<IntProveedores, Integer> maeTipoDocumentoRepresentante;
	public static volatile SingularAttribute<IntProveedores, String> terminalModifica;
	public static volatile SingularAttribute<IntProveedores, String> razonSocial;
	public static volatile SingularAttribute<IntProveedores, String> usuarioCrea;
	public static volatile SingularAttribute<IntProveedores, String> terminalCrea;
	public static volatile SingularAttribute<IntProveedores, String> nombreRepresentante;
	public static volatile SingularAttribute<IntProveedores, String> nombreComercial;
	public static volatile SingularAttribute<IntProveedores, Date> fechaHoraCrea;
	public static volatile ListAttribute<IntProveedores, FiOrdenes> fiOrdenesList;
	public static volatile SingularAttribute<IntProveedores, Date> fechaHoraModifica;
	public static volatile SingularAttribute<IntProveedores, Integer> id;
	public static volatile SingularAttribute<IntProveedores, String> telefono;
	public static volatile SingularAttribute<IntProveedores, String> usuarioModifica;

	public static final String MAE_TIPO_DOCUMENTO = "maeTipoDocumento";
	public static final String CONTACTO_NOMBRE = "contactoNombre";
	public static final String PC_CONTRATOS_LIST = "pcContratosList";
	public static final String GP_PROYECTOS_LIST = "gpProyectosList";
	public static final String CONTACTO_CORREO_ELECTRONICO = "contactoCorreoElectronico";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String UBICACIONES_ID = "ubicacionesId";
	public static final String DIRECCION = "direccion";
	public static final String DOCUMENTO = "documento";
	public static final String CONTACTO_TELEFONO = "contactoTelefono";
	public static final String DOCUMENTO_REPRESENTANTE = "documentoRepresentante";
	public static final String MAE_TIPO_DOCUMENTO_REPRESENTANTE = "maeTipoDocumentoRepresentante";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String RAZON_SOCIAL = "razonSocial";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String NOMBRE_REPRESENTANTE = "nombreRepresentante";
	public static final String NOMBRE_COMERCIAL = "nombreComercial";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FI_ORDENES_LIST = "fiOrdenesList";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String TELEFONO = "telefono";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

