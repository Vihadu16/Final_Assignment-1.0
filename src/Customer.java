public class Customer {

    private final String username;
    private final String password;
    private final String fullname;

    public Customer(String username, String password, String fullname){
        this.username = username;
        this.password = password;
        this.fullname = fullname;
    }

    public String getUsername() { return username; }
    public String getFullname() {return fullname; }

    /** Return true if the supplied password matches. */

    public boolean checkPassword(String attempt){
        return password.equals(attempt);
    }
}
