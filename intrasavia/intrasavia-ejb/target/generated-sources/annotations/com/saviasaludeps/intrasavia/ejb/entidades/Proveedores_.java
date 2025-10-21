package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Proveedores.class)
public abstract class Proveedores_ {

	public static volatile SingularAttribute<Proveedores, Integer> maeTipoDocumento;
	public static volatile SingularAttribute<Proveedores, String> contactoNombre;
	public static volatile SingularAttribute<Proveedores, String> contactoCorreoElectronico;
	public static volatile SingularAttribute<Proveedores, Empresas> empresasId;
	public static volatile SingularAttribute<Proveedores, Ubicaciones> ubicacionesId;
	public static volatile SingularAttribute<Proveedores, String> direccion;
	public static volatile SingularAttribute<Proveedores, String> documento;
	public static volatile SingularAttribute<Proveedores, String> contactoTelefono;
	public static volatile SingularAttribute<Proveedores, String> documentoRepresentante;
	public static volatile SingularAttribute<Proveedores, Integer> maeTipoDocumentoRepresentante;
	public static volatile SingularAttribute<Proveedores, String> terminalModifica;
	public static volatile SingularAttribute<Proveedores, String> razonSocial;
	public static volatile SingularAttribute<Proveedores, String> usuarioCrea;
	public static volatile ListAttribute<Proveedores, Proyectos> proyectosList;
	public static volatile SingularAttribute<Proveedores, String> terminalCrea;
	public static volatile SingularAttribute<Proveedores, String> nombreRepresentante;
	public static volatile SingularAttribute<Proveedores, String> nombreComercial;
	public static volatile SingularAttribute<Proveedores, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Proveedores, Date> fechaHoraModifica;
	public static volatile SingularAttribute<Proveedores, Integer> id;
	public static volatile SingularAttribute<Proveedores, String> telefono;
	public static volatile SingularAttribute<Proveedores, String> usuarioModifica;

	public static final String MAE_TIPO_DOCUMENTO = "maeTipoDocumento";
	public static final String CONTACTO_NOMBRE = "contactoNombre";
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
	public static final String PROYECTOS_LIST = "proyectosList";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String NOMBRE_REPRESENTANTE = "nombreRepresentante";
	public static final String NOMBRE_COMERCIAL = "nombreComercial";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String TELEFONO = "telefono";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

