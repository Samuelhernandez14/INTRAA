/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.pqrsf;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.pqrsf.Afiliado;
import com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import com.saviasaludeps.intrasavia.negocio.pqrsf.ConsultarAfiliadoRemoto;
import java.util.Date;
import javax.persistence.Query;
import javax.persistence.TemporalType;


/**
 *
 * @author jperez
 */
@Stateless
@Remote(ConsultarAfiliadoRemoto.class)
public class ConsultarAfiliadoServicio extends GenericoServicio implements ConsultarAfiliadoRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM AsegAfiliados p "
                    + "WHERE 1 = 1 ";
             if (paramConsulta.getParametroConsulta1() != null) {
               strQuery += " AND p.maeTipoDocumentoId = " + paramConsulta.getParametroConsulta1() + " ";
            }
            
            if (paramConsulta.getParametroConsulta2() != null) {
               strQuery += " AND p.numeroDocumento = '" + (String) paramConsulta.getParametroConsulta2() + "' ";
            }
            
            if (paramConsulta.getParametroConsulta3() != null) {
               strQuery += " AND ( p.primerNombre = '" + (String) paramConsulta.getParametroConsulta3() + "') ";
            }
             
            if (paramConsulta.getParametroConsulta4() != null) {
                strQuery += " AND ( p.segundoNombre = '" + (String) paramConsulta.getParametroConsulta4() + "' ) ";
            }
            
            if (paramConsulta.getParametroConsulta5() != null) {
               strQuery += " AND ( p.primerApellido = '" + (String) paramConsulta.getParametroConsulta5() + "' ) ";
            }
            
            if (paramConsulta.getParametroConsulta6() != null) {
               strQuery += " AND ( p.segundoApellido = '" + (String) paramConsulta.getParametroConsulta6() + "' ) ";
            }
            
            if (paramConsulta.getParametroConsulta7() != null) {
                strQuery += "AND p.fechaNacimiento = :fhNacimiento  ";            
            }
            
            if (paramConsulta.getParametroConsulta8() != null) {
                strQuery += " AND p.idAfiliado = '" + (String) paramConsulta.getParametroConsulta8() + "' ";
            }
                
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "maeEstadoAfiliacion":
                            strQuery += "AND p.maeEstadoAfiliacionId = " + e.getValue() + " ";
                            break;
                        case "regimen":
                            strQuery += "AND p.regimen LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "idAfiliado":
                            strQuery += "AND p.idAfiliado LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "serialBdua":
                            strQuery += "AND p.serialBdua = " + (String) e.getValue() + " ";
                            break;
                        case "maeTipoDocumento":
                            strQuery += "AND p.maeTipoDocumentoId = " + (String) e.getValue() + " ";
                            break;
                        case "documento":
                        case "numeroDocumento":
                            strQuery += "AND p.numeroDocumento = '" + (String) e.getValue() + "' ";
                            break;
                        case "primerNombre":
                            strQuery += "AND p.primerNombre = '" + (String) e.getValue() + "' ";
                            break;
                        case "segundoNombre":
                        case "seguindoNombre":
                            strQuery += "AND p.segundoNombre = '" + (String) e.getValue() + "' ";
                            break;
                        case "primerApellido":
                            strQuery += "AND p.primerApellido = '" + (String) e.getValue() + "' ";
                            break;
                        case "segundoApellido":
                        case "seguindoApellido":
                            strQuery += "AND p.segundoApellido = '" + (String) e.getValue() + "' ";
                            break;
                        case "genero":
                            strQuery += "AND p.genero LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaNacimiento":
                            strQuery += "AND p.fechaNacimiento = '" + (String) e.getValue() + "' ";
                            break;
                        case "afiliacionUbicacion.nombre":
                            strQuery += "AND UPPER(p.afiliacionUbicacionesId.nombre) LIKE UPPER('%" + (String) e.getValue() + "%') ";
                            break;
                        case "nivelSisben":
                            strQuery += "AND p.nivelSisben LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "categoriaIbc"://validar
                            strQuery += "AND p.categoriaIbc LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaAfiliacionEps":
                            strQuery += "AND p.fechaAfiliacionEps = '" + (String) e.getValue() + "' ";
                            break;
                        case "fechaEgresoEps":
                            strQuery += "AND p.fechaEgresoEps = '" + (String) e.getValue() + "' ";
                            break;
                        case "modeloLiquidacion":
                            strQuery += "AND p.modeloLiquidacion LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "primariaPrestadorSede.nombreSede":
                            strQuery += "AND UPPER(p.primariaCntPrestadorSedesId.nombreSede) LIKE  UPPER('%" + (String) e.getValue() + "%') ";
                            break;
                    }
                }
            }
            
            
            Query query = getEntityManager().createQuery(strQuery);
            if (paramConsulta.getParametroConsulta7() != null) {
                query.setParameter("fhNacimiento", ((Date) paramConsulta.getParametroConsulta7()), TemporalType.TIMESTAMP);
            }
            
            cant = (int) (long) query.getSingleResult();
        } catch (NoResultException e) {
            cant = 0;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return cant;
    }

    @Override
    public List<Afiliado> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Afiliado> listResult = new ArrayList();
        int i = 0;
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + "WHERE 1 = 1 ";
          
            if (paramConsulta.getParametroConsulta1() != null) {
               strQuery += " AND p.maeTipoDocumentoId = " + paramConsulta.getParametroConsulta1() + " ";
            }
            
            if (paramConsulta.getParametroConsulta2() != null) {
               strQuery += " AND p.numeroDocumento = '" + (String) paramConsulta.getParametroConsulta2() + "' ";
            }
            
              if (paramConsulta.getParametroConsulta3() != null) {
               strQuery += " AND ( p.primerNombre = '" + (String) paramConsulta.getParametroConsulta3() + "') ";
            }
             
            if (paramConsulta.getParametroConsulta4() != null) {
                strQuery += " AND ( p.segundoNombre = '" + (String) paramConsulta.getParametroConsulta4() + "' ) ";
            }
            
            if (paramConsulta.getParametroConsulta5() != null) {
               strQuery += " AND ( p.primerApellido = '" + (String) paramConsulta.getParametroConsulta5() + "' ) ";
            }
            
            if (paramConsulta.getParametroConsulta6() != null) {
               strQuery += " AND ( p.segundoApellido = '" + (String) paramConsulta.getParametroConsulta6() + "' ) ";
            }
            
            if (paramConsulta.getParametroConsulta7() != null) {
                strQuery += "AND p.fechaNacimiento = :fhNacimiento  ";            
            }
            
            if (paramConsulta.getParametroConsulta8() != null) {
                strQuery += " AND p.idAfiliado = '" + (String) paramConsulta.getParametroConsulta8() + "' ";
            }
            
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "maeEstadoAfiliacion":
                            strQuery += "AND p.maeEstadoAfiliacionId = " + e.getValue() + " ";
                            break;
                        case "regimen":
                            strQuery += "AND p.regimen LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "idAfiliado":
                            strQuery += "AND p.idAfiliado LIKE '%" + e.getValue() + "%' ";
                            break; 
                        case "serialBdua":
                            strQuery += "AND p.serialBdua = " + (String) e.getValue() + " ";
                            break;            
                        case "maeTipoDocumento":
                            strQuery += "AND p.maeTipoDocumentoId = " + (String) e.getValue() + " ";
                            break;
                        case "documento":
                        case "numeroDocumento":
                            strQuery += "AND p.numeroDocumento = '" + (String) e.getValue() + "' ";
                            break;
                        case "primerNombre":
                            strQuery += "AND p.primerNombre = '" + (String) e.getValue() + "' ";
                            break;
                        case "segundoNombre":
                        case "seguindoNombre":
                            strQuery += "AND p.segundoNombre = '" + (String) e.getValue() + "' ";
                            break;
                        case "primerApellido":
                            strQuery += "AND p.primerApellido = '" + (String) e.getValue() + "' ";
                            break;
                        case "segundoApellido":
                        case "seguindoApellido":
                            strQuery += "AND p.segundoApellido = '" + (String) e.getValue() + "' ";
                            break;
                        case "genero":
                            strQuery += "AND p.genero LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaNacimiento":
                            strQuery += "AND p.fechaNacimiento = '" + (String) e.getValue() + "' ";
                            break;
                        case "afiliacionUbicacion.nombre":
                            strQuery += "AND UPPER(p.afiliacionUbicacionesId.nombre) LIKE UPPER('%" + (String) e.getValue() + "%') ";
                            break;
                        case "nivelSisben":
                            strQuery += "AND p.nivelSisben LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "categoriaIbc"://validar
                            strQuery += "AND p.categoriaIbc LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaAfiliacionEps":
                            strQuery += "AND p.fechaAfiliacionEps = '" + (String) e.getValue() + "' ";
                            break;
                        case "fechaEgresoEps":
                            strQuery += "AND p.fechaEgresoEps = '" + (String) e.getValue() + "' ";
                            break;
                        case "modeloLiquidacion":
                            strQuery += "AND p.modeloLiquidacion LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "primariaPrestadorSede.nombreSede":
                            strQuery += "AND UPPER(p.primariaCntPrestadorSedesId.nombreSede) LIKE  UPPER('%" + (String) e.getValue() + "%') ";
                            break;
                    }
                }
            }
           
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) { 
                
                 switch (paramConsulta.getOrden()) {
                    case "documento":
                            strQuery += "p.numeroDocumento ";
                            break;
                    case "seguindoNombre":
                          strQuery += "p.segundoNombre ";
                        break;
                    case "seguindoApellido":
                          strQuery += "p.segundoApellido ";
                        break;
                    default:
                        strQuery += "p." + paramConsulta.getOrden() + " ";
                        break;
                }
            
                strQuery += (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "p.id DESC";
            }
            
            
            Query query = getEntityManager().createQuery(strQuery);
            
            if (paramConsulta.getParametroConsulta7() != null) {
                query.setParameter("fhNacimiento", ((Date) paramConsulta.getParametroConsulta7()), TemporalType.TIMESTAMP);
            }
            
            List<AsegAfiliados> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (AsegAfiliados per : list) {
                listResult.add(castEntidadNegocioCorto(per));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }
    
    public static Afiliado castEntidadNegocioCorto(AsegAfiliados per) {
        Afiliado afiliado = new Afiliado();
        afiliado.setId(per.getId());
        afiliado.setIdAfiliado(per.getIdAfiliado());//Contrato
        afiliado.setPrimerNombre(per.getPrimerNombre());
        afiliado.setSeguindoNombre(per.getSegundoNombre());
        afiliado.setPrimerApellido(per.getPrimerApellido());
        afiliado.setSeguindoApellido(per.getSegundoApellido());
        afiliado.setDocumento(per.getNumeroDocumento());
        afiliado.setSerialBdua(per.getSerialBdua());
        afiliado.setFechaNacimiento(per.getFechaNacimiento());
        return afiliado;
    }

}
