import java.security.Key;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/** Handles administrator and cutomer login with hashing and lockout. */
public class AuthService {

    private static final String ADMIN_USERNAME = "admin";
    private static final int MAX_ATTEMPTS = 3;
    private static final long LOCKOUT_MILLIS = 30_000;

    private final byte[] adminSalt = PasswordUtil.generateSalt();
    private final byte[] adminHash;
    private final Map<String, Integer> failures = new HashMap<>();
    private final Map<String, Long> lockedUntill = new HashMap<>();

    public AuthService(){
        //Optional overide, so the password need not be edited in the source
        String password = System.getenv("FIXPOINT_ADMIN_PASSWORD");
        if (password == null || password.isEmpty()){
            password = "Admin@2026";
        }
        adminHash = PasswordUtil.hash(password, adminSalt);
    }
    public boolean loginAdmin(InputHelper in){
        for (int i = 0; i <MAX_ATTEMPTS; i++){
            String username = in.readString("Admin username: ");
            String key = "admin:" + username.toLowerCase();
            if (isLocked(key)) return false;

            String password = in.readPassword("Admin password: ");
            if (ADMIN_USERNAME.equals(username) && PasswordUtil.matches(password, adminSalt, adminHash)){
                failures.remove(key);
                System.out.println("Login succesfull.");
                return true;
            }
            if (recordFailure(key)) return false;
            System.out.println("Invalid username or password.");
        }
        return false;
    }
    public Customer loginCustomer(DataStore store, InputHelper in){
        for (int i = 0; i <MAX_ATTEMPTS; i++){
            String username = in.readString("Customer username: ");
            String key = "customer:" + username.toLowerCase();
            if (isLocked(key)) return null;

            String password = in.readPassword("Password: ");
            for (Customer customer : store.customers){
                if (customer.getUsername().equals(username) && customer.checkPassword(password)){
                    failures.remove(key);
                    System.out.println("Welcome, " + customer.getFullname() + "!");
                    return customer;
                }
            }
            if (recordFailure(key)) return null;
            System.out.println("Invalid username or password.");
        }
        return null;
    }

    private boolean isLocked(String key){
        Long until = lockedUntill.get(key);
        if (until == null) return false;

        long remaining = until - System.currentTimeMillis();
        if (remaining <= 0){
            lockedUntill.remove(key);
            return false;
        }
        System.out.printf("Too many failed attempts. Try again in %d seconds.%n", (remaining + 999) / 1000);
        return true;
    }
    /** Records a failure. Returns true if this failure triggered a lockout. */
    private boolean recordFailure(String key){
        int count = failures.merge(key, 1, Integer::sum);
        if (count >= MAX_ATTEMPTS){
            failures.remove(key);
            lockedUntill.put(key, System.currentTimeMillis() + LOCKOUT_MILLIS);
            System.out.println("Too many failed attempts. Locked for 30 seconds.");
            return true;
        }
        return false;
    }

}
