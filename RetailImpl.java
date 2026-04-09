import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.sql.*;
import java.util.*;

public class RetailImpl extends UnicastRemoteObject implements RetailInterface {
    protected RetailImpl() throws RemoteException { super(); }

    public List<String> getDatabaseItems() throws RemoteException {
        List<String> items = new ArrayList<>();
        // These match your Node.js settings: admin, admin123, mydb
        String url = "jdbc:postgresql://localhost:5432/mydb"; 
        try (Connection conn = DriverManager.getConnection(url, "admin", "admin123")) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT item_description FROM retail_items");
            while (rs.next()) {
                items.add(rs.getString("item_description"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return items;
    }
}