import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIServer {
    public static void main(String[] args) {
        try {
            RetailInterface service = new RetailImpl();
            Registry registry = LocateRegistry.createRegistry(1099); // RMI default port
            registry.rebind("RetailService", service);
            System.out.println("Java RMI Server is running alongside Node.js!");
        } catch (Exception e) { e.printStackTrace(); }
    }
}