interface Internet {
    void connectTo(String server);
}

class RealInternet implements Internet {

    public void connectTo(String server) {
        System.out.println("Connecting to " + server);
    }
}

class ProxyInternet implements Internet {

    private RealInternet internet = new RealInternet();

    public void connectTo(String server) {

        if (server.equals("blocked.com")) {
            System.out.println("Access Denied");
        } 
        else {
            internet.connectTo(server);
        }
    }
}

public class Test {
    public static void main(String[] args) {

        Internet internet = new ProxyInternet();

        internet.connectTo("google.com");
        internet.connectTo("blocked.com");
    }
}