import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface RetailInterface extends Remote {
    // This allows a Java program to fetch descriptions from the DB
    List<String> getDatabaseItems() throws RemoteException;
}