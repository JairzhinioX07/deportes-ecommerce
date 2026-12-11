package co.edu.sena.deportes.util;

import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** Genera el hash de contraseñas con PBKDF2 (nunca se guarda texto plano). */
public final class SeguridadClave {

    private static final int ITERACIONES = 120_000;
    private static final int LONGITUD_BITS = 256;

    private SeguridadClave() {
    }

    /** Devuelve "iteraciones:salBase64:hashBase64". */
    public static String generarHash(String contrasena) {
        try {
            byte[] sal = new byte[16];
            new SecureRandom().nextBytes(sal);
            PBEKeySpec spec = new PBEKeySpec(
                    contrasena.toCharArray(), sal, ITERACIONES, LONGITUD_BITS);
            byte[] hash = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec).getEncoded();
            Base64.Encoder b64 = Base64.getEncoder();
            return ITERACIONES + ":" + b64.encodeToString(sal)
                    + ":" + b64.encodeToString(hash);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("No fue posible generar el hash", e);
        }
    }
}
