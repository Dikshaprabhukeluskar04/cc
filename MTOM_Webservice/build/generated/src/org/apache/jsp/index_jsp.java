package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import javax.xml.ws.soap.MTOMFeature;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.File;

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
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>JSP Page</title>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("    \n");
      out.write("    ");

    try {
	pkgimage.ImageWS_Service service = new pkgimage.ImageWS_Service();
	pkgimage.ImageWS port = service.getImageWSPort(new MTOMFeature(60000));
	 // TODO initialize WS operation arguments here
      
   String filePath="C:\\Picture\\image.jpg"; // Assuming this is the correct file path
  
    
    File file=new File(filePath);
    FileInputStream fis=new FileInputStream(file); 
    BufferedInputStream bis=new BufferedInputStream(fis); 
    String filename = file.getName(); 
    byte[]imageBytes=new byte[(int)file.length()]; 
    bis.read(imageBytes);
        port.upload(filename, imageBytes); 
    bis.close();
        out.println("File uploaded :" + filePath);
        
    } catch (Exception ex) {
	// TODO handle custom exceptions here
    }
    
      out.write("\n");
      out.write("    ");
      out.write("<hr/>\n");
      out.write("         ");
      out.write("<hr/>\n");
      out.write("    ");

    try {
	pkgimage.ImageWS_Service service = new pkgimage.ImageWS_Service();
	pkgimage.ImageWS port = service.getImageWSPort();
	 // TODO initialize WS operation arguments here
       String filename = "image.jpg"; 
  
    // Initialize filePath
    String filePath = "C:\\Picture\\download//" + filename; 
        // Invoke the download method and get the file bytes
    byte[] fileBytes = port.download(filename);
        // Write the downloaded bytes to a file
    FileOutputStream fos = new FileOutputStream(filePath);
    BufferedOutputStream bos = new BufferedOutputStream(fos);
    bos.write(fileBytes);
    bos.close();
        out.println("File downloaded: " + filePath);
        
    } catch (Exception ex) {
	// TODO handle custom exceptions here
    }
    
      out.write("\n");
      out.write("    ");
      out.write("<hr/>\n");
      out.write("\n");
      out.write("        \n");
      out.write("            \n");
      out.write("    </body>\n");
      out.write("</html>\n");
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
