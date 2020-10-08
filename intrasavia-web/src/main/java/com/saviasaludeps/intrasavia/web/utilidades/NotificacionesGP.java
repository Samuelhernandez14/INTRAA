package com.saviasaludeps.intrasavia.web.utilidades;

import com.saviasaludeps.intrasavia.dominio.gestion.Actividad;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.GpConfiguracion;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.registro.GpConfiguracionRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import java.text.SimpleDateFormat;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;

public class NotificacionesGP {

    private GpConfiguracionRemoto getGpConfiguracionRemoto() throws Exception {
        return (GpConfiguracionRemoto) RemotoEJB.getEJBRemoto("GpConfiguracionServicio", GpConfiguracionRemoto.class.getName());
    }

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }

    //Notificar de acuerdo a las configuraciones
    public void procesarNotificacion(Proyecto proyecto, Tarea tarea, Actividad actividad, int tipoNotificacion, Persona personaRealiza) {
        if (personaRealiza != null) {
            if (personaRealiza.getId() == tarea.getPersona().getId()) {
                return;
            }
        }
        if (proyecto != null) {
            if (getConfiguracion(GpConfiguracion.TIPO_NOTIFICACION_REPORTE_DIARIO, proyecto.getPersona().getId()))
                return;
        }
        if (tarea != null) {
            if (tarea.getRecurrencia()!=Tarea.RECURRENCIA_NO_RECURRENTE)
                return;
            if (getConfiguracion(GpConfiguracion.TIPO_NOTIFICACION_REPORTE_DIARIO, tarea.getPersona().getId()))
                return;
        }
        try {
            switch (tipoNotificacion) {
                case (GpConfiguracion.TIPO_NOTIFICACION_PROYECTO_ASIGNACION):
                    if (proyecto.getPersona() != null) {
                        if (getConfiguracion(tipoNotificacion, proyecto.getPersona().getId())) {
                            notificarProyectoAsignacion(proyecto, personaRealiza.getNombreCompleto());
                        }
                    }
                    break;
                case (GpConfiguracion.TIPO_NOTIFICACION_PROYECTO_GESTION):
                    if (proyecto.getPersona() != null) {
                        if (getConfiguracion(tipoNotificacion, proyecto.getPersona().getId())) {
                            notificarProyectoGestion(proyecto, personaRealiza.getNombreCompleto());
                        }
                    }
                    break;
                case (GpConfiguracion.TIPO_NOTIFICACION_TAREA_ASIGNACION):
                    if (tarea.getPersona() != null) {
                        if (getConfiguracion(tipoNotificacion, tarea.getPersona().getId())) {
                            notificarTareaAsignacion(tarea, personaRealiza.getNombreCompleto(), tarea.getProyecto().getNombre());
                        }
                    }
                    break;
                case (GpConfiguracion.TIPO_NOTIFICACION_TAREA_GESTION):
                    if (tarea.getPersona() != null) {
                        if (getConfiguracion(tipoNotificacion, tarea.getPersona().getId())) {
                            notificarTareaGestion(tarea, personaRealiza.getNombreCompleto(), tarea.getProyecto().getNombre());
                        }
                    }
                    break;
            }
        } catch (Exception ex) {
        }

    }

    //Notifica a la persona actual del proyecto sobre su asignación
    private void notificarProyectoAsignacion(Proyecto proyecto, String nombreAsignadoPor) {
        if (proyecto.getPersona().getCorreoElectronico() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String RequestURI = request.getRequestURI();
            String requiestURL = String.valueOf(request.getRequestURL());
            String ContextPath = request.getContextPath();
            String url = requiestURL.replace(RequestURI, "") + ContextPath + "/";
            String correo = proyecto.getPersona().getCorreoElectronico();
            String encabezado = "IntraSavia: Asignación de proyecto " + proyecto.getNombre();
            String mensaje = getPlantillaProyecto(proyecto.getNombre(), nombreAsignadoPor, proyecto.getPersona().getNombreCompleto(), url);
            new Thread(new CorreoHtml(correo, encabezado, mensaje)).start();
        }
    }

    //Notifica al editar un proyecto
    private void notificarProyectoGestion(Proyecto proyecto, String nombreAsignadoPor) {
        if (proyecto.getPersona().getCorreoElectronico() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String RequestURI = request.getRequestURI();
            String requiestURL = String.valueOf(request.getRequestURL());
            String ContextPath = request.getContextPath();
            String url = requiestURL.replace(RequestURI, "") + ContextPath + "/";
            String correo = proyecto.getPersona().getCorreoElectronico();
            String encabezado = "IntraSavia: Gestión de proyecto " + proyecto.getNombre();
            String mensaje = getPlantillaProyectoGestion(proyecto.getNombre(), nombreAsignadoPor, proyecto.getPersona().getNombreCompleto(), url);
            new Thread(new CorreoHtml(correo, encabezado, mensaje)).start();
        }
    }

    private void notificarTareaAsignacion(Tarea tarea, String nombreAsignadoPor, String nombreProyecto) {
        try {
            Persona persona = getPersonaRemoto().consultar(tarea.getPersona().getId());
            if (persona.getCorreoElectronico() != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
                String RequestURI = request.getRequestURI();
                String requiestURL = String.valueOf(request.getRequestURL());
                String ContextPath = request.getContextPath();
                String url = requiestURL.replace(RequestURI, "") + ContextPath + "/";
                String correo = persona.getCorreoElectronico();
                String encabezado = "IntraSavia: Asignación de tarea " + tarea.getNombre();
                String mensaje = getPlantillaTarea(tarea.getNombre(), nombreAsignadoPor, persona.getNombreCompleto(), url, nombreProyecto);
                new Thread(new CorreoHtml(correo, encabezado, mensaje)).start();
            }
        } catch (Exception ex) {
        }
    }

    private void notificarTareaGestion(Tarea tarea, String nombreAsignadoPor, String nombreProyecto) {
        try {
            Persona persona = getPersonaRemoto().consultar(tarea.getPersona().getId());
            if (persona.getCorreoElectronico() != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
                String RequestURI = request.getRequestURI();
                String requiestURL = String.valueOf(request.getRequestURL());
                String ContextPath = request.getContextPath();
                String url = requiestURL.replace(RequestURI, "") + ContextPath + "/";
                String correo = persona.getCorreoElectronico();
                String encabezado = "IntraSavia: Gestión de tarea " + tarea.getNombre();
                String mensaje = getPlantillaTareaGestion(tarea.getNombre(), nombreAsignadoPor, persona.getNombreCompleto(), url, nombreProyecto);
                new Thread(new CorreoHtml(correo, encabezado, mensaje)).start();
            }
        } catch (Exception ex) {
        }
    }

    private boolean getConfiguracion(int tipo, Integer id) {
        try {
            GpConfiguracion gpConfiguracion = getGpConfiguracionRemoto().consultar(id);
            if (gpConfiguracion == null) {
                return false;
            }
            switch (tipo) {
                case GpConfiguracion.TIPO_NOTIFICACION_PROYECTO_ASIGNACION:
                    return gpConfiguracion.isProyectoAsignacion();
                case GpConfiguracion.TIPO_NOTIFICACION_PROYECTO_GESTION:
                    return gpConfiguracion.isProyectoGestion();
                case GpConfiguracion.TIPO_NOTIFICACION_TAREA_ASIGNACION:
                    return gpConfiguracion.isTareaAsignacion();
                case GpConfiguracion.TIPO_NOTIFICACION_TAREA_GESTION:
                    return gpConfiguracion.isTareaGestion();
                case GpConfiguracion.TIPO_NOTIFICACION_REPORTE_DIARIO:
                    return gpConfiguracion.isReporteDiario();
            }
        } catch (Exception ex) {
        }
        return false;
    }

    //Plantillas fondo blanco con logo y borde azul para GP
    //TODO: Modulo para manejar plantillas de email
    private String getPlantillaProyecto(String nombreProyecto, String nombreAsignadoPor, String nombreAsignado, String url) {
        String cuerpo = "<html lang=\"en\" xmlns=\"http://www.w3.org/1999/xhtml\" xmlns:v=\"urn:schemas-microsoft-com:vml\" xmlns:o=\"urn:schemas-microsoft-com:office:office\"><head>"
                + "    <title>"
                + "    </title>"
                + "    <meta http-equiv=\"X-UA-Compatible\" content=\"IE=edge\">"
                + "    <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">"
                + "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">"
                + "    <style type=\"text/css\">"
                + "      #outlook a{padding: 0;}"
                + "      			.ReadMsgBody{width: 100%;}"
                + "      			.ExternalClass{width: 100%;}"
                + "      			.ExternalClass *{line-height: 100%;}"
                + "      			body{margin: 0; padding: 0; -webkit-text-size-adjust: 100%; -ms-text-size-adjust: 100%;}"
                + "      			table, td{border-collapse: collapse; mso-table-lspace: 0pt; mso-table-rspace: 0pt;}"
                + "      			img{border: 0; height: auto; line-height: 100%; outline: none; text-decoration: none; -ms-interpolation-mode: bicubic;}"
                + "      			p{display: block; margin: 13px 0;}"
                + "    </style>"
                + "    <!--[if !mso]><!-->"
                + "    <style type=\"text/css\">"
                + "      @media only screen and (max-width:480px) {"
                + "      			  		@-ms-viewport {width: 320px;}"
                + "      			  		@viewport {	width: 320px; }"
                + "      				}"
                + "    </style>"
                + "    <!--<![endif]-->"
                + "    <!--[if mso]> "
                + "		<xml> "
                + "			<o:OfficeDocumentSettings> "
                + "				<o:AllowPNG/> "
                + "				<o:PixelsPerInch>96</o:PixelsPerInch> "
                + "			</o:OfficeDocumentSettings> "
                + "		</xml>"
                + "		<![endif]-->"
                + "    <!--[if lte mso 11]> "
                + "		<style type=\"text/css\"> "
                + "			.outlook-group-fix{width:100% !important;}"
                + "		</style>"
                + "		<![endif]-->"
                + "    <style type=\"text/css\">"
                + "      @media only screen and (max-width:480px) {"
                + "      "
                + "      			  table.full-width-mobile { width: 100% !important; }"
                + "      				td.full-width-mobile { width: auto !important; }"
                + "      "
                + "      }"
                + "      @media only screen and (min-width:480px) {"
                + "      .dys-column-per-100 {"
                + "      	width: 100.000000% !important;"
                + "      	max-width: 100.000000%;"
                + "      }"
                + "      }"
                + "    </style>"
                + "  </head>"
                + "  <body>"
                + "    <div>"
                + "      <!--[if mso | IE]>"
                + "<table align=\"center\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\" style=\"width:600px;\" width=\"600\"><tr><td style=\"line-height:0px;font-size:0px;mso-line-height-rule:exactly;\">"
                + "<![endif]-->"
                + "      <div style=\"background: #ffffff;background-color: #ffffff;margin:0px auto;max-width:600px;\">"
                + "        <table align=\"center\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"background: #ffffff;background-color: #ffffff;width:100%;border-color: #178f8f;border-width: 1px;border-style: solid;\">"
                + "          <tbody>"
                + "            <tr>"
                + "              <td style=\"direction:ltr;font-size:0px;padding:20px 0;text-align:center;vertical-align:top;\">"
                + "                <!--[if mso | IE]>"
                + "<table role=\"presentation\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\"><tr><td style=\"vertical-align:top;width:600px;\">"
                + "<![endif]-->"
                + "                <div class=\"dys-column-per-100 outlook-group-fix\" style=\"direction:ltr;display:inline-block;font-size:13px;text-align:left;vertical-align:top;width:100%;\">"
                + "                  <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"vertical-align:top;\" width=\"100%\">"
                + "                    <tbody><tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\">"
                + "                        <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"border-collapse:collapse;border-spacing:0px;\">"
                + "                          <tbody>"
                + "                            <tr>"
                + "                              <td style=\"width:216px;\">"
                + "                                <img alt=\"Savia Salud - Gestor de Proyecto\" height=\"189\" src=\"https://intrasavia.saviasaludeps.com/intrasavia/resources/images/logo_aplicacion.png\" style=\"border:none;display:block;font-size:13px;height: 80px;outline:none;text-decoration:none;width: 186px;\" width=\"216\">"
                + "                              </td>"
                + "                            </tr>"
                + "                          </tbody>"
                + "                        </table>"
                + "                      </td>"
                + "                    </tr>"
                + "                    <tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\">"
                + "                        <div style=\"color: #234c5a;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size: 35px;line-height:1;text-align:center;\">"
                + "                          Notificación asignación de proyecto"
                + "                        </div>"
                + "                      </td>"
                + "                    </tr>"
                + "                    <tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\">"
                + "                        <div style=\"color:#187272;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;line-height:20px;text-align: center;\">Proyecto: " + nombreProyecto + " </div>"
                + "                      <div style=\"color:#187272;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;line-height:20px;text-align: center;\">Asignado por: " + nombreAsignadoPor + " </div><div style=\"color:#187272;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;line-height:20px;text-align: center;margin-top: 13px;\">Señor(a): " + nombreAsignado + " acaba de ser asignado a este proyecto. Para su gestión haga clic en el siguiente enlace y a continuación ubique el módulo Gestión de Proyectos - sección Proyectos y Procesos.</div></td>"
                + "                    </tr>"
                + "                    <tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\" vertical-align=\"middle\">"
                + "                        <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"border-collapse:separate;line-height:100%;width:200px;\">"
                + "                          <tbody><tr>"
                + "                            <td align=\"center\" bgcolor=\"#178F8F\" role=\"presentation\" style=\"background-color:#178F8F;border:none;border-radius:4px;cursor:auto;padding:10px 25px;\" valign=\"middle\">"
                + "                              <a href=\" " + url + "\" style=\"background:#178F8F;color:#ffffff;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;font-weight:bold;line-height:30px;margin:0;text-decoration:none;text-transform:none;\" target=\"_blank\">"
                + "                                Ir a IntraSavia"
                + "                              </a>"
                + "                            </td>"
                + "                          </tr>"
                + "                        </tbody></table>"
                + "                      </td>"
                + "                    </tr>"
                + "                  </tbody></table>"
                + "                </div>"
                + "                <!--[if mso | IE]>"
                + "</td></tr></table>"
                + "<![endif]-->"
                + "              </td>"
                + "            </tr>"
                + "          </tbody>"
                + "        </table>"
                + "      </div>"
                + "      <!--[if mso | IE]>"
                + "</td></tr></table>"
                + "<![endif]-->"
                + "    </div>"
                + "  "
                + "</body></html>";
        return cuerpo;
    }

    private String getPlantillaProyectoGestion(String nombreProyecto, String nombreAsignadoPor, String nombreAsignado, String url) {
        String cuerpo = "<html lang=\"en\" xmlns=\"http://www.w3.org/1999/xhtml\" xmlns:v=\"urn:schemas-microsoft-com:vml\" xmlns:o=\"urn:schemas-microsoft-com:office:office\"><head>"
                + "    <title>"
                + "    </title>"
                + "    <meta http-equiv=\"X-UA-Compatible\" content=\"IE=edge\">"
                + "    <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">"
                + "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">"
                + "    <style type=\"text/css\">"
                + "      #outlook a{padding: 0;}"
                + "      			.ReadMsgBody{width: 100%;}"
                + "      			.ExternalClass{width: 100%;}"
                + "      			.ExternalClass *{line-height: 100%;}"
                + "      			body{margin: 0; padding: 0; -webkit-text-size-adjust: 100%; -ms-text-size-adjust: 100%;}"
                + "      			table, td{border-collapse: collapse; mso-table-lspace: 0pt; mso-table-rspace: 0pt;}"
                + "      			img{border: 0; height: auto; line-height: 100%; outline: none; text-decoration: none; -ms-interpolation-mode: bicubic;}"
                + "      			p{display: block; margin: 13px 0;}"
                + "    </style>"
                + "    <!--[if !mso]><!-->"
                + "    <style type=\"text/css\">"
                + "      @media only screen and (max-width:480px) {"
                + "      			  		@-ms-viewport {width: 320px;}"
                + "      			  		@viewport {	width: 320px; }"
                + "      				}"
                + "    </style>"
                + "    <!--<![endif]-->"
                + "    <!--[if mso]> "
                + "		<xml> "
                + "			<o:OfficeDocumentSettings> "
                + "				<o:AllowPNG/> "
                + "				<o:PixelsPerInch>96</o:PixelsPerInch> "
                + "			</o:OfficeDocumentSettings> "
                + "		</xml>"
                + "		<![endif]-->"
                + "    <!--[if lte mso 11]> "
                + "		<style type=\"text/css\"> "
                + "			.outlook-group-fix{width:100% !important;}"
                + "		</style>"
                + "		<![endif]-->"
                + "    <style type=\"text/css\">"
                + "      @media only screen and (max-width:480px) {"
                + "      "
                + "      			  table.full-width-mobile { width: 100% !important; }"
                + "      				td.full-width-mobile { width: auto !important; }"
                + "      "
                + "      }"
                + "      @media only screen and (min-width:480px) {"
                + "      .dys-column-per-100 {"
                + "      	width: 100.000000% !important;"
                + "      	max-width: 100.000000%;"
                + "      }"
                + "      }"
                + "    </style>"
                + "  </head>"
                + "  <body>"
                + "    <div>"
                + "      <!--[if mso | IE]>"
                + "<table align=\"center\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\" style=\"width:600px;\" width=\"600\"><tr><td style=\"line-height:0px;font-size:0px;mso-line-height-rule:exactly;\">"
                + "<![endif]-->"
                + "      <div style=\"background: #ffffff;background-color: #ffffff;margin:0px auto;max-width:600px;\">"
                + "        <table align=\"center\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"background: #ffffff;background-color: #ffffff;width:100%;border-color: #178f8f;border-width: 1px;border-style: solid;\">"
                + "          <tbody>"
                + "            <tr>"
                + "              <td style=\"direction:ltr;font-size:0px;padding:20px 0;text-align:center;vertical-align:top;\">"
                + "                <!--[if mso | IE]>"
                + "<table role=\"presentation\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\"><tr><td style=\"vertical-align:top;width:600px;\">"
                + "<![endif]-->"
                + "                <div class=\"dys-column-per-100 outlook-group-fix\" style=\"direction:ltr;display:inline-block;font-size:13px;text-align:left;vertical-align:top;width:100%;\">"
                + "                  <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"vertical-align:top;\" width=\"100%\">"
                + "                    <tbody><tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\">"
                + "                        <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"border-collapse:collapse;border-spacing:0px;\">"
                + "                          <tbody>"
                + "                            <tr>"
                + "                              <td style=\"width:216px;\">"
                + "                                <img alt=\"Savia Salud - Gestor de Proyecto\" height=\"189\" src=\"https://intrasavia.saviasaludeps.com/intrasavia/resources/images/logo_aplicacion.png\" style=\"border:none;display:block;font-size:13px;height: 80px;outline:none;text-decoration:none;width: 186px;\" width=\"216\">"
                + "                              </td>"
                + "                            </tr>"
                + "                          </tbody>"
                + "                        </table>"
                + "                      </td>"
                + "                    </tr>"
                + "                    <tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\">"
                + "                        <div style=\"color: #234c5a;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size: 35px;line-height:1;text-align:center;\">"
                + "                          Notificación gestión de proyecto"
                + "                        </div>"
                + "                      </td>"
                + "                    </tr>"
                + "                    <tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\">"
                + "                        <div style=\"color:#187272;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;line-height:20px;text-align: center;\">Proyecto: " + nombreProyecto + " </div>"
                + "                      <div style=\"color:#187272;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;line-height:20px;text-align: center;\">Gestionado por: " + nombreAsignadoPor + " </div><div style=\"color:#187272;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;line-height:20px;text-align: center;margin-top: 13px;\">Señor(a): " + nombreAsignado + " este proyecto acaba de ser modificado. Para visualizar los cambios haga clic en el siguiente enlace y a continuación ubique el módulo Gestión de Proyectos - sección Proyectos y Procesos.</div></td>"
                + "                    </tr>"
                + "                    <tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\" vertical-align=\"middle\">"
                + "                        <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"border-collapse:separate;line-height:100%;width:200px;\">"
                + "                          <tbody><tr>"
                + "                            <td align=\"center\" bgcolor=\"#178F8F\" role=\"presentation\" style=\"background-color:#178F8F;border:none;border-radius:4px;cursor:auto;padding:10px 25px;\" valign=\"middle\">"
                + "                              <a href=\" " + url + "\" style=\"background:#178F8F;color:#ffffff;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;font-weight:bold;line-height:30px;margin:0;text-decoration:none;text-transform:none;\" target=\"_blank\">"
                + "                                Ir a IntraSavia"
                + "                              </a>"
                + "                            </td>"
                + "                          </tr>"
                + "                        </tbody></table>"
                + "                      </td>"
                + "                    </tr>"
                + "                  </tbody></table>"
                + "                </div>"
                + "                <!--[if mso | IE]>"
                + "</td></tr></table>"
                + "<![endif]-->"
                + "              </td>"
                + "            </tr>"
                + "          </tbody>"
                + "        </table>"
                + "      </div>"
                + "      <!--[if mso | IE]>"
                + "</td></tr></table>"
                + "<![endif]-->"
                + "    </div>"
                + "  "
                + "</body></html>";
        return cuerpo;
    }

    private String getPlantillaTarea(String nombreTarea, String nombreAsignadoPor, String nombreAsignado, String url, String nombreProyecto) {

        String cuerpo = "<html lang=\"en\" xmlns=\"http://www.w3.org/1999/xhtml\" xmlns:v=\"urn:schemas-microsoft-com:vml\" xmlns:o=\"urn:schemas-microsoft-com:office:office\"><head>"
                + "    <title>"
                + "    </title>"
                + "    <meta http-equiv=\"X-UA-Compatible\" content=\"IE=edge\">"
                + "    <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">"
                + "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">"
                + "    <style type=\"text/css\">"
                + "      #outlook a{padding: 0;}"
                + "      			.ReadMsgBody{width: 100%;}"
                + "      			.ExternalClass{width: 100%;}"
                + "      			.ExternalClass *{line-height: 100%;}"
                + "      			body{margin: 0; padding: 0; -webkit-text-size-adjust: 100%; -ms-text-size-adjust: 100%;}"
                + "      			table, td{border-collapse: collapse; mso-table-lspace: 0pt; mso-table-rspace: 0pt;}"
                + "      			img{border: 0; height: auto; line-height: 100%; outline: none; text-decoration: none; -ms-interpolation-mode: bicubic;}"
                + "      			p{display: block; margin: 13px 0;}"
                + "    </style>"
                + "    <!--[if !mso]><!-->"
                + "    <style type=\"text/css\">"
                + "      @media only screen and (max-width:480px) {"
                + "      			  		@-ms-viewport {width: 320px;}"
                + "      			  		@viewport {	width: 320px; }"
                + "      				}"
                + "    </style>"
                + "    <!--<![endif]-->"
                + "    <!--[if mso]> "
                + "		<xml> "
                + "			<o:OfficeDocumentSettings> "
                + "				<o:AllowPNG/> "
                + "				<o:PixelsPerInch>96</o:PixelsPerInch> "
                + "			</o:OfficeDocumentSettings> "
                + "		</xml>"
                + "		<![endif]-->"
                + "    <!--[if lte mso 11]> "
                + "		<style type=\"text/css\"> "
                + "			.outlook-group-fix{width:100% !important;}"
                + "		</style>"
                + "		<![endif]-->"
                + "    <style type=\"text/css\">"
                + "      @media only screen and (max-width:480px) {"
                + "      "
                + "      			  table.full-width-mobile { width: 100% !important; }"
                + "      				td.full-width-mobile { width: auto !important; }"
                + "      "
                + "      }"
                + "      @media only screen and (min-width:480px) {"
                + "      .dys-column-per-100 {"
                + "      	width: 100.000000% !important;"
                + "      	max-width: 100.000000%;"
                + "      }"
                + "      }"
                + "    </style>"
                + "  </head>"
                + "  <body>"
                + "    <div>"
                + "      <!--[if mso | IE]>"
                + "<table align=\"center\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\" style=\"width:600px;\" width=\"600\"><tr><td style=\"line-height:0px;font-size:0px;mso-line-height-rule:exactly;\">"
                + "<![endif]-->"
                + "      <div style=\"background: #ffffff;background-color: #ffffff;margin:0px auto;max-width:600px;\">"
                + "        <table align=\"center\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"background: #ffffff;background-color: #ffffff;width:100%;border-color: #178f8f;border-width: 1px;border-style: solid;\">"
                + "          <tbody>"
                + "            <tr>"
                + "              <td style=\"direction:ltr;font-size:0px;padding:20px 0;text-align:center;vertical-align:top;\">"
                + "                <!--[if mso | IE]>"
                + "<table role=\"presentation\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\"><tr><td style=\"vertical-align:top;width:600px;\">"
                + "<![endif]-->"
                + "                <div class=\"dys-column-per-100 outlook-group-fix\" style=\"direction:ltr;display:inline-block;font-size:13px;text-align:left;vertical-align:top;width:100%;\">"
                + "                  <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"vertical-align:top;\" width=\"100%\">"
                + "                    <tbody><tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\">"
                + "                        <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"border-collapse:collapse;border-spacing:0px;\">"
                + "                          <tbody>"
                + "                            <tr>"
                + "                              <td style=\"width:216px;\">"
                + "                                <img alt=\"Savia Salud - Gestor de Proyecto\" height=\"189\" src=\"https://intrasavia.saviasaludeps.com/intrasavia/resources/images/logo_aplicacion.png\" style=\"border:none;display:block;font-size:13px;height: 80px;outline:none;text-decoration:none;width: 186px;\" width=\"216\">"
                + "                              </td>"
                + "                            </tr>"
                + "                          </tbody>"
                + "                        </table>"
                + "                      </td>"
                + "                    </tr>"
                + "                    <tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\">"
                + "                        <div style=\"color: #234c5a;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size: 35px;line-height:1;text-align:center;\">"
                + "                          Notificación asignación de tarea"
                + "                        </div>"
                + "                      </td>"
                + "                    </tr>"
                + "                    <tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\">"
                + "                        <div style=\"color:#187272;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;line-height:20px;text-align: center;\">Proyecto: " + nombreProyecto + " </div>"
                + "                      <div style=\"color:#187272;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;line-height:20px;text-align: center;\">Asignado por: " + nombreAsignadoPor + " </div><div style=\"color:#187272;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;line-height:20px;text-align: center;\">Tarea: " + nombreTarea + " </div><div style=\"color:#187272;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;line-height:20px;text-align: center;margin-top: 13px;\">Señor(a) " + nombreAsignado + " acaba de ser asignado a esta tarea. Para su gestión haga clic en el siguiente enlace y a continuación ubique el módulo Gestión de Proyectos- Sección tareas o kanban.</div></td>"
                + "                    </tr>"
                + "                    <tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\" vertical-align=\"middle\">"
                + "                        <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"border-collapse:separate;line-height:100%;width:200px;\">"
                + "                          <tbody><tr>"
                + "                            <td align=\"center\" bgcolor=\"#178F8F\" role=\"presentation\" style=\"background-color:#178F8F;border:none;border-radius:4px;cursor:auto;padding:10px 25px;\" valign=\"middle\">"
                + "                              <a href=\"https://intrasavia.saviasaludeps.com\" style=\"background:#178F8F;color:#ffffff;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;font-weight:bold;line-height:30px;margin:0;text-decoration:none;text-transform:none;\" target=\"_blank\">"
                + "                                Ir a IntraSavia"
                + "                              </a>"
                + "                            </td>"
                + "                          </tr>"
                + "                        </tbody></table>"
                + "                      </td>"
                + "                    </tr>"
                + "                  </tbody></table>"
                + "                </div>"
                + "                <!--[if mso | IE]>"
                + "</td></tr></table>"
                + "<![endif]-->"
                + "              </td>"
                + "            </tr>"
                + "          </tbody>"
                + "        </table>"
                + "      </div>"
                + "      <!--[if mso | IE]>"
                + "</td></tr></table>"
                + "<![endif]-->"
                + "    </div>"
                + "  "
                + "</body></html>";

        return cuerpo;
    }

    private String getPlantillaTareaGestion(String nombreTarea, String nombreAsignadoPor, String nombreAsignado, String url, String nombreProyecto) {

        String cuerpo = "<html lang=\"en\" xmlns=\"http://www.w3.org/1999/xhtml\" xmlns:v=\"urn:schemas-microsoft-com:vml\" xmlns:o=\"urn:schemas-microsoft-com:office:office\"><head>"
                + "    <title>"
                + "    </title>"
                + "    <meta http-equiv=\"X-UA-Compatible\" content=\"IE=edge\">"
                + "    <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">"
                + "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">"
                + "    <style type=\"text/css\">"
                + "      #outlook a{padding: 0;}"
                + "      			.ReadMsgBody{width: 100%;}"
                + "      			.ExternalClass{width: 100%;}"
                + "      			.ExternalClass *{line-height: 100%;}"
                + "      			body{margin: 0; padding: 0; -webkit-text-size-adjust: 100%; -ms-text-size-adjust: 100%;}"
                + "      			table, td{border-collapse: collapse; mso-table-lspace: 0pt; mso-table-rspace: 0pt;}"
                + "      			img{border: 0; height: auto; line-height: 100%; outline: none; text-decoration: none; -ms-interpolation-mode: bicubic;}"
                + "      			p{display: block; margin: 13px 0;}"
                + "    </style>"
                + "    <!--[if !mso]><!-->"
                + "    <style type=\"text/css\">"
                + "      @media only screen and (max-width:480px) {"
                + "      			  		@-ms-viewport {width: 320px;}"
                + "      			  		@viewport {	width: 320px; }"
                + "      				}"
                + "    </style>"
                + "    <!--<![endif]-->"
                + "    <!--[if mso]> "
                + "		<xml> "
                + "			<o:OfficeDocumentSettings> "
                + "				<o:AllowPNG/> "
                + "				<o:PixelsPerInch>96</o:PixelsPerInch> "
                + "			</o:OfficeDocumentSettings> "
                + "		</xml>"
                + "		<![endif]-->"
                + "    <!--[if lte mso 11]> "
                + "		<style type=\"text/css\"> "
                + "			.outlook-group-fix{width:100% !important;}"
                + "		</style>"
                + "		<![endif]-->"
                + "    <style type=\"text/css\">"
                + "      @media only screen and (max-width:480px) {"
                + "      "
                + "      			  table.full-width-mobile { width: 100% !important; }"
                + "      				td.full-width-mobile { width: auto !important; }"
                + "      "
                + "      }"
                + "      @media only screen and (min-width:480px) {"
                + "      .dys-column-per-100 {"
                + "      	width: 100.000000% !important;"
                + "      	max-width: 100.000000%;"
                + "      }"
                + "      }"
                + "    </style>"
                + "  </head>"
                + "  <body>"
                + "    <div>"
                + "      <!--[if mso | IE]>"
                + "<table align=\"center\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\" style=\"width:600px;\" width=\"600\"><tr><td style=\"line-height:0px;font-size:0px;mso-line-height-rule:exactly;\">"
                + "<![endif]-->"
                + "      <div style=\"background: #ffffff;background-color: #ffffff;margin:0px auto;max-width:600px;\">"
                + "        <table align=\"center\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"background: #ffffff;background-color: #ffffff;width:100%;border-color: #178f8f;border-width: 1px;border-style: solid;\">"
                + "          <tbody>"
                + "            <tr>"
                + "              <td style=\"direction:ltr;font-size:0px;padding:20px 0;text-align:center;vertical-align:top;\">"
                + "                <!--[if mso | IE]>"
                + "<table role=\"presentation\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\"><tr><td style=\"vertical-align:top;width:600px;\">"
                + "<![endif]-->"
                + "                <div class=\"dys-column-per-100 outlook-group-fix\" style=\"direction:ltr;display:inline-block;font-size:13px;text-align:left;vertical-align:top;width:100%;\">"
                + "                  <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"vertical-align:top;\" width=\"100%\">"
                + "                    <tbody><tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\">"
                + "                        <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"border-collapse:collapse;border-spacing:0px;\">"
                + "                          <tbody>"
                + "                            <tr>"
                + "                              <td style=\"width:216px;\">"
                + "                                <img alt=\"Savia Salud - Gestor de Proyecto\" height=\"189\" src=\"https://intrasavia.saviasaludeps.com/intrasavia/resources/images/logo_aplicacion.png\" style=\"border:none;display:block;font-size:13px;height: 80px;outline:none;text-decoration:none;width: 186px;\" width=\"216\">"
                + "                              </td>"
                + "                            </tr>"
                + "                          </tbody>"
                + "                        </table>"
                + "                      </td>"
                + "                    </tr>"
                + "                    <tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\">"
                + "                        <div style=\"color: #234c5a;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size: 35px;line-height:1;text-align:center;\">"
                + "                          Notificación gestión de tarea"
                + "                        </div>"
                + "                      </td>"
                + "                    </tr>"
                + "                    <tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\">"
                + "                        <div style=\"color:#187272;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;line-height:20px;text-align: center;\">Proyecto: " + nombreProyecto + " </div>"
                + "                      <div style=\"color:#187272;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;line-height:20px;text-align: center;\">Modificada por: " + nombreAsignadoPor + " </div><div style=\"color:#187272;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;line-height:20px;text-align: center;\">Tarea: " + nombreTarea + " </div><div style=\"color:#187272;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;line-height:20px;text-align: center;margin-top: 13px;\">Señor(a) " + nombreAsignado + " acaba de ser modificada esta tarea. Para su revisión haga clic en el siguiente enlace y a continuación ubique el módulo Gestión de Proyectos - Sección tareas o kanban.</div></td>"
                + "                    </tr>"
                + "                    <tr>"
                + "                      <td align=\"center\" style=\"font-size:0px;padding:10px 25px;word-break:break-word;\" vertical-align=\"middle\">"
                + "                        <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" role=\"presentation\" style=\"border-collapse:separate;line-height:100%;width:200px;\">"
                + "                          <tbody><tr>"
                + "                            <td align=\"center\" bgcolor=\"#178F8F\" role=\"presentation\" style=\"background-color:#178F8F;border:none;border-radius:4px;cursor:auto;padding:10px 25px;\" valign=\"middle\">"
                + "                              <a href=\"https://intrasavia.saviasaludeps.com\" style=\"background:#178F8F;color:#ffffff;font-family:'Droid Sans', 'Helvetica Neue', Arial, sans-serif;font-size:16px;font-weight:bold;line-height:30px;margin:0;text-decoration:none;text-transform:none;\" target=\"_blank\">"
                + "                                Ir a IntraSavia"
                + "                              </a>"
                + "                            </td>"
                + "                          </tr>"
                + "                        </tbody></table>"
                + "                      </td>"
                + "                    </tr>"
                + "                  </tbody></table>"
                + "                </div>"
                + "                <!--[if mso | IE]>"
                + "</td></tr></table>"
                + "<![endif]-->"
                + "              </td>"
                + "            </tr>"
                + "          </tbody>"
                + "        </table>"
                + "      </div>"
                + "      <!--[if mso | IE]>"
                + "</td></tr></table>"
                + "<![endif]-->"
                + "    </div>"
                + "  "
                + "</body></html>";

        return cuerpo;
    }

}
