

<%@page import="javax.xml.ws.soap.MTOMFeature"%>
<%@page import="java.io.BufferedOutputStream"%>
<%@page import="java.io.FileOutputStream"%>
<%@page import="java.io.BufferedInputStream"%>
<%@page import="java.io.FileInputStream"%>
<%@page import="java.io.File"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
    
    <%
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
    %>
    <%-- end web service invocation --%><hr/>
         <%-- start web service invocation --%><hr/>
    <%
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
    %>
    <%-- end web service invocation --%><hr/>

        
            
    </body>
</html>
