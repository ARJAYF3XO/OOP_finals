package finals_draft_oop_no_database;

public class Finals_draft_OOP {
    public static void main(String[] args) {
        DAO db = new DAO();
        Login login = new Login(db);
        Signup signup = new Signup(db);
        Forget_pass forget = new Forget_pass(db);
        Menu menu = new Menu();

        while (true) {
            int choice = menu.showMenu();
            switch (choice) {
                case 1:
                    login.loginUser();
                    break;
                case 2:
                    signup.registerUser();
                    break;
                case 3:
                    forget.resetPassword();
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
