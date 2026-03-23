/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Process;
import java.security.MessageDigest;
/**
 *
 * @author Trinh
 */
public class MaHoaMK {
    public static String md5 (String mk) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] messageDigest = md.digest(mk.getBytes());
           
            StringBuilder sb = new StringBuilder();
            for (byte b : messageDigest) {
                //chuyển byte thành hex
                sb.append(String.format("%02x", b & 0xff));
            }
            return sb.toString();
        }
        catch (Exception ex) {
            return null;
        }
    }
    
//    public static String sha256 (String mk) {
//        try {
//            MessageDigest md = MessageDigest.getInstance("SHA-256");
//            byte[] messageDigest = md.digest(mk.getBytes());
//           
//            StringBuilder sb = new StringBuilder();
//            for (byte b : messageDigest) {
//                sb.append(String.format("%02x", b & 0xff));
//            }
//            return sb.toString();
//        }
//        catch (Exception ex) {
//            return null;
//        }
//    }
}
