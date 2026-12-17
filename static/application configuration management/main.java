class Configuration {
    static String appName;
    static String version;
    static int maxUsers;

    static {
        appName = "Student App";
        version = "1.0";
        maxUsers = 100;

        System.out.println("Configuration Initialized");
    }

    static void display() {
        System.out.println("App Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }

    static void checkVersion(String v) {
        if (version.equals(v)) {
            System.out.println("Version Supported");
        } else {
            System.out.println("Version Not Supported");
        }
    }

    public static void main(String[] args) {
        display();
        checkVersion("1.0");
        checkVersion("2.0");
    }
}