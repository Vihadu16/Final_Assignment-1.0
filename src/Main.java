public class Main {

    public static void main(String[] args){
        DataStore store = new DataStore();
        InputHelper in = new InputHelper();
        AuthService auth = new AuthService();

        System.out.println("=== FixPoint Mobile Care: Repair Job Tracking System ===");

        boolean running = true;
        while (running){

            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Administrator login");
            System.out.println("2. Customer login");
            System.out.println("3. Exit");

            switch (in.readInt("Choose an option: ", 1, 3)){
                case 1 -> {
                    if (auth.loginAdmin(in)){
                        new AdminMenu(store, in).run();
                    }
                }
                case 2 -> {
                    Customer customer = auth.loginCustomer(store, in);
                    if (customer != null){
                        new CustomerMenu(store, in, customer).run();
                    }
                }

                case 3 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
            }
        }
    }
}
