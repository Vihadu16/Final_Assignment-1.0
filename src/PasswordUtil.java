import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Locale;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** Salted password hashing using PBKDF2, built into java. */
public class PasswordUtil {

    private static final int ITERATIONS = 600_000;
    private static final int KEY_BITS = 256;
    private static final SecureRandom RANDOM = new SecureRandom();

    private PasswordUtil(){ } //utility class, never instantiated

    /** A random salt makes identical passwords produce different hashes. */
    public static byte[] generateSalt(){
        byte[] salt = new byte[16];
        RANDOM.nextBytes(salt);
        return salt;
    }

    public static byte[] hash(String password, byte[] salt){
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, KEY_BITS);
        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            return factory.generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e){
            throw new IllegalStateException("Password hashing is unavailable", e);
        }finally {
            spec.clearPassword();
        }
    }

    /** Compares in constant time so timming cannot leak how much matched. */
    public static boolean matches(String attempt, byte[] salt, byte[] expectedHash){
        return MessageDigest.isEqual(hash(attempt, salt), expectedHash);
    }
}
