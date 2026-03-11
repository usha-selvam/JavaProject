import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        try {
            // Create RMI registry on port 1100 instead of 1099
            LocateRegistry.createRegistry(1100);

            // Create implementation object
            Implexample obj = new Implexample();

            // Bind object to RMI registry on port 1100
            Naming.rebind("rmi://localhost:1100/Hello", obj);

            System.out.println("Server is ready.");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}