class Login {
    static int maxAttempts = 3;

    String username;
    String password;
    int attempts = 0;
    boolean locked = false;

    static {
        System.out.println("Security System Initialized");
    }

    Login(String username, String password) {
        this.username = username;
        this.password = password;
    }

    void login(String enteredPassword) {
        if (locked) {
            System.out.println(username + " Account Locked");
            return;
        }

        if (password.equals(enteredPassword)) {
            System.out.println(username + " Login Successful");
        } else {
            attempts++;
            System.out.println(username + " Incorrect Password");

            if (attempts >= maxAttempts) {
                locked = true;
                System.out.println(username + " Account Locked");
            } else {
                System.out.println("Attempts Left: " +
                    (maxAttempts - attempts));
            }
        }
    }

    public static void main(String[] args) {
        Login u1 = new Login("Ravi", "1234");
        Login u2 = new Login("Priya", "5678");
        Login u3 = new Login("Arun", "9999");

        u1.login("1234");

        u2.login("1111");
        u2.login("2222");
        u2.login("3333");

        u3.login("9999");
    }
}