package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class index_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <title>Google Map</title>\n");
      out.write("    <style>\n");
      out.write("        #map {\n");
      out.write("            height: 400px;\n");
      out.write("            width: 100%;\n");
      out.write("        }\n");
      out.write("        .container {\n");
      out.write("            margin: 20px;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <div class=\"container\">\n");
      out.write("        <h3>Google Maps Location</h3>\n");
      out.write("        \n");
      out.write("        <form method=\"get\">\n");
      out.write("            Enter latitude: <input type=\"text\" name=\"latitude\" value=\"40.7128\"><br>\n");
      out.write("            Enter longitude: <input type=\"text\" name=\"longitude\" value=\"-72.3940\"><br>\n");
      out.write("            <input type=\"submit\" value=\"ShowMap\">\n");
      out.write("        </form>\n");
      out.write("        \n");
      out.write("        <div id=\"map\"></div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    ");
 
        String latParam = request.getParameter("latitude");
        String lngParam = request.getParameter("longitude");
        
        double lat = 40.7128;
        double lng = -72.3940;
        
        if(latParam != null && !latParam.isEmpty()) {
            lat = Double.parseDouble(latParam);
        }
        if(lngParam != null && !lngParam.isEmpty()) {
            lng = Double.parseDouble(lngParam);
        }
    
      out.write("\n");
      out.write("\n");
      out.write("    <script>\n");
      out.write("        function initMap() {\n");
      out.write("            var location = {lat: ");
      out.print( lat );
      out.write(", lng: ");
      out.print( lng );
      out.write("};\n");
      out.write("            var map = new google.maps.Map(\n");
      out.write("                document.getElementById('map'), \n");
      out.write("                {zoom: 10, center: location}\n");
      out.write("            );\n");
      out.write("            new google.maps.Marker({position: location, map: map});\n");
      out.write("        }\n");
      out.write("    </script>\n");
      out.write("\n");
      out.write("    <!-- Corrected API Key line -->\n");
      out.write("    <script src=\"https://maps.googleapis.com/maps/api/js?key=AIzaSyDrWLDmGfyw-f16Hk4dLs0OnRbne8bX2M0&callback=initMap\" async defer></script>\n");
      out.write("</body>\n");
      out.write("</html>");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
