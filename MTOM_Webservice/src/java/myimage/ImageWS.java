
package myimage;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import javax.jws.Oneway;
import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.xml.ws.soap.MTOM;

@MTOM(enabled = true, threshold = 60000)
@WebService(serviceName = "ImageWS")
public class ImageWS {

   
    /**
     * Web service operation
     * @param filename
     * @param imagebytes
     */
    @WebMethod(operationName = "upload")
    @Oneway
    public void upload(@WebParam(name = "filename") String filename, @WebParam(name = "imagebytes") byte[] imagebytes)
    {
  
        String filePath = "C:\\Picture\\upload\\" + filename;
    try {
            FileOutputStream fos = new FileOutputStream(filePath);
            BufferedOutputStream bos = new BufferedOutputStream(fos);
            bos.write(imagebytes);
            bos.close();
            System.out.println("Received file: " + filePath);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    
    }

    /**
     * Web service operation
     * @param filename
     */
    @WebMethod(operationName = "download")
    public byte[] download(@WebParam(name = "filename") String filename) {
         String filePath = "C:\\Picture\\download\\" + filename;
        System.out.println("Sending file: " + filePath);
        try {
            File file = new File(filePath);
            FileInputStream fis = new FileInputStream(file);
            BufferedInputStream bis = new BufferedInputStream(fis);
            byte[] fileBytes = new byte[(int) file.length()];
            bis.read(fileBytes);
            bis.close();
            return fileBytes;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
       
    }
    
    
}
