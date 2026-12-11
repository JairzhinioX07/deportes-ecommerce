package co.edu.sena.deportes.util;
import java.security.*;import java.util.Base64;import javax.crypto.*;import javax.crypto.spec.PBEKeySpec;
/** Hash de contraseñas PBKDF2-HMAC-SHA256 con sal aleatoria. */
public final class SeguridadClave {
 private static final int ITERACIONES=120000,LONGITUD_BITS=256;
 private SeguridadClave(){}
 public static String generarHash(String contrasena){
  try{byte[] sal=new byte[16];new SecureRandom().nextBytes(sal);PBEKeySpec spec=new PBEKeySpec(contrasena.toCharArray(),sal,ITERACIONES,LONGITUD_BITS);
   byte[] hash=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();spec.clearPassword();Base64.Encoder b=Base64.getEncoder();
   return ITERACIONES+":"+b.encodeToString(sal)+":"+b.encodeToString(hash);
  }catch(GeneralSecurityException e){throw new IllegalStateException("No fue posible generar el hash",e);}
 }
}
