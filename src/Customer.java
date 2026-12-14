public class Customer {

    private final String username;
    private final byte[] salt;
    private final byte[] passwordHassh;
    private final String fullname;

    public Customer(String username, String password, String fullname){
        this.username = username;
        this.salt = PasswordUtil.generateSalt();
        this.passwordHassh = PasswordUtil.hash(password, salt);
        this.fullname = fullname;
    }

    public String getUsername() { return username; }
    public String getFullname() {return fullname; }

    /** Return true if the supplied password matches. */

    public boolean checkPassword(String attempt){
        return PasswordUtil.matches(attempt, salt, passwordHassh);
    }
}
