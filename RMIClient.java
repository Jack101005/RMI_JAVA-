import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class RMIClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            RetailInterface service = (RetailInterface) registry.lookup("RetailService");
            List<String> items = service.getDatabaseItems();
            System.out.println("Java Client retrieved " + items.size() + " items from Docker!");
        } catch (Exception e) { e.printStackTrace(); }
    }
}